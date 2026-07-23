package ec.edu.ups.est.practica.products.dto;

public class OperationResponseDto {
    private String message;

    public OperationResponseDto() {
    }

    public OperationResponseDto(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    
}
