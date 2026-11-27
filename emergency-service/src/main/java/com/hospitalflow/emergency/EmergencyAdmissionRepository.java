
package com.hospitalflow.emergency;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmergencyAdmissionRepository
        extends JpaRepository<EmergencyAdmission, Long> {

    List<EmergencyAdmission> findByStatus(String status);

    List<EmergencyAdmission> findByBedType(String bedType);
}
