package com.hospitalflow.bed;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class BedService {
 private final BedRepository repository;
 public BedService(BedRepository repository){this.repository=repository;}
 public List<Bed> getAllBeds(){return repository.findAll();}
 public List<Bed> getAvailableBeds(){return repository.findByOccupiedFalse();}
 @Transactional
 public Bed allocateBed(String type){
  Bed bed=repository.lockAvailableBed(type).orElseThrow(()->new BedUnavailableException("No available bed of type: "+type));
  bed.setOccupied(true); return repository.save(bed);
 }
 public Bed addBed(String bedNumber,String type){return repository.save(new Bed(bedNumber,type));}
}
