package eu.profinit.education.flightlog.flight;

import eu.profinit.education.flightlog.common.exceptions.ExternalSystemException;
import eu.profinit.education.flightlog.common.exceptions.FlightLogException;
import eu.profinit.education.flightlog.common.exceptions.NotFoundException;
import eu.profinit.education.flightlog.common.exceptions.ValidationException;
import eu.profinit.education.flightlog.report.CsvExportService;
import eu.profinit.education.flightlog.report.FileExportTo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.status;

/**
 * REST controller for flight lifecycle management and reporting.
 * <p>
 * Provides endpoints for recording takeoffs and landings, retrieving active flights,
 * and exporting flight data. It includes centralized exception handling for domain-specific errors.
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class FlightController {

    private final FlightService flightService;
    private final CsvExportService csvExportService;

    /**
     * Retrieves a list of all flights currently in progress (taken off but not yet landed).
     *
     * @return a list of {@link FlightTo} objects representing aircraft in the air.
     */
    @RequestMapping("flight/inAir")
    public List<FlightTo> getFlightInTheAir(){
        List<FlightTo> flightsInTheAir = flightService.getFlightsInTheAir();
        log.debug("Flights in the air:\n{}", flightsInTheAir);
        return flightsInTheAir;
    }

    /**
     * Retrieves a detailed flight report consisting of flight tuples.
     * <p>
     * Typically used for administrative views or historical logs where flights
     * are grouped (e.g., Glider + Towplane).
     *
     * @return a list of {@link FlightTuppleTo} objects.
     */
    @GetMapping("flight/report")
    public List<FlightTuppleTo> getFlightReport(){
        return flightService.getFlightsForReport();
    }

    /**
     * Registers the takeoff of an aircraft.
     *
     * @param start DTO containing takeoff time, aircraft details, and crew assignments.
     */
    @PostMapping("/flight/takeoff")
    @ResponseStatus(HttpStatus.CREATED)
    public void takeoff(@RequestBody FlightTakeoffTo start) {
        log.debug("Start\n{}", start);
        flightService.takeoff(start);
    }

    /**
     * Registers the landing of an aircraft for an existing flight record.
     *
     * @param landing DTO containing the flight ID and the landing timestamp.
     */
    @PostMapping("/flight/land")
    public void land(@RequestBody FlightLandingTo landing) {
        log.debug("Land\n{}", landing);
        flightService.land(FlightId.of(landing.getFlightId()), landing.getLandingTime());
    }

    /**
     * Generates and returns a CSV file containing all flight records.
     *
     * @return a {@link ResponseEntity} containing the CSV byte stream and appropriate file headers.
     */
    @RequestMapping("flight/export")
    public ResponseEntity<byte[]> getCsvExport(){
        FileExportTo flightsCsv = csvExportService.getAllFlightsAsCsv();

        return ResponseEntity.ok()
            .contentType(flightsCsv.getContentType())
            .header("Content-Disposition", "attachment; filename=" + flightsCsv.getFileName())
            .body(flightsCsv.getContent());
    }

    /**
     * Handles client-side errors such as missing resources or invalid data.
     *
     * @param e the caught exception.
     * @return a 400 Bad Request response with the error message.
     */
    @ExceptionHandler({ NotFoundException.class, ValidationException.class})
    public ResponseEntity<String> handleClientException(FlightLogException e) {
        return status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

    /**
     * Handles errors related to failures in external integrations.
     *
     * @param e the caught exception.
     * @return a 503 Service Unavailable response with the error message.
     */
    @ExceptionHandler({ ExternalSystemException.class})
    public ResponseEntity<String> handleExternalSystemException(FlightLogException e) {
        return status(HttpStatus.SERVICE_UNAVAILABLE).body(e.getMessage());
    }
}