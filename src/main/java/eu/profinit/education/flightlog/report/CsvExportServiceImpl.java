package eu.profinit.education.flightlog.report;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import eu.profinit.education.flightlog.flight.Flight;
import eu.profinit.education.flightlog.flight.FlightRepository;
import eu.profinit.education.flightlog.common.exceptions.FlightLogException;

/**
 * Service providing functionality to export flight logs into CSV files.
 * <p>
 * This implementation fetches all flights from the repository, formats them
 * according to Czech airfield reporting standards, and bundles them into
 * a {@link FileExportTo} object suitable for web download.
 */
@Service
public class CsvExportServiceImpl implements CsvExportService {

    /** Czech localized headers for the CSV file. */
    private static final String[] HEADERS = {
        "ID", "Typ letu", "Úkol", "Čas vzletu", "Čas přistání",
        "Letadlo", "Pilot", "Druhý pilot", "Poznámka", "ID vlečného letu"
    };

    /** Formatter for dates used in the export (e.g., 21.12.2025 14:30). */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final FlightRepository flightRepository;
    private final String fileName;

    /**
     * Constructs the service with required repository and configured filename.
     * * @param flightRepository Source of flight data
     * @param fileName The default filename for the export, injected from properties
     */
    public CsvExportServiceImpl(FlightRepository flightRepository, @Value("${csv.export.flight.fileName}") String fileName) {
        this.flightRepository = flightRepository;
        this.fileName = fileName;
    }

    /**
     * Generates a CSV file containing all flights sorted by takeoff time.
     * <p>
     * The method handles UTF-8 encoding with a Byte Order Mark (BOM)
     * @return A {@link FileExportTo} containing the byte array of the CSV and metadata.
     * @throws FlightLogException if an error occurs during stream writing.
     */
    @Override
    public FileExportTo getAllFlightsAsCsv() {
        List<Flight> flights = flightRepository.findAll(Sort.by(Sort.Direction.ASC, "takeoffTime"));
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            // Write UTF-8 BOM (Byte Order Mark) for Excel compatibility
            out.write(0xEF);
            out.write(0xBB);
            out.write(0xBF);

            try (Writer writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
                 CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader(HEADERS))) {

                for (Flight flight : flights) {
                    csvPrinter.printRecord(
                        flight.getId().getId(),
                        translateFlightType(flight.getFlightType()),
                        flight.getTask() != null ? flight.getTask().getValue() : "-",
                        formatTime(flight.getTakeoffTime()),
                        formatTime(flight.getLandingTime()),
                        flight.getAirplane() != null ? flight.getAirplane().getSafeImmatriculation() : "-",
                        flight.getPilot() != null ? flight.getPilot().getFullName() : "-",
                        flight.getCopilot() != null ? flight.getCopilot().getFullName() : "-",
                        (flight.getNote() != null && !flight.getNote().isEmpty()) ? flight.getNote() : "-",
                        flight.getTowplaneFlight() != null ? flight.getTowplaneFlight().getId().getId() : "-"
                    );
                }
                csvPrinter.flush();
            }

            return new FileExportTo(
                fileName,
                MediaType.parseMediaType("text/csv"),
                StandardCharsets.UTF_8.name(),
                out.toByteArray()
            );

        } catch (IOException e) {
            throw new FlightLogException("Chyba při generování CSV exportu", e);
        }
    }

    /**
     * Translates English flight type enums to Czech labels.
     */
    private String translateFlightType(Flight.Type type) {
        if (type == null) return "";
        return switch (type) {
            case TOWPLANE -> "Vlečná";
            case GLIDER -> "Kluzák";
            default -> type.toString();
        };
    }

    /**
     * Formats a LocalDateTime into a string or returns a placeholder if null.
     */
    private String formatTime(LocalDateTime time) {
        return time != null ? time.format(DATE_FORMATTER) : "-";
    }
}