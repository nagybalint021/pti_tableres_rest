package nb.sb_tableres_rest.dto;

import java.util.List;

public class RestaurantResponseDTO {
    private List<RestaurantDTO> restaurants;

    public RestaurantResponseDTO(List<RestaurantDTO> restaurants) {
        this.restaurants = restaurants;
    }

    public List<RestaurantDTO> getRestaurants() {
        return restaurants;
    }

    public void setRestaurants(List<RestaurantDTO> restaurants) {
        this.restaurants = restaurants;
    }
}
