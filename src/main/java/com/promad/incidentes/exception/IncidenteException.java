package com.promad.incidentes.exception;

public class IncidenteException extends RuntimeException {

    public IncidenteException(String message) {
        super(message);
    }

    public IncidenteException(String message, Throwable cause) {
        super(message, cause);
    }
}
