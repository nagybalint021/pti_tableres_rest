package nb.sb_tableres_rest.dto;

public class RestaurantDTO {
    private Integer id;
    private String name;
    private Integer capacity;
    private Integer open;
    private Integer close;

    public RestaurantDTO(Integer id, String name, Integer capacity, Integer open, Integer close) {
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
