package com.hospitalflow.emergency;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/emergencies")
public class EmergencyController {
 private final EmergencyService service; public EmergencyController(EmergencyService service){this.service=service;}
 @PostMapping public Map<String,Object> register(@RequestBody Map<String,String> req){return service.register(req.get("patientName"),req.get("severity"),req.get("requiredBedType"));}
}
