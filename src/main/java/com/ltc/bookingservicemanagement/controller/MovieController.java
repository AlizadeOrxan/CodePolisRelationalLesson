package com.ltc.bookingservicemanagement.controller;

import com.ltc.bookingservicemanagement.dto.movie.MovieRequestDto;
import com.ltc.bookingservicemanagement.dto.movie.MovieResponseDto;
import com.ltc.bookingservicemanagement.exception.ApiResponse;
import com.ltc.bookingservicemanagement.service.MovieService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }


    @PostMapping("/create")
    public ResponseEntity<ApiResponse<MovieResponseDto>> createMovie(@Valid @RequestBody MovieRequestDto movieRequestDto){

        MovieResponseDto movies =  movieService.createMovie(movieRequestDto);

        ApiResponse<MovieResponseDto> response = new ApiResponse<>("Muveffeqiyyetle yaradildi ",movies);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/getAll")
    public ResponseEntity<Page<MovieResponseDto>> getAll(@ParameterObject @PageableDefault(
            size = 10,
            page = 0,
            sort = "id",direction = Sort.Direction.ASC
    ) Pageable pageable){

        Page<MovieResponseDto> getAlls = movieService.getAllMovies(pageable);

        return ResponseEntity.status(HttpStatus.OK).body(getAlls);

    }


    @GetMapping("/movieById")
    public ResponseEntity<List<MovieResponseDto>> getmovie(@RequestParam Long id){
        List<MovieResponseDto> dtos = movieService.getMovieById(id);

        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }


    @GetMapping("/price")
    public ResponseEntity<List<MovieResponseDto>> getPrice(@RequestParam Double min, @RequestParam Double max){
        List<MovieResponseDto> dtos = movieService.getPriceRange(min,max);

        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    @GetMapping("/searchGenre")
    public ResponseEntity<List<MovieResponseDto>> getGenre(@RequestParam String genre){
        List<MovieResponseDto> dtos = movieService.searchByGenre(genre);
    return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

}
