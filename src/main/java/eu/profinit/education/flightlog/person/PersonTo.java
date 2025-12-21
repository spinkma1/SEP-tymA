package eu.profinit.education.flightlog.person;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.io.Serializable;

/**
 * Data Transfer Object (DTO) representing a person (pilot, co-pilot, or passenger).
 * <p>
 * This class provides a unified structure for both club members and guests.
 * It includes factory methods to simplify the creation of specific person types
 * and a mapper to convert from the internal {@link Person} entity.
 */
@Value
@AllArgsConstructor
@Builder
@Jacksonized
public class PersonTo implements Serializable {

    /**
     * The official membership ID if the person is a club member.
     * Is {@code null} for guest entries.
     */
    Long memberId;

    /**
     * The person's given name.
     */
    String firstName;

    /**
     * The person's family name.
     */
    String lastName;

    /**
     * The person's physical address.
     * Typically only populated for guest records or detailed member profiles.
     */
    AddressTo address;

    /**
     * Factory method for creating a Guest DTO.
     *
     * @param firstName given name
     * @param lastName family name
     * @param address physical address details
     * @return a new PersonTo instance with no memberId
     */
    public static PersonTo ofGuest(String firstName, String lastName, AddressTo address) {
        return new PersonTo(null, firstName, lastName, address);
    }

    /**
     * Factory method for creating a Club Member DTO using only their ID.
     * Useful for lookup operations where names are resolved later.
     *
     * @param memberId the unique club ID
     * @return a skeletal PersonTo instance
     */
    public static PersonTo ofClubMember(Long memberId) {
        return ofClubMember(memberId, null, null);
    }

    /**
     * Factory method for creating a fully-populated Club Member DTO.
     *
     * @param memberId unique club ID
     * @param firstName given name
     * @param lastName family name
     * @return a PersonTo instance without address details
     */
    public static PersonTo ofClubMember(Long memberId, String firstName, String lastName) {
        return new PersonTo(memberId, firstName, lastName, null);
    }

    /**
     * Static mapper to convert a {@link Person} entity into a {@code PersonTo} DTO.
     *
     * @param entity the source entity (may be null)
     * @return a mapped DTO or {@code null} if the input was null
     */
    public static PersonTo fromEntity(Person entity) {
        if (entity == null) {
            return null;
        }
        return new PersonTo(
            entity.getMemberId(),
            entity.getFirstName(),
            entity.getLastName(),
            AddressTo.fromEntity(entity.getAddress())
        );
    }
}