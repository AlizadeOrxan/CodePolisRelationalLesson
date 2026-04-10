package com.ltc.bookingservicemanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(err ->
                errors.put(err.getField(), err.getDefaultMessage())
        );

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MovieNotFoundException.class)
    public ErrorResponse handleMovieNotFound(MovieNotFoundException ex) {

//        ErrorResponse error = ErrorResponse.builder()
//                .message(ex.getMessage())
//                .statusCode(HttpStatus.FORBIDDEN.value())
//                .timestamp(LocalDateTime.now())
//                .build();
//
//        return error;

        return new ErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN.value(), LocalDateTime.now());
    }

    @ExceptionHandler(BookingNotFoundExceptin.class)
    public ErrorResponse handleMovieNotFound(BookingNotFoundExceptin ex) {

//        ErrorResponse error = ErrorResponse.builder()
//                .message(ex.getMessage())
//                .statusCode(HttpStatus.FORBIDDEN.value())
//                .timestamp(LocalDateTime.now())
//                .build();
//
//        return error;

        return new ErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN.value(), LocalDateTime.now());

    }

    @ExceptionHandler(HallNotFoundException.class)
    public ErrorResponse handleMovieNotFound(HallNotFoundException ex) {

//        ErrorResponse error = ErrorResponse.builder()
//                .message(ex.getMessage())
//                .statusCode(HttpStatus.FORBIDDEN.value())
//                .timestamp(LocalDateTime.now())
//                .build();
//
//        return error;

        return new ErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN.value(), LocalDateTime.now());

    }







}
