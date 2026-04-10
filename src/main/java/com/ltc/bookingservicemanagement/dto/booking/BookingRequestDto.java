package com.ltc.bookingservicemanagement.dto.booking;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BookingRequestDto {

    private Long movieId ;

    private Long hallId ;

    private LocalDateTime showTime;

    private String seatNumber ;

    private String note ;
}
