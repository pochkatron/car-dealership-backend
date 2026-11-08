package org.example.exception;

public class AvailableStorageCarNotFoundException extends RuntimeException {

    public AvailableStorageCarNotFoundException(String message) {
        super(message);
    }
}
