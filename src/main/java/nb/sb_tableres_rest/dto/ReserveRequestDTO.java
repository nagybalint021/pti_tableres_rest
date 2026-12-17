package nb.sb_tableres_rest.dto;

import java.time.LocalDate;

public class ReserveRequestDTO {
    private Integer restaurantId;
    private String name;
    private String email;
    private Integer person;
    private LocalDate day;
    private Integer startTime;
    private Integer endTime;

    public ReserveRequestDTO(Integer restaurantId, String name, String email, Integer person, LocalDate day, Integer startTime, Integer endTime) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.email = email;
        this.person = person;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Integer getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Integer restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getPerson() {
        return person;
    }

    public void setPerson(Integer person) {
        this.person = person;
    }

    public LocalDate getDay() {
        return day;
    }

    public void setDay(LocalDate day) {
        this.day = day;
    }

    public Integer getStartTime() {
        return startTime;
    }

    public void setStartTime(Integer startTime) {
        this.startTime = startTime;
    }

    public Integer getEndTime() {
        return endTime;
    }

    public void setEndTime(Integer endTime) {
        this.endTime = endTime;
    }
}
