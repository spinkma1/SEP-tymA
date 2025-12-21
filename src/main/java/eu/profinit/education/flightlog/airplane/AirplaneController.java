package eu.profinit.education.flightlog.airplane;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

/**
 * REST Controller providing endpoints for managing and retrieving airplane information.
 * <p>
 * This controller handles HTTP requests related to aircraft and delegates
 * business logic to the {@link AirplaneService}.
 */
@RestController
@RequiredArgsConstructor
public class AirplaneController {

    /**
     * Service layer dependency for airplane business logic.
     */
    private final AirplaneService flightService;

    /**
     * Retrieves a list of all airplanes registered to the club.
     * <p>
     * This endpoint returns Data Transfer Objects (DTOs) specifically
     * formatted for API consumers.
     *
     * @return a list of {@link AirplaneTo} objects representing club aircraft.
     * @see AirplaneService#getClubAirplanes()
     */
    @GetMapping("/airplane")
    public List<AirplaneTo> getClubAirplanes() {
        return flightService.getClubAirplanes();
    }
}