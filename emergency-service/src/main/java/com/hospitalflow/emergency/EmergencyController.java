
package com.hospitalflow.emergency;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/emergency")
public class EmergencyController {

    private final EmergencyService emergencyService;

    public EmergencyController(EmergencyService emergencyService) {
        this.emergencyService = emergencyService;
    }

    public record EmergencyRequest(
            @NotBlank(message = "Patient name is required")
            String patientName,

            @NotBlank(message = "Condition is required")
            String condition,

            @NotBlank(message = "Bed type is required")
            String bedType
    ) {}

    @PostMapping("/register")
    public ResponseEntity<EmergencyAdmission> registerPatient(
            @Valid @RequestBody EmergencyRequest request) {

        EmergencyAdmission admission = emergencyService.register(
                request.patientName(),
                request.condition(),
                request.bedType()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(admission);
    }

    @GetMapping
    public List<EmergencyAdmission> getAllAdmissions() {
        return emergencyService.getAllAdmissions();
    }

    @GetMapping("/{id}")
    public EmergencyAdmission getAdmission(@PathVariable Long id) {
        return emergencyService.getAdmission(id);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleIllegalState(
            IllegalStateException ex) {

        HttpStatus status = ex.getMessage() != null
                && ex.getMessage().startsWith("No available bed")
                ? HttpStatus.CONFLICT
                : HttpStatus.SERVICE_UNAVAILABLE;

        return ResponseEntity.status(status)
                .body(Map.of("error", ex.getMessage()));
    }
}
