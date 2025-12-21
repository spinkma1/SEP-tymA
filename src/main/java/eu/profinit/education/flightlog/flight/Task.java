package eu.profinit.education.flightlog.flight;

import eu.profinit.education.flightlog.common.JpaConstants;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Represents the specific task or mission objective of a flight.
 * <p>
 * This is an {@link Embeddable} value object that wraps a string value.
 * It distinguishes between standard flight tasks and specialized operations
 * like towing.
 */
@Embeddable
@NoArgsConstructor(access = AccessLevel.PACKAGE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Task {

    /**
     * Predefined task constant for towplane operations ("VLEK").
     */
    public static final Task TOWPLANE_TASK = new Task("VLEK");

    /**
     * The raw string representation of the flight task.
     * Maps to the database column defined in {@link JpaConstants.Columns#TASK}.
     */
    @Getter
    @Column(name= JpaConstants.Columns.TASK)
    private String value;

    /**
     * Static factory method to create a Task instance from a string value.
     *
     * @param value the description of the task (e.g., "Training", "Cross-country")
     * @return a new Task instance wrapping the provided value
     */
    public static Task of(String value) {
        return new Task(value);
    }

}