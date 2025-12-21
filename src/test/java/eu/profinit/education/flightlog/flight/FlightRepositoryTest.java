package eu.profinit.education.flightlog.flight;

import eu.profinit.education.flightlog.IntegrationTestBase;
import eu.profinit.education.flightlog.airplane.Airplane;
import eu.profinit.education.flightlog.person.ClubAirplaneRepository;
import eu.profinit.education.flightlog.person.PersonRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integration tests for {@link FlightRepository}.
 * <p>
 * These tests ensure that the custom query methods (Derived Queries) in the
 * repository correctly interact with the database schema. It covers basic
 * CRUD operations, type-specific filtering, and state-based queries (e.g.,
 * finding flights still in the air).
 */
@Slf4j
class FlightRepositoryTest extends IntegrationTestBase {

    @Autowired
    private FlightRepository testSubject;

    @Autowired
    private ClubAirplaneRepository clubAirplaneRepository;

    @Autowired
    private PersonRepository personRepository;

    /**
     * Verifies that the initial database state contains the expected
     * number of flights.
     */
    @Test
    void shouldLoadFlights() {
        List<Flight> flights = testSubject.findAll();
        assertEquals(5, flights.size(), "There should be 5 flights");
    }

    /**
     * Tests the ability to filter flights by their specific type.
     * <p>
     * Validates that only records marked as {@link Flight.Type#GLIDER} are returned.
     */
    @Test
    void shouldLoadGliderFlights() {
        List<Flight> flights = testSubject.findAllByFlightType(Flight.Type.GLIDER);
        assertEquals(2, flights.size(), "There should be 2 glider flights");
    }

    /**
     * Validates the logic for identifying "active" flights (those without a landing time).
     * <p>
     * This test inserts a new flight without a landing time and verifies that
     * the repository returns both the existing unfinished flight and the new one,
     * sorted correctly by takeoff time and ID.
     */
    @Test
    void shouldLoadFlightsInTheAir() {
        // Arrange: Create a new active flight
        final Flight flight = Flight.builder()
            .flightType(Flight.Type.TOWPLANE)
            .airplane(Airplane.builder()
                .clubAirplane(clubAirplaneRepository.getReferenceById(1L)).build())
            .pilot(personRepository.getReferenceById(1L))
            .takeoffTime(LocalDateTime.of(2018, 10, 25, 16, 0))
            .build();

        testSubject.saveAndFlush(flight);

        // Act: Retrieve flights where landingTime is null
        List<Flight> flights = testSubject.findAllByLandingTimeIsNullOrderByTakeoffTimeAscIdAsc();

        // Assert: Check count and order
        assertEquals(2, flights.size(), "There should be 2 flights");
        assertEquals(5L, flights.get(0).getId().getId().longValue(),
            "Flight with ID 5 started first and should be first");
        assertEquals(flight.getId().getId(), flights.get(1).getId().getId(),
            "Inserted flight should be second");
    }
}