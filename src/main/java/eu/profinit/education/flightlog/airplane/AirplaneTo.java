package eu.profinit.education.flightlog.airplane;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.io.Serializable;

/**
 * Data Transfer Object (DTO) representing an airplane in the API layer.
 * <p>
 * This class is immutable (via {@link Value}) and is designed for serializing
 * airplane data to JSON for the frontend. It can represent both registered
 * club airplanes and guest airplanes in a flattened format.
 */
@Value
@AllArgsConstructor
@Builder
@Jacksonized
public class AirplaneTo implements Serializable {

    /**
     * Unique identifier of the airplane.
     * Will be {@code null} for guest airplanes.
     */
    Long id;

    /**
     * The registration mark of the aircraft (e.g., "OK-ABC").
     */
    String immatriculation;

    /**
     * The model or type name of the aircraft.
     */
    String type;

    /**
     * Constructor specifically for guest airplanes where an ID is not available.
     *
     * @param immatriculation registration mark of the guest plane
     * @param type model/category of the guest plane
     */
    public AirplaneTo(String immatriculation, String type) {
        this.id = null;
        this.immatriculation = immatriculation;
        this.type = type;
    }

    /**
     * Factory method to create a DTO from an {@link Airplane} embeddable.
     * <p>
     * This method handles the logic of extracting data regardless of whether
     * the airplane is a club-owned entity or a guest entry.
     *
     * @param entity the Airplane value object to map
     * @return a populated AirplaneTo instance
     */
    public static AirplaneTo fromEntity(Airplane entity) {
        if (entity.getClubAirplane() != null) {
            // club airplane
            return new AirplaneTo(
                entity.getClubAirplane().getId(),
                entity.getClubAirplane().getImmatriculation(),
                entity.getClubAirplane().getType().getType()
            );
        } else {
            return new AirplaneTo(
                entity.getGuestAirplaneImmatriculation(),
                entity.getGuestAirplaneType()
            );
        }
    }

    /**
     * Factory method to create a DTO directly from a {@link ClubAirplane} entity.
     *
     * @param entity the registered club airplane entity
     * @return a populated AirplaneTo instance
     */
    public static AirplaneTo fromEntity(ClubAirplane entity) {
        return new AirplaneTo(
            entity.getId(),
            entity.getImmatriculation(),
            entity.getType().getType()
        );
    }
}