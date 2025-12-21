package eu.profinit.education.flightlog.flight;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for recording the landing of an aircraft.
 * <p>
 * This DTO is used by the API to update an existing "in-air" flight record
 * with its final timestamp. It follows the {@link Value} pattern to ensure
 * immutability during the request lifecycle.
 */
@Value
@Builder
@Jacksonized
public class FlightLandingTo {

    /**
     * The unique identifier of the flight that is landing.
     * Maps to the {@link Flight#getId()} of the active record.
     */
    Long flightId;

    /**
     * The exact date and time when the aircraft touched down.
     */
    LocalDateTime landingTime;
}