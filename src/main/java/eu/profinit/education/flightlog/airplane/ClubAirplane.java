package eu.profinit.education.flightlog.airplane;

import eu.profinit.education.flightlog.common.JpaConstants;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import static eu.profinit.education.flightlog.common.JpaConstants.Tables.CLUB_AIRPLANE;
import static lombok.AccessLevel.PACKAGE;

/**
 * Entity representing a specific aircraft registered within the club's fleet.
 * <p>
 * This entity links a unique registration mark (immatriculation) to an
 * {@link AirplaneType} and tracks the active status of the aircraft.
 * It is referenced by the {@link Airplane} embeddable for club-owned flights.
 */
@Entity
@Getter
@Setter
@ToString
@Table(name = CLUB_AIRPLANE)
@NoArgsConstructor(access = PACKAGE)
public class ClubAirplane {

    /**
     * Unique identifier for the club airplane.
     */
    @Id
    private Long id;

    /**
     * The official registration mark of the aircraft (e.g., "OK-USR").
     * This value must be unique across all club airplanes.
     */
    @Column(unique = true)
    private String immatriculation;

    /**
     * The model and technical specification of this airplane.
     * Maps to the {@link AirplaneType} dictionary entity.
     */
    @ManyToOne
    @JoinColumn(name = JpaConstants.Columns.TYPE_ID)
    private AirplaneType type;

    /**
     * Flag indicating if the airplane is no longer in active service.
     * Archived airplanes are typically hidden from active selection but
     * preserved for historical flight log integrity.
     */
    private boolean archived;

}