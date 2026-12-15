package nb.sb_tableres_rest.dto;

public class SimpleResponseDTO {
    private String message;

    public SimpleResponseDTO(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
