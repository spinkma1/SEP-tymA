package eu.profinit.education.flightlog.airplane;

import eu.profinit.education.flightlog.person.ClubAirplaneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the {@link AirplaneService} interface.
 * <p>
 * This service provides concrete logic for managing airplanes, specifically
 * interacting with the {@link ClubAirplaneRepository} to perform database operations.
 */
@Service
@RequiredArgsConstructor
public class AirplaneServiceImpl implements AirplaneService {

    /**
     * Repository for accessing registered club airplane data.
     */
    private final ClubAirplaneRepository clubAirplaneRepository;

    /**
     * Retrieves all club airplanes from the database, sorted by their registration mark.
     * <p>
     * The process follows these steps:
     * <ol>
     * <li>Fetch all {@code ClubAirplane} entities sorted by {@code immatriculation} ascending.</li>
     * <li>Stream the resulting list.</li>
     * <li>Map each entity to a DTO using the {@link AirplaneTo#fromEntity} mapper method.</li>
     * <li>Collect the results into a list.</li>
     * </ol>
     *
     * @return a sorted list of {@link AirplaneTo} objects.
     */
    @Override
    public List<AirplaneTo> getClubAirplanes() {
        return clubAirplaneRepository.findAll(Sort.by("immatriculation"))
            .stream()
            .map(AirplaneTo::fromEntity)
            .toList();
    }
}