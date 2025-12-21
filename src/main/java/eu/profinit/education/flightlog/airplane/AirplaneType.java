package eu.profinit.education.flightlog.airplane;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import static eu.profinit.education.flightlog.common.JpaConstants.Tables.AIRPLANE_TYPE;
import static lombok.AccessLevel.PACKAGE;

/**
 * Entity representing a specific model or category of aircraft (e.g., "Cessna 172").
 * <p>
 * This entity serves as a catalog of available aircraft types, defining shared
 * characteristics like passenger capacity. It is referenced by {@link ClubAirplane}.
 */
@Entity
@Getter
@Setter
@ToString
@Table(name = AIRPLANE_TYPE)
@NoArgsConstructor(access = PACKAGE)
public class AirplaneType {

    /**
     * Unique identifier for the airplane type.
     */
    @Id
    private Long id;

    /**
     * The unique name or designation of the aircraft type.
     * Examples: "L-13 Blaník", "Zlín Z-43".
     */
    @Column(unique = true)
    private String type;

    /**
     * The maximum number of persons allowed on board (including crew).
     * Defaults to 1.
     */
    private int maxCapacity = 1;

}