package nb.sb_tableres_rest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Table
public class Reservation {
    @Id
    @Column
    private Integer id;

    @Column
    private Integer restaurant_id;

    @Column
    private String name;

    @Column
    private String email;

    @Column
    private Integer person;

    @Column
    private LocalDate day;

    @Column
    private Integer startTime;

    @Column
    private Integer endTime;

    public Reservation(Integer id, Integer restaurant_id, String name, String email, Integer person, LocalDate day, Integer startTime, Integer endTime) {
        this.id = id;
        this.restaurant_id = restaurant_id;
        this.name = name;
        this.email = email;
        this.person = person;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(Integer restaurant_id) {
        this.restaurant_id = restaurant_id;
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
