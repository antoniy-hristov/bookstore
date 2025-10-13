package com.example.bookstore.exceptions;

import com.example.bookstore.web.controllers.BaseController;
import com.example.bookstore.web.dtos.JsonResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DataRetrievalFailureException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.AuthenticationException;

@RestControllerAdvice
public class GlobalExceptionHandler extends BaseController {
    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<JsonResponse> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        logger.error("Data integrity violation exception - {}: {}", ex.getMessage(), ex.getStackTrace());

        return badRequest(ex.getMessage());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<JsonResponse> handleAuthenticationException(AuthenticationException ex) {
        logger.error("Authentication exception - {}: {}", ex.getMessage(), ex.getStackTrace());

        return unauthorized("You are not authorized to perform this request.");
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<JsonResponse> handleBadCredentialsException(BadCredentialsException ex) {
        logger.error("Bad Credentials Exception - {}: {}", ex.getMessage(), ex.getStackTrace());

        return unauthorized(ex.getMessage());
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<JsonResponse> handleAccessDeniedException(AuthorizationDeniedException ex) {
        logger.error("Access denied exception - {}: {}", ex.getMessage(), ex.getStackTrace());

        return forbidden("You don't have permission to access this resource.");
    }

    @ExceptionHandler(DataRetrievalFailureException.class)
    public ResponseEntity<JsonResponse> handleDataRetrievalFailureException(DataRetrievalFailureException ex) {
        logger.error("Data retrieval failure exception - {}: {}", ex.getMessage(), ex.getStackTrace());

        return notFound(ex.getMessage());
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<JsonResponse> handleDuplicateKeyException(DuplicateKeyException ex) {
        logger.error("Duplicate key exception - {}: {}", ex.getMessage(), ex.getStackTrace());

        return conflict(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<JsonResponse> handleGeneric(Exception ex) {
        logger.error("Unexpected error occurred - {}: {}", ex.getMessage(), ex.getStackTrace());

        return serverError("An unexpected error occurred.");
    }
}
