package com.ltc.bookingservicemanagement.mapper;

import com.ltc.bookingservicemanagement.dto.movie.MovieRequestDto;
import com.ltc.bookingservicemanagement.dto.movie.MovieResponseDto;
import com.ltc.bookingservicemanagement.model.Movie;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    Movie toEntity (MovieRequestDto movieRequestDto);

    MovieResponseDto toDto(Movie movie);
}
