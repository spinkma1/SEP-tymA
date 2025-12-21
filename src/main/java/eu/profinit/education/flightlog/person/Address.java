package eu.profinit.education.flightlog.person;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.persistence.Embeddable;

import static lombok.AccessLevel.PACKAGE;

/**
 * Represents a physical geographic address.
 * <p>
 * This class is a JPA {@link Embeddable} component, meaning its fields are
 * persisted as columns within the table of the parent entity that uses it.
 * It provides a structured way to handle location data across the application.
 */
@Embeddable
@Getter
@Setter
@ToString
@NoArgsConstructor(access = PACKAGE)
@AllArgsConstructor
public class Address {

    /**
     * The street name and house/apartment number.
     */
    private String street;

    /**
     * The name of the city or municipality.
     */
    private String city;

    /**
     * The postal or ZIP code.
     */
    private String postalCode;

    /**
     * The name of the country.
     */
    private String country;
}