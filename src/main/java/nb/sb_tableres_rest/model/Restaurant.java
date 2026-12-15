package nb.sb_tableres_rest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table
public class Restaurant {
    @Id
    @Column
    private Integer id;

    @Column
    private String name;

    @Column
    private Integer capacity;

    @Column
    private Integer open;

    @Column
    private Integer close;

    public Restaurant(Integer id, String name, Integer capacity, Integer open, Integer close) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.open = open;
        this.close = close;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getOpen() {
        return open;
    }

    public void setOpen(Integer open) {
        this.open = open;
    }

    public Integer getClose() {
        return close;
    }

    public void setClose(Integer close) {
        this.close = close;
    }
}
