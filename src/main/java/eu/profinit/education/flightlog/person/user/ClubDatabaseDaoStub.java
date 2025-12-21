package eu.profinit.education.flightlog.person.user;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Stub implementation of the {@link ClubDatabaseDao} for development and testing.
 * <p>
 * This component is only active when the {@code "stub"} Spring profile is enabled.
 * It provides a hardcoded list of users to simulate a member database,
 * allowing the application to run without external dependencies.
 */
@Component
@Profile("stub")
public class ClubDatabaseDaoStub implements ClubDatabaseDao {

    /**
     * Role designation for users authorized to act as pilots.
     */
    public static final String ROLE_PILOT = "PILOT";

    /**
     * Role designation for users with administrative or ground-handling permissions.
     */
    public static final String ROLE_BACKOFFICE = "BACKOFFICE";

    /**
     * Returns a static, hardcoded list of {@link User} objects.
     * <p>
     * The list includes a variety of user configurations, including single-role pilots,
     * single-role backoffice staff, and users with administrative privileges
     * (both roles).
     *
     * @return a list of simulated club users
     */
    @Override
    public List<User> getUsers() {
        return List.of(
            new User(1L, "Kamila", "Spoustová", List.of(ROLE_PILOT)),
            new User(2L, "Naděžda", "Pavelková", List.of(ROLE_PILOT)),
            new User(3L, "Silvie", "Hronová", List.of(ROLE_PILOT)),
            new User(9L, "Miloš", "Korbel", List.of(ROLE_PILOT, ROLE_BACKOFFICE)),
            new User(10L, "Petr", "Hrubec", List.of(ROLE_PILOT, ROLE_BACKOFFICE)),
            new User(13L, "Michal", "Vyvlečka", List.of(ROLE_BACKOFFICE))
        );
    }
}