package ec.edu.ups.est.practica.core.exceptions.domain;

import org.springframework.http.HttpStatus;

import ec.edu.ups.est.practica.core.exceptions.base.ApplicationException;


public class BadRequestException extends ApplicationException {

    // Cambiado a public para que se pueda usar fuera del paquete core
    public BadRequestException(String message){
        super(HttpStatus.BAD_REQUEST, message);
    }
}