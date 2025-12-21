package eu.profinit.education.flightlog.person.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Domain model representing an authenticated user within the flight log system.
 * <p>
 * This class carries identity information and authorization roles, linking
 * a system user to their corresponding club member profile via {@code memberId}.
 * It is typically used during the authentication process and for checking
 * permissions across the application.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    /**
     * The unique identifier of the club member associated with this user.
     * This ID links the user to their personal and flight data in the database.
     */
    private Long memberId;

    /**
     * The user's given name.
     */
    private String firstName;

    /**
     * The user's family name.
     */
    private String lastName;

    /**
     * A list of security roles or authorities assigned to the user
     * (e.g., "ROLE_ADMIN", "ROLE_PILOT").
     * These roles determine access to specific REST endpoints and UI features.
     */
    private List<String> roles;
}