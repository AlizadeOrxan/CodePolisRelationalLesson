package com.ltc.bookingservicemanagement.dto.booking;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BookingResponseDto {

    private Long id ;

    private String movieTitle ;

    private String hallName ;

    private LocalDateTime showTime ;

    private String seatNumber ;

    private String note ;

    private String status ;

    private Double price ;

}
