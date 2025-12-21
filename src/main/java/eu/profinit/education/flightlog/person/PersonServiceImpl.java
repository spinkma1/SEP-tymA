package eu.profinit.education.flightlog.person;

import eu.profinit.education.flightlog.person.user.ClubDatabaseDao;
import eu.profinit.education.flightlog.person.user.User;
import eu.profinit.education.flightlog.common.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the {@link PersonService} interface.
 * <p>
 * This service manages the lifecycle of {@link Person} entities, coordinating
 * data between the local persistence layer and the external club database.
 * It handles the "Just-In-Time" creation of local person records when a club
 * member or guest participates in a flight.
 */
@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;
    private final ClubDatabaseDao clubDatabaseDao;

    /**
     * Retrieves all current club members from the external database.
     * <p>
     * Converts external {@link User} objects into local {@link PersonTo}
     * transfer objects for display in the user interface.
     *
     * @return a list of club members as DTOs.
     */
    @Override
    public List<PersonTo> getClubMembers() {
        return clubDatabaseDao.getUsers().stream()
            .map(this::convert2To)
            .toList();
    }

    /**
     * Resolves a {@link Person} entity based on a transfer object.
     * <p>
     * The resolution logic follows these rules:
     * <ul>
     * <li>If the DTO has a {@code memberId}:
     * <ol>
     * <li>Verify the member exists in the external {@link ClubDatabaseDao}.</li>
     * <li>Check if a local {@link Person} already exists for this ID.</li>
     * <li>If not, create and save a new {@code CLUB_MEMBER} entity locally.</li>
     * </ol>
     * </li>
     * <li>If the DTO has no {@code memberId}:
     * <ol>
     * <li>Create and save a new {@code GUEST} entity with the provided details and address.</li>
     * </ol>
     * </li>
     * </ul>
     *
     * @param personTo the DTO containing person details; can be null.
     * @return the persisted {@link Person} entity, or {@code null} if the input was null.
     * @throws NotFoundException if the provided memberId does not exist in the club database.
     */
    @Override
    public Person getExistingOrCreatePerson(PersonTo personTo) {
        if (personTo == null) {
            return null;
        }
        if (personTo.getMemberId() != null) {
            User userFromBackend = getClubMemberById(personTo.getMemberId());
            Optional<Person> maybeClubMember = personRepository.findByMemberId(userFromBackend.getMemberId());
            if (maybeClubMember.isPresent()) {
                return maybeClubMember.get();
            } else {
                Person clubMember = new Person(Person.Type.CLUB_MEMBER, personTo.getMemberId(), userFromBackend.getFirstName(), userFromBackend.getLastName());
                return personRepository.save(clubMember);
            }
        } else {
            Person guest = createGuestEntity(personTo);
            return personRepository.save(guest);
        }
    }

    /**
     * Searches the external club database for a specific member by ID.
     *
     * @param memberId the external membership ID.
     * @return the User found in the external system.
     * @throws NotFoundException if no member matches the given ID.
     */
    private User getClubMemberById(long memberId) {
        return clubDatabaseDao.getUsers().stream()
            .filter(user -> user.getMemberId() == memberId)
            .findFirst()
            .orElseThrow(() -> new NotFoundException("Club member with ID {} does not exist.", memberId));
    }

    /**
     * Maps a {@link PersonTo} DTO to a new {@link Person} entity of type {@code GUEST}.
     */
    private Person createGuestEntity(PersonTo personTo) {
        Address address = null;
        if (personTo.getAddress() != null) {
            address = new Address(personTo.getAddress().getStreet(), personTo.getAddress().getCity(), personTo.getAddress().getPostalCode(), personTo.getAddress().getCountry());
        }
        return new Person(Person.Type.GUEST, personTo.getFirstName(), personTo.getLastName(), address);
    }

    /**
     * Maps an external {@link User} model to a local {@link PersonTo} DTO.
     */
    private PersonTo convert2To(User user) {
        return PersonTo.ofClubMember(user.getMemberId(), user.getFirstName(), user.getLastName());
    }

}