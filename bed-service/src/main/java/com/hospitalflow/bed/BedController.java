package com.hospitalflow.bed;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/beds")
public class BedController {
 private final BedService service; public BedController(BedService service){this.service=service;}
 @GetMapping public List<Bed> getBeds(){return service.getAllBeds();}
 @GetMapping("/available") public List<Bed> getAvailableBeds(){return service.getAvailableBeds();}
 @PostMapping("/allocate") public Map<String,Object> allocate(@RequestBody Map<String,String> request){Bed b=service.allocateBed(request.get("type"));return Map.of("bedNumber",b.getBedNumber(),"bedType",b.getType(),"status","ALLOCATED");}
 @PostMapping public Bed addBed(@RequestBody Map<String,String> request){return service.addBed(request.get("bedNumber"),request.get("type"));}
 @ExceptionHandler(BedUnavailableException.class) public ResponseEntity<Map<String,String>> unavailable(BedUnavailableException ex){return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error",ex.getMessage()));}
}
