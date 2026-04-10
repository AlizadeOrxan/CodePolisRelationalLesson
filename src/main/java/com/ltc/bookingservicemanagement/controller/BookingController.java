package com.ltc.bookingservicemanagement.controller;

import com.ltc.bookingservicemanagement.dto.booking.BookingRequestDto;
import com.ltc.bookingservicemanagement.dto.booking.BookingResponseDto;
import com.ltc.bookingservicemanagement.dto.booking.UpdateStatusDto;
import com.ltc.bookingservicemanagement.exception.ApiResponse;
import com.ltc.bookingservicemanagement.service.BookingService;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@RequestMapping("/bookings")
@Tag(name = "Booking-e aid controller")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<BookingResponseDto>> createBooking(@Valid @RequestBody BookingRequestDto bookingRequestDto) {

        BookingResponseDto bookingResponseDto = bookingService.createBooking(bookingRequestDto);

        ApiResponse<BookingResponseDto> response = new ApiResponse<>("Muveffeqiyyetle yaradildi ",bookingResponseDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/getAll")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Page<BookingResponseDto>> getAllBookings(@ParameterObject @PageableDefault(
            size = 10,
            page = 0,
            sort = "id",direction = Sort.Direction.ASC
    ) Pageable pageable) {

        Page<BookingResponseDto> bookingResponseDtos = bookingService.getAllBookings(pageable);

        return ResponseEntity.status(HttpStatus.OK).body(bookingResponseDtos);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<BookingResponseDto> completeBooking(@PathVariable Long id) {

        BookingResponseDto bookingResponseDto = bookingService.completeBooking(id);

        return ResponseEntity.status(HttpStatus.OK).body(bookingResponseDto);
    }


    @PutMapping("/{id}/cancel")
    public ResponseEntity<BookingResponseDto> cancelBooking(@PathVariable Long id) {

        BookingResponseDto bookingResponseDto = bookingService.cancelBooking(id);

        return ResponseEntity.status(HttpStatus.OK).body(bookingResponseDto);
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<BookingResponseDto> updateBooking(@PathVariable Long id, @Valid @RequestBody BookingRequestDto bookingRequestDto) {
        BookingResponseDto bookingResponseDto = bookingService.updateBooking(id, bookingRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(bookingResponseDto);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BookingResponseDto> updateStatus(@PathVariable Long id , UpdateStatusDto updateStatusDto) {
        BookingResponseDto bookingResponseDto = bookingService.updateStatus(id, updateStatusDto);
        return ResponseEntity.status(HttpStatus.OK).body(bookingResponseDto);
    }





}
