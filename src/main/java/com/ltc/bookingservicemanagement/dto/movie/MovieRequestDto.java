package com.ltc.bookingservicemanagement.dto.movie;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieRequestDto {

    private String title;

   private String genre;

  private   Double price;
}
