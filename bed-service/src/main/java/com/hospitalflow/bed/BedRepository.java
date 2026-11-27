package com.hospitalflow.bed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface BedRepository extends JpaRepository<Bed,Long> {
 List<Bed> findByOccupiedFalse();
 @Query(value="SELECT * FROM beds WHERE type=:type AND occupied=false ORDER BY id LIMIT 1 FOR UPDATE",nativeQuery=true)
 Optional<Bed> lockAvailableBed(@Param("type") String type);
}
