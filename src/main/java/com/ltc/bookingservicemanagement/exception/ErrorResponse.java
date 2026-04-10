package com.ltc.bookingservicemanagement.exception;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class ErrorResponse {

    String message;
    int statusCode;
    LocalDateTime timestamp;

}

