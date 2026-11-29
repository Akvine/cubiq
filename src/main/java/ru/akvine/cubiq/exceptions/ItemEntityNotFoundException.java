package ru.akvine.cubiq.exceptions;

public class ItemEntityNotFoundException extends CrudException {
    public ItemEntityNotFoundException(String message) {
        super(message);
    }
}
