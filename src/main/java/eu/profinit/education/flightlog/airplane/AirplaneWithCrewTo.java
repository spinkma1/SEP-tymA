package eu.profinit.education.flightlog.airplane;

import eu.profinit.education.flightlog.person.PersonTo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.io.Serializable;

/**
 * Data Transfer Object representing an airplane along with its assigned flight crew.
 * <p>
 * This class aggregates the {@link AirplaneTo} details with {@link PersonTo} objects
 * for the pilot and optional copilot. It is typically used for displaying or
 * planning specific flight entries where the aircraft-crew association is required.
 */
@Value
@Builder
@AllArgsConstructor
@Jacksonized
public class AirplaneWithCrewTo implements Serializable {

    /**
     * The airplane assigned to the flight.
     * Contains registration and type information.
     */
    AirplaneTo airplane;

    /**
     * The primary pilot in command.
     */
    PersonTo pilot;

    /**
     * The secondary pilot or co-pilot.
     * This field may be {@code null} if the flight is single-pilot or the aircraft
     * capacity does not require a second crew member.
     */
    PersonTo copilot;

    /**
     * Additional remarks or notes regarding this specific airplane and crew configuration.
     */
    String note;
}