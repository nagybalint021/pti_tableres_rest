package nb.sb_tableres_rest.dto;

import java.time.LocalDate;

public class AvailableTimeRequestDTO {
    private Integer restaurantId;
    private LocalDate day;
    private Integer person;

    public AvailableTimeRequestDTO(Integer restaurantId, LocalDate day, Integer person) {
        this.restaurantId = restaurantId;
        this.day = day;
        this.person = person;
    }

    public Integer getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Integer restaurantId) {
        this.restaurantId = restaurantId;
    }

    public LocalDate getDay() {
        return day;
    }

    public void setDay(LocalDate day) {
        this.day = day;
    }

    public Integer getPerson() {
        return person;
    }

    public void setPerson(Integer person) {
        this.person = person;
    }
}
