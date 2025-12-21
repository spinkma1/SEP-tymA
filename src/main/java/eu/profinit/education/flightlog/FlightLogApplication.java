package eu.profinit.education.flightlog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main entry point for the Flight Log application.
 * <p>
 * This class initializes the Spring Boot framework, which performs the following tasks:
 * <ul>
 * <li><b>@SpringBootConfiguration:</b> Permits registration of extra beans in the context.</li>
 * <li><b>@EnableAutoConfiguration:</b> Automatically configures Spring based on jar dependencies (e.g., H2, JPA, Web).</li>
 * <li><b>@ComponentScan:</b> Scans for components, services, and controllers in the {@code eu.profinit.education.flightlog} package.</li>
 * </ul>
 */
@SpringBootApplication
public class FlightLogApplication {

    /**
     * Main method used to launch the application from the command line or an IDE.
     * * @param args Command line arguments passed to the application.
     */
    public static void main(String[] args) {
        SpringApplication.run(FlightLogApplication.class, args);
    }

}