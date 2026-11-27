
package com.hospitalflow.emergency;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "emergency_admissions")
public class EmergencyAdmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String condition;

    @Column(nullable = false)
    private String bedType;

    @Column(nullable = false)
    private String bedNumber;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private LocalDateTime admittedAt;

    protected EmergencyAdmission() {
    }

    public EmergencyAdmission(
            String patientName,
            String condition,
            String bedType,
            String bedNumber) {

        this.patientName = patientName;
        this.condition = condition;
        this.bedType = bedType;
        this.bedNumber = bedNumber;
        this.status = "ADMITTED";
        this.admittedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getPatientName() { return patientName; }
    public String getCondition() { return condition; }
    public String getBedType() { return bedType; }
    public String getBedNumber() { return bedNumber; }
    public String getStatus() { return status; }
    public LocalDateTime getAdmittedAt() { return admittedAt; }
}

