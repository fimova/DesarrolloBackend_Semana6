package com.duoc.Semana6.Exception;

//errores controlados
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
