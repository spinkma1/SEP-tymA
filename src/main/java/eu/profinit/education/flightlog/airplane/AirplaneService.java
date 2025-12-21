package eu.profinit.education.flightlog.airplane;

import java.util.List;

/**
 * Service interface defining business operations for airplane management.
 */
public interface AirplaneService {

    /**
     * Retrieves all airplanes that are registered members of the club fleet.
     * <p>
     * The implementation should fetch internal {@code ClubAirplane} entities and
     * map them to {@link AirplaneTo} Data Transfer Objects for use in the
     * presentation layer.
     *
     * @return a list of {@link AirplaneTo} representing the current club fleet;
     * returns an empty list if no club airplanes are found.
     */
    List<AirplaneTo> getClubAirplanes();

}