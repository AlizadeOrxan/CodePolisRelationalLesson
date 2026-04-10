package com.ltc.bookingservicemanagement.controller;

import com.ltc.bookingservicemanagement.dto.hall.HallRequestDto;
import com.ltc.bookingservicemanagement.dto.hall.HallResponseDto;
import com.ltc.bookingservicemanagement.dto.movie.MovieRequestDto;
import com.ltc.bookingservicemanagement.dto.movie.MovieResponseDto;
import com.ltc.bookingservicemanagement.exception.ApiResponse;
import com.ltc.bookingservicemanagement.service.HallService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/halls")
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }


    @PostMapping("/create")
    public ResponseEntity<ApiResponse<HallResponseDto>> createMovie(@Valid @RequestBody HallRequestDto hallRequestDto){

        HallResponseDto movies =  hallService.createMovie(hallRequestDto);

        ApiResponse<HallResponseDto> response = new ApiResponse<>("Muveffeqiyyetle yaradildi ",movies);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/getAll")
    public ResponseEntity<Page<HallResponseDto>> getAll(@ParameterObject @PageableDefault(
            size = 10,
            page = 0,
            sort = "id",direction = Sort.Direction.ASC
    ) Pageable pageable){

        Page<HallResponseDto> getAlls = hallService.getAllMovies(pageable);

        return ResponseEntity.status(HttpStatus.OK).body(getAlls);

    }
}
