package ru.akvine.cubiq.exceptions;

public class CrudException extends RuntimeException {
    public CrudException(String message) {
        super(message);
    }
}
