package ru.akvine.cubiq.exceptions;

public class LoadCsvFileException extends RuntimeException {
    public LoadCsvFileException(String message, Throwable ex) {
        super(message, ex);
    }
}
