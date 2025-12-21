package eu.profinit.education.flightlog.flight;

import eu.profinit.education.flightlog.airplane.Airplane;
import eu.profinit.education.flightlog.common.JpaConstants;
import eu.profinit.education.flightlog.person.Person;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

import static eu.profinit.education.flightlog.common.JpaConstants.Sequences;
import static eu.profinit.education.flightlog.common.JpaConstants.Tables.FLIGHT;
import static lombok.AccessLevel.PACKAGE;

/**
 * The central domain entity representing a single flight event.
 * <p>
 * This entity captures the "who, when, and what" of a flight. It supports both
 * motorized (towplane) and non-motorized (glider) flight types and maintains
 * a bidirectional link when a towplane is used to launch a glider.
 */
@Entity
@Table(name = FLIGHT)
@SequenceGenerator(name = Sequences.FLIGHT, sequenceName = Sequences.FLIGHT, initialValue = JpaConstants.Sequences.INITIAL_VALUE)
@NoArgsConstructor(access = PACKAGE)
@AllArgsConstructor(access = PACKAGE)
@Getter
@Setter
@ToString
@Builder
public class Flight {

    /**
     * Unique identifier for the flight record, generated via a database sequence.
     */
    @Id
    @GeneratedValue(generator = JpaConstants.Sequences.FLIGHT)
    private Long id;

    /**
     * Determines the role of the aircraft in this specific flight (e.g., TOWPLANE or GLIDER).
     */
    @NotNull
    @Enumerated(EnumType.STRING)
    private Type flightType;

    /**
     * The objective or mission of the flight (e.g., training, competition).
     */
    private Task task;

    /**
     * The timestamp of departure.
     */
    private LocalDateTime takeoffTime;

    /**
     * The timestamp of arrival.
     */
    private LocalDateTime landingTime;

    /**
     * The airplane used for this flight.
     * This is an {@link eu.profinit.education.flightlog.airplane.Airplane Airplane}
     * embeddable, which handles both club and guest aircraft logic.
     */
    private Airplane airplane;

    /**
     * The primary person responsible for the flight.
     */
    @ManyToOne
    @JoinColumn(name = JpaConstants.Columns.PILOT_PERSON_ID)
    private Person pilot;

    /**
     * The secondary person on board, if applicable.
     */
    @ManyToOne
    @JoinColumn(name = JpaConstants.Columns.COPILOT_PERSON_ID)
    private Person copilot;

    /**
     * General remarks or observations recorded after the flight.
     */
    private String note;

    /**
     * If this flight is a Glider flight, this link points to the specific
     * Towplane flight that provided the launch.
     */
    @OneToOne
    @JoinColumn(name = JpaConstants.Columns.TOWPLANE_FLIGHT_ID)
    private Flight towplaneFlight;

    /**
     * If this flight is a Towplane flight, this link points to the specific
     * Glider flight that was being towed.
     */
    @OneToOne
    @JoinColumn(name = JpaConstants.Columns.GLIDER_FLIGHT_ID)
    private Flight gliderFlight;

    /**
     * Convenience constructor for initializing a new flight record with core details.
     */
    public Flight(Type flightType, Task task, LocalDateTime takeoffTime, Airplane airplane, Person pilot, Person copilot, String note) {
        this.flightType = flightType;
        this.task = task;
        this.takeoffTime = takeoffTime;
        this.airplane = airplane;
        this.pilot = pilot;
        this.copilot = copilot;
        this.note = note;
    }

    /**
     * Returns a type-safe wrapper for the flight ID.
     * * @return a new {@link FlightId} instance
     */
    public FlightId getId() {
        return new FlightId(id);
    }

    /**
     * Defines the category of the flight record.
     */
    public enum Type {
        /** Flight performed by a motorized aircraft towing another. */
        TOWPLANE,
        /** Flight performed by a non-motorized aircraft. */
        GLIDER
    }
}