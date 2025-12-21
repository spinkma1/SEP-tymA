package eu.profinit.education.flightlog.airplane;

import eu.profinit.education.flightlog.common.JpaConstants;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

/**
 * Represents an airplane entity used within a flight log.
 * <p>
 * This is a JPA {@link Embeddable} value object that can represent either:
 * <ul>
 * <li>A <b>Club Airplane</b>: A registered aircraft owned by the club (linked via {@link ClubAirplane}).</li>
 * <li>A <b>Guest Airplane</b>: An external aircraft defined by its immatriculation and type strings.</li>
 * </ul>
 * * The class uses Lombok to handle boilerplate for getters, setters, and the Builder pattern.
 */
@Embeddable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor(access = PACKAGE)
@AllArgsConstructor(access = PRIVATE)
public class Airplane {

    /**
     * Reference to a registered club airplane.
     * If this is null, the airplane is treated as a guest airplane.
     */
    @ManyToOne
    @JoinColumn(name = JpaConstants.Columns.REGISTERED_AIRPLANE_ID)
    private ClubAirplane clubAirplane;

    /**
     * Registration mark (immatriculation) for guest aircraft.
     */
    private String guestAirplaneImmatriculation;

    /**
     * Model or category name for guest aircraft.
     */
    private String guestAirplaneType;

    /**
     * Factory method to create an instance representing a club-owned airplane.
     *
     * @param clubAirplane the registered club airplane entity
     * @return a new Airplane instance linked to the club airplane
     */
    public static Airplane clubAirplane(ClubAirplane clubAirplane) {
        return Airplane.builder().clubAirplane(clubAirplane).build();
    }

    /**
     * Factory method to create an instance representing a guest airplane.
     *
     * @param immatriculation the registration mark of the guest plane
     * @param type the type/model of the guest plane
     * @return a new Airplane instance containing guest details
     */
    public static Airplane guestAirplane(String immatriculation, String type) {
        return Airplane.builder().guestAirplaneImmatriculation(immatriculation).guestAirplaneType(type).build();
    }

    /**
     * Provides a unified way to retrieve the immatriculation regardless of whether
     * the airplane is a club or guest plane.
     *
     * @return the immatriculation string from the club entity if present,
     * otherwise the guest immatriculation.
     */
    public String getSafeImmatriculation(){
        if (clubAirplane == null) {
            return guestAirplaneImmatriculation;
        } else {
            return clubAirplane.getImmatriculation();
        }
    }

    /**
     * Provides a unified way to retrieve the aircraft type regardless of whether
     * the airplane is a club or guest plane.
     *
     * @return the type string from the club entity (via its Type relation) if present,
     * otherwise the guest airplane type.
     */
    public String getSafeType(){
        if (clubAirplane != null) {
            return clubAirplane.getType() != null ? clubAirplane.getType().getType() : null;
        } else {
            return guestAirplaneType;
        }
    }
}