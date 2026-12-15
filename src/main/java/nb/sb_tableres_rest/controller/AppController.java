package nb.sb_tableres_rest.controller;

import nb.sb_tableres_rest.dto.*;
import nb.sb_tableres_rest.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
public class AppController {
    private final AppService service;

    @Autowired
    public AppController(AppService service) {
        this.service = service;
    }

    @GetMapping("/restaurant/all")
    public ResponseEntity<RestaurantResponseDTO> getAllRestaurants() {
        return ResponseEntity.ok(service.getAllRestaurants());
    }

    @PostMapping("/restaurant/available")
    public ResponseEntity<AvailableTimeResponseDTO> getAvailableTime(@RequestBody AvailableTimeRequestDTO dto) {
        return ResponseEntity.ok(service.getAvailableTimes(dto));
    }

    @PostMapping("/restaurant/reserve")
    public ResponseEntity<SimpleResponseDTO> reserve(@RequestBody ReserveRequestDTO dto) {
        return ResponseEntity.ok(service.reserve(dto));
    }
}
