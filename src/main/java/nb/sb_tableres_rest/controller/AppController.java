package nb.sb_tableres_rest.controller;

import nb.sb_tableres_rest.dto.RestaurantResponseDTO;
import nb.sb_tableres_rest.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
