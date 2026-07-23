package ec.edu.ups.est.practica.core.exceptions.base;

import org.springframework.http.HttpStatus;

public class ApplicationException extends RuntimeException{

    private final HttpStatus status;

    protected ApplicationException(HttpStatus status, String message){
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus(){
        return status;
    }
}