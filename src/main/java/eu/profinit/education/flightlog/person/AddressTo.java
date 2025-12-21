package eu.profinit.education.flightlog.person;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.io.Serializable;

/**
 * Data Transfer Object (DTO) for geographic address information.
 * <p>
 * This class provides an immutable, serializable representation of an
 * {@link Address} for use in the REST API layer. It includes a safe
 * mapping method to convert from the internal entity to this DTO.
 */
@Value
@Builder
@Jacksonized
public class AddressTo implements Serializable {

    /**
     * The street name and house number.
     */
    String street;

    /**
     * The city or municipality name.
     */
    String city;

    /**
     * The postal or ZIP code.
     */
    String postalCode;

    /**
     * The country name.
     */
    String country;

    /**
     * Static factory method to map an {@link Address} entity to an {@code AddressTo} DTO.
     * <p>
     * Includes a null check to return {@code null} safely if the source entity is not present,
     * preventing {@code NullPointerException} during mass entity-to-DTO conversion.
     *
     * @param entity the source address entity (may be null)
     * @return a new AddressTo instance, or {@code null} if the input was null
     */
    public static AddressTo fromEntity(Address entity) {
        if (entity == null) {
            return null;
        }
        return new AddressTo(entity.getStreet(), entity.getCity(), entity.getPostalCode(), entity.getCountry());
    }
}