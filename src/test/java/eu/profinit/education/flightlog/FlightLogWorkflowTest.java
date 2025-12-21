package eu.profinit.education.flightlog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * End-to-end integration test for the Flight Log workflow.
 * <p>
 * This test uses a full servlet environment to verify that the REST endpoints,
 * service layer, and database work together correctly. It simulates a user
 * checking active flights, recording a landing, and initiating a takeoff.
 */
@ActiveProfiles("app-test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FlightLogWorkflowTest extends IntegrationTestBase {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * Verifies the full landing lifecycle:
     * <ol>
     * <li>Retrieve flights currently "In Air" via GET.</li>
     * <li>Post a landing event for a specific flight.</li>
     * <li>Verify the flight is removed from the "In Air" list.</li>
     * </ol>
     */
    @Test
    void flightsInAirAndLanding() throws Exception {
        // Fetch active flights
        ResponseEntity<List<Map<?, ?>>> flightsResponse = restTemplate.exchange(
            "/flight/inAir", HttpMethod.GET, null, new ParameterizedTypeReference<>() {});

        List<Map<?, ?>> flightsBefore = flightsResponse.getBody();
        int initialFlightsCount = flightsBefore.size();

        assertTrue(initialFlightsCount >= 1, "There should be at least one flight");
        assertEquals(5, flightsBefore.get(0).get("id"));

        // Record a landing using JSON input from resources
        String inputJson = readFileToString("landInput.json");
        HttpEntity<String> request = createRequestEntityWithHeaders(inputJson);
        ResponseEntity<Object> response = restTemplate.exchange("/flight/land", HttpMethod.POST, request, Object.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());

        // Refresh and verify count decreased
        ResponseEntity<List<Map<?, ?>>> flightsResponse2 = restTemplate.exchange(
            "/flight/inAir", HttpMethod.GET, null, new ParameterizedTypeReference<>() {});

        assertEquals(initialFlightsCount - 1, flightsResponse2.getBody().size());
    }

    /**
     * Verifies that the system correctly processes a new takeoff request.
     * Uses a complex JSON payload representing both a towplane and a glider.
     */
    @Test
    void takeoff() throws Exception {
        String inputJson = readFileToString("takeoffInput.json");
        HttpEntity<String> request = createRequestEntityWithHeaders(inputJson);

        ResponseEntity<Object> response = restTemplate.exchange("/flight/takeoff", HttpMethod.POST, request, Object.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    /**
     * Helper to set standard JSON headers for REST requests.
     */
    private HttpEntity<String> createRequestEntityWithHeaders(String inputJson) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        return new HttpEntity<>(inputJson, headers);
    }

    /**
     * Helper to load JSON payloads from the test resources folder.
     */
    private String readFileToString(String fileName) throws IOException, URISyntaxException {
        return new String(Files.readAllBytes(Paths.get(Objects.requireNonNull(
            getClass().getClassLoader().getResource(fileName)).toURI())));
    }
}
