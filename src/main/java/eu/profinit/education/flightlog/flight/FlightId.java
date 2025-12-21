package eu.profinit.education.flightlog.flight;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Value;
import org.springframework.util.Assert;

import java.io.Serializable;

/**
 * A type-safe value object representing the unique identifier of a {@link Flight}.
 * <p>
 * Using this wrapper instead of a raw {@link Long} provides better domain semantics
 * and prevents accidental ID type mismatches in method signatures across the service layer.
 * This class is immutable and serializable.
 */
@Value
@AllArgsConstructor(access = AccessLevel.PACKAGE)
@EqualsAndHashCode
public class FlightId implements Serializable {

    /**
     * The underlying numeric ID value.
     */
    Long id;

    /**
     * Static factory method to create a FlightId.
     * <p>
     * Ensures that the provided ID is not null before instantiation.
     *
     * @param id the numeric ID to wrap
     * @return a new FlightId instance
     * @throws IllegalArgumentException if the provided id is null
     */
    public static FlightId of(Long id) {
        Assert.notNull(id, "Flight ID cannot be null");
        return new FlightId(id);
    }
}