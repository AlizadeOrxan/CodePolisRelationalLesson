package com.ltc.bookingservicemanagement.dto.movie;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieResponseDto {

    private Long id;

    private String title;

    private String genre ;

    private Double price;
}
