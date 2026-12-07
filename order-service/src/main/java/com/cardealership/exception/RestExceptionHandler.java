package com.cardealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(StorageServiceUnavailableException.class)
    public ProblemDetail handleStorageUnavailable(StorageServiceUnavailableException exception) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.SERVICE_UNAVAILABLE);
        problem.setTitle("StorageService unavailable");
        problem.setDetail(exception.getMessage());
        return problem;
    }

    @ExceptionHandler(AvailableStorageCarNotFoundException.class)
    public ProblemDetail handleAvailableStorageCarNotFound(AvailableStorageCarNotFoundException exception) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problem.setTitle("Available car not found");
        problem.setDetail(exception.getMessage());
        return problem;
    }
}
