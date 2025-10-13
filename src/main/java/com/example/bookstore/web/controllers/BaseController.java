package com.example.bookstore.web.controllers;

import com.example.bookstore.web.dtos.JsonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public abstract class BaseController {

    protected ResponseEntity<JsonResponse> error(String message, HttpStatus status) {
        return ResponseEntity.status(status).body(new JsonResponse(message));
    }

    //2xx
    protected <T> ResponseEntity<T> ok(T body) {
        return ResponseEntity.ok(body);
    }

    protected <T> ResponseEntity<T> created(T body) {
        return ResponseEntity.status(201).body(body);
    }

    protected <T> ResponseEntity<T> noContent() {
        return ResponseEntity.status(204).build();
    }

    //4xx
    protected ResponseEntity<JsonResponse> badRequest(String message) {
        return error(message, HttpStatus.BAD_REQUEST);
    }

    protected ResponseEntity<JsonResponse> notFound(String message) {
        return error(message, HttpStatus.NOT_FOUND);
    }

    protected ResponseEntity<JsonResponse> unauthorized(String message) {
        return error(message, HttpStatus.UNAUTHORIZED);
    }

    protected ResponseEntity<JsonResponse> forbidden(String message) {
        return error(message, HttpStatus.FORBIDDEN);
    }

    protected ResponseEntity<JsonResponse> conflict(String message) {
        return error(message, HttpStatus.CONFLICT);
    }

    //5xx
    protected ResponseEntity<JsonResponse> serverError(String message) {
        return error(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
