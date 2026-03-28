package com.patient.management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * =============================================
 * CUSTOM EXCEPTION - Resource Not Found (404)
 * =============================================
 *
 * @ResponseStatus(HttpStatus.NOT_FOUND) →
 *   When this exception is thrown, Spring automatically returns 404 status.
 *
 * Tanglish: Patient ID database-la illenna, indha exception throw pannum.
 *   Appo browser-la "404 Not Found" message varum.
 *
 * 💡 Interview Tip: Custom exceptions provide meaningful error messages
 *    instead of generic 500 Internal Server Error.
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
