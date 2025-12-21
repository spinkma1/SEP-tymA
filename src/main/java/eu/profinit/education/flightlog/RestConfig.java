package eu.profinit.education.flightlog;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.format.DateTimeFormatter;

/**
 * Configuration class for REST and Web MVC settings.
 * <p>
 * This class configures global CORS permissions to allow frontend integration
 * and customizes Jackson's ObjectMapper to ensure standardized handling of
 * Java 8 Date/Time types.
 */
@Configuration
public class RestConfig {

    /**
     * Configures Cross-Origin Resource Sharing (CORS).
     * <p>
     * As currently configured, this allows requests from any origin to any endpoint.
     * This simplifies development when the frontend (Aurelia)
     * is running on a different port than the backend.
     *
     * @return a {@link WebMvcConfigurer} with global CORS mappings.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(@NonNull CorsRegistry registry) {
                // Allows all origins, methods, and headers for all URL paths
                registry.addMapping("/**");
            }
        };
    }

    /**
     * Customizes the Jackson {@link com.fasterxml.jackson.databind.ObjectMapper}.
     * <p>
     * Registers the {@link JavaTimeModule} to support {@code java.time} types and
     * enforces the {@code ISO_DATE_TIME} format for {@link java.time.LocalDateTime}.
     * This ensures consistency in date strings (e.g., "2025-12-21T12:00:00")
     * across all API responses.
     *
     * @return a builder configured with JSR-310 support and ISO serializers.
     */
    @Bean
    public Jackson2ObjectMapperBuilder jackson2ObjectMapperBuilder() {
        return new Jackson2ObjectMapperBuilder()
            .modules(new JavaTimeModule())
            .serializers(new LocalDateTimeSerializer(DateTimeFormatter.ISO_DATE_TIME));
    }
}