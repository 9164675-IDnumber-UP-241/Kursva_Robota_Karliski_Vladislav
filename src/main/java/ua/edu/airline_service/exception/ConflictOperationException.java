package ua.edu.airline_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ConflictOperationException extends RuntimeException {
    public ConflictOperationException(String message) {
        super(message);
    }
}