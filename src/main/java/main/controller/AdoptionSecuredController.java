package main.controller;

import main.dto.AdoptionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/adoption-secured")
public class AdoptionSecuredController {

    @Autowired
    private RestTemplate restTemplate;

    // inside docker network
    private final String adoptionServiceUrl = "http://adoption-service:8083/adoption";

    @PostMapping("/getAllAdoptions")
    public ResponseEntity<?> getAllAdoptions() {
        try {
            final String url = adoptionServiceUrl + "/getAllAdoptions";
            ResponseEntity<List<AdoptionDTO>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    HttpEntity.EMPTY,
                    new ParameterizedTypeReference<List<AdoptionDTO>>() {}
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error fetching all adoptions: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching adoptions");
        }
    }

    @PostMapping("/getUserAdoptions")
    public ResponseEntity<?> getUserAdoptions(@RequestBody AdoptionDTO dto) {
        try {
            final String url = adoptionServiceUrl + "/getUserAdoptions";
            HttpEntity<AdoptionDTO> requestEntity = new HttpEntity<>(dto);

            ResponseEntity<List<AdoptionDTO>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    new ParameterizedTypeReference<List<AdoptionDTO>>() {}
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error fetching user adoptions: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching user adoptions");
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> createAdoption(@RequestBody AdoptionDTO dto) {
        try {
            final String url = adoptionServiceUrl + "/create";
            HttpEntity<AdoptionDTO> requestEntity = new HttpEntity<>(dto);

            ResponseEntity<AdoptionDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    AdoptionDTO.class
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error creating adoption: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating adoption");
        }
    }

    @PostMapping("/delete")
    public ResponseEntity<?> deleteAdoption(@RequestBody AdoptionDTO dto) {
        try {
            final String url = adoptionServiceUrl + "/delete";
            HttpEntity<AdoptionDTO> requestEntity = new HttpEntity<>(dto);

            ResponseEntity<Void> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    Void.class
            );

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            System.out.println("Error deleting adoption: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting adoption");
        }
    }

}
