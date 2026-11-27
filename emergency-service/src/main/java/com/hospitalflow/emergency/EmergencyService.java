package com.hospitalflow.emergency;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.HttpStatusCode;
import java.util.*;
@Service
public class EmergencyService {
 private final RestClient client=RestClient.builder().baseUrl("http://localhost:8081").build();
 public Map<String,Object> register(String name,String severity,String bedType){
  String id=UUID.randomUUID().toString();
  try { Map response=client.post().uri("/api/beds/allocate").body(Map.of("type",bedType)).retrieve().body(Map.class);
   return Map.of("emergencyId",id,"patientName",name,"severity",severity,"status","BED_ALLOCATED","bedNumber",response.get("bedNumber"));
  } catch(org.springframework.web.client.HttpClientErrorException.Conflict ex){return Map.of("emergencyId",id,"patientName",name,"severity",severity,"status","BED_UNAVAILABLE","message","No bed currently available");}
  catch(Exception ex){return Map.of("emergencyId",id,"patientName",name,"severity",severity,"status","BED_SERVICE_ERROR","message","Bed service unavailable");}
 }
}
