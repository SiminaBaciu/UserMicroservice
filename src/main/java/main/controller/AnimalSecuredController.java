package main.controller;

import main.dto.AnimalDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/animal-secured")
public class AnimalSecuredController {

    @Autowired
    private RestTemplate restTemplate;

    private final String animalServiceUrl = "http://animal-service:8082/animal";

    @PostMapping("/getAllAnimalsUser")
    public ResponseEntity<?> getAllAnimalsUser() {
        try {
            final String url = animalServiceUrl + "/getAllAnimalsUser";
            ResponseEntity<List<AnimalDTO>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    HttpEntity.EMPTY,
                    new ParameterizedTypeReference<List<AnimalDTO>>() {}
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error fetching animals (user): " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching animals");
        }
    }

    @PostMapping("/getAllAnimals")
    public ResponseEntity<?> getAllAnimalsAdmin() {
        try {
            final String url = animalServiceUrl + "/getAllAnimals";
            ResponseEntity<List<AnimalDTO>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    HttpEntity.EMPTY,
                    new ParameterizedTypeReference<List<AnimalDTO>>() {}
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error fetching animals (admin): " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching animals");
        }
    }

    @PostMapping("/{id}")
    public ResponseEntity<?> getAnimalById(@PathVariable Long id) {
        try {
            final String url = animalServiceUrl + "/" + id;
            ResponseEntity<AnimalDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    HttpEntity.EMPTY,
                    AnimalDTO.class
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error fetching animal by id: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching animal");
        }
    }

    @PostMapping
    public ResponseEntity<?> insertAnimal(@RequestBody AnimalDTO animalDTO) {
        try {
            final String url = animalServiceUrl;
            HttpEntity<AnimalDTO> requestEntity = new HttpEntity<>(animalDTO);
            ResponseEntity<AnimalDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    AnimalDTO.class
            );
            return ResponseEntity.status(HttpStatus.OK).body(response.getBody());
        } catch (Exception e) {
            System.out.println("Error inserting animal: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inserting animal");
        }
    }

    @PostMapping("/update")
    public ResponseEntity<?> updateAnimal(@RequestBody AnimalDTO animalDTO) {
        try {
            final String url = animalServiceUrl + "/update";
            HttpEntity<AnimalDTO> requestEntity = new HttpEntity<>(animalDTO);
            ResponseEntity<AnimalDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    AnimalDTO.class
            );
            return ResponseEntity.status(HttpStatus.OK).body(response.getBody());
        } catch (Exception e) {
            System.out.println("Error updating animal: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating animal");
        }
    }

    @PostMapping("/delete")
    public ResponseEntity<?> deleteAnimal(@RequestBody AnimalDTO animalDTO) {
        try {
            final String url = animalServiceUrl + "/delete";
            HttpEntity<AnimalDTO> requestEntity = new HttpEntity<>(animalDTO);

            restTemplate.exchange(url, HttpMethod.POST, requestEntity, Void.class);

            // same pattern as device controller: return updated list
            return getAllAnimalsAdmin();
        } catch (Exception e) {
            System.out.println("Error deleting animal: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting animal");
        }
    }

    @PostMapping("/search")
    public ResponseEntity<?> searchAnimals(@RequestBody AnimalDTO searchDTO) {
        try {
            final String url = animalServiceUrl + "/search";
            HttpEntity<AnimalDTO> requestEntity = new HttpEntity<>(searchDTO);

            ResponseEntity<List<AnimalDTO>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    new ParameterizedTypeReference<List<AnimalDTO>>() {}
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error searching animals: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error searching animals");
        }
    }

    @PostMapping("/sortByColor")
    public ResponseEntity<?> sortByColor() {
        try {
            final String url = animalServiceUrl + "/sortByColor";
            ResponseEntity<List<AnimalDTO>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    HttpEntity.EMPTY,
                    new ParameterizedTypeReference<List<AnimalDTO>>() {}
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error sorting animals: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error sorting animals");
        }
    }

    @PostMapping("/getOldestAnimal")
    public ResponseEntity<?> getOldestAnimal() {
        try {
            final String url = animalServiceUrl + "/getOldestAnimal";
            ResponseEntity<AnimalDTO> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    HttpEntity.EMPTY,
                    AnimalDTO.class
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error fetching oldest animal: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching oldest animal");
        }
    }

    @PostMapping("/checkBreed")
    public ResponseEntity<?> checkBreed(@RequestBody AnimalDTO animalDTO) {
        try {
            final String url = animalServiceUrl + "/checkBreed";
            HttpEntity<AnimalDTO> requestEntity = new HttpEntity<>(animalDTO);

            ResponseEntity<Object> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    Object.class
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            System.out.println("Error checking breed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error checking breed");
        }
    }
}
