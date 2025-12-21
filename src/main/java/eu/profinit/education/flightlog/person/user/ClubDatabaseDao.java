package eu.profinit.education.flightlog.person.user;

import java.util.List;

/**
 * Data Access Object interface for interacting with the external Club Membership Database.
 * <p>
 * This interface abstracts the source of user and member data, allowing the application
 * to fetch a unified list of authorized users regardless of whether they are stored
 * in a local database, an LDAP directory, or a third-party CRM.
 */
public interface ClubDatabaseDao {

    /**
     * Retrieves all authorized users from the club's master directory.
     * <p>
     * The resulting list contains {@link User} objects populated with identity
     * details (names, IDs) and security permissions (roles).
     *
     * @return a list of all {@link User} instances found in the source system;
     * returns an empty list if no users are found.
     */
    List<User> getUsers();

}