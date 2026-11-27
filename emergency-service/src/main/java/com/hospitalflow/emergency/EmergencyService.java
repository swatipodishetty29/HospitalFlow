
package com.hospitalflow.emergency;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class EmergencyService {

    private final RestTemplate restTemplate;
    private final EmergencyAdmissionRepository repository;

    @Value("${bed-service.url}")
    private String bedServiceUrl;

    public EmergencyService(
            RestTemplate restTemplate,
            EmergencyAdmissionRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    public EmergencyAdmission register(
            String patientName,
            String condition,
            String bedType) {

        Map<String, String> request = Map.of(
                "type", bedType
        );

        HttpEntity<Map<String, String>> entity =
                new HttpEntity<>(request);

        try {
            ResponseEntity<Map<String, Object>> response =
                    restTemplate.exchange(
                            bedServiceUrl + "/api/beds/allocate",
                            HttpMethod.POST,
                            entity,
                            new ParameterizedTypeReference<>() {}
                    );

            Map<String, Object> bedDetails = response.getBody();

            if (bedDetails == null ||
                    bedDetails.get("bedNumber") == null ||
                    bedDetails.get("bedType") == null) {
                throw new IllegalStateException(
                        "Invalid response from Bed Service"
                );
            }

            EmergencyAdmission admission =
                    new EmergencyAdmission(
                            patientName,
                            condition,
                            bedType,
                            bedDetails.get("bedNumber").toString()
                    );

            return repository.save(admission);

        } catch (HttpStatusCodeException ex) {

            if (ex.getStatusCode() == HttpStatus.CONFLICT) {
                throw new IllegalStateException(
                        "No available bed for type: " + bedType
                );
            }

            throw new IllegalStateException(
                    "Bed Service returned an error: " + ex.getStatusCode()
            );

        } catch (RestClientException ex) {

            throw new IllegalStateException(
                    "Unable to communicate with Bed Service"
            );
        }
    }

    public java.util.List<EmergencyAdmission> getAllAdmissions() {
        return repository.findAll();
    }

    public EmergencyAdmission getAdmission(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Admission not found: " + id
                ));
    }
}
