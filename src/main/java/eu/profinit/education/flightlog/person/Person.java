package eu.profinit.education.flightlog.person;

import eu.profinit.education.flightlog.common.JpaConstants;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.apache.commons.lang3.ObjectUtils;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

/**
 * Entity representing an individual involved in flight operations, such as a pilot or co-pilot.
 * <p>
 * This entity supports two types of people:
 * <ul>
 * <li><b>CLUB_MEMBER</b>: A registered member of the flight club, identified by a {@code memberId}.</li>
 * <li><b>GUEST</b>: An external individual whose details are recorded manually for a specific flight.</li>
 * </ul>
 * The person's contact information is managed via the embedded {@link Address} component.
 */
@Entity
@Table(name = JpaConstants.Tables.PERSON)
@SequenceGenerator(name = JpaConstants.Sequences.PERSON, sequenceName = JpaConstants.Sequences.PERSON, initialValue = JpaConstants.Sequences.INITIAL_VALUE)
@Getter
@Setter
@ToString
@NoArgsConstructor(access = AccessLevel.PACKAGE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class Person {

    /**
     * Unique identifier for the person record, generated via database sequence.
     */
    @Id
    @GeneratedValue(generator = JpaConstants.Sequences.PERSON)
    private Long id;

    /**
     * Categorizes the person as either a club member or a guest.
     */
    @NotNull
    @Enumerated(EnumType.STRING)
    private Type personType;

    /**
     * The person's given name.
     */
    protected String firstName;

    /**
     * The person's family name.
     */
    protected String lastName;

    /**
     * Physical address details, persisted as embedded columns.
     */
    private Address address;

    /**
     * The official club membership identifier.
     * This field is typically populated for {@link Type#CLUB_MEMBER}.
     */
    private Long memberId;

    /**
     * Constructor for creating a Guest person with address details.
     *
     * @param personType the type of person (usually GUEST)
     * @param firstName given name
     * @param lastName family name
     * @param address physical address object
     */
    public Person(Type personType, String firstName, String lastName, Address address) {
        this.personType = personType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
    }

    /**
     * Constructor for creating a Club Member based on membership data.
     *
     * @param personType the type of person (usually CLUB_MEMBER)
     * @param memberId official membership ID
     * @param firstName given name
     * @param lastName family name
     */
    public Person(@NotNull Type personType, Long memberId, String firstName, String lastName) {
        this.personType = personType;
        this.memberId = memberId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Defines the relationship of the person to the flight club.
     */
    public enum Type {
        /** Registered member with an official ID. */
        CLUB_MEMBER,
        /** External person without formal registration. */
        GUEST
    }

    /**
     * Utility method to retrieve the concatenated first and last name.
     * <p>
     * Handles null values gracefully to avoid "null null" strings,
     * returning an empty or trimmed result.
     *
     * @return the full name of the person.
     */
    public String getFullName() {
        return (ObjectUtils.defaultIfNull(firstName, "") + " " + ObjectUtils.defaultIfNull(lastName, "")).trim();
    }
}