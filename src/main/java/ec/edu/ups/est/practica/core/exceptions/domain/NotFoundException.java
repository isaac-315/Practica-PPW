package ec.edu.ups.est.practica.core.exceptions.domain;

import org.springframework.http.HttpStatus;

import ec.edu.ups.est.practica.core.exceptions.base.ApplicationException;

public class NotFoundException extends ApplicationException {

    public NotFoundException(String message){
        super(HttpStatus.NOT_FOUND, message);
    }
}