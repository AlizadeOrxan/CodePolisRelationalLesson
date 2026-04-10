package com.ltc.bookingservicemanagement.service;

import com.ltc.bookingservicemanagement.dto.booking.BookingRequestDto;
import com.ltc.bookingservicemanagement.dto.booking.BookingResponseDto;
import com.ltc.bookingservicemanagement.dto.booking.UpdateStatusDto;
import com.ltc.bookingservicemanagement.exception.BookingNotFoundExceptin;
import com.ltc.bookingservicemanagement.exception.HallNotFoundException;
import com.ltc.bookingservicemanagement.exception.MovieNotFoundException;
import com.ltc.bookingservicemanagement.mapper.BookingMapper;
import com.ltc.bookingservicemanagement.model.Booking;
import com.ltc.bookingservicemanagement.model.Hall;
import com.ltc.bookingservicemanagement.model.Movie;
import com.ltc.bookingservicemanagement.model.enumerated.Status;
import com.ltc.bookingservicemanagement.repository.BookingRepository;
import com.ltc.bookingservicemanagement.repository.HallRepository;
import com.ltc.bookingservicemanagement.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final MovieRepository movieRepository;
    private final HallRepository hallRepository;
    private final BookingMapper bookingMapper;

    public BookingService(BookingRepository bookingRepository,
                          MovieRepository movieRepository,
                          HallRepository hallRepository,
                          BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.movieRepository = movieRepository;
        this.hallRepository = hallRepository;
        this.bookingMapper = bookingMapper;
    }


    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto) {
        Movie movie = movieRepository.findById
                (bookingRequestDto.getMovieId()).
                orElseThrow(() -> new MovieNotFoundException("Movie Not Found"));

        Hall hall = hallRepository.findById(
                bookingRequestDto.getHallId())
                .orElseThrow(()-> new HallNotFoundException("Hall Not Found"));


        boolean exists = bookingRepository.existsByHallsIdAndShowTimeAndSeatNumber(
                bookingRequestDto.getHallId(),bookingRequestDto.getShowTime(),bookingRequestDto.getSeatNumber()
        );

        if (exists) {
            throw new BookingNotFoundExceptin("Bu yer hal hazirda reserve olunub");
        }

        Booking booking = Booking.builder()
                .movie(movie)
                .halls(hall)
                .note(bookingRequestDto.getNote())
                .showTime(bookingRequestDto.getShowTime())
                .seatNumber(bookingRequestDto.getSeatNumber())
                .status(Status.RESERVED)
                .build();

//        Booking bookingSaved = bookingRepository.save(booking);

        try {
           return bookingMapper.toDto(bookingRepository.save(booking));
        }catch (BookingNotFoundExceptin ex ){
            throw new BookingNotFoundExceptin("Booking Not Found");
        }

    }


    public BookingResponseDto cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
        .orElseThrow(() -> new BookingNotFoundExceptin("Booking Not Found"));

        if (booking.getStatus() != Status.RESERVED) {
            throw new BookingNotFoundExceptin("Yalniz Reserved olunmush datalar Cancel ola biler");
        }

        booking.setStatus(Status.CANCELLED);

        Booking saved = bookingRepository.save(booking);

        return bookingMapper.toDto(saved);

    }


    public BookingResponseDto completeBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundExceptin("Booking Not Found"));

        if (booking.getStatus() != Status.RESERVED) {
            throw new BookingNotFoundExceptin("Yalniz Reserved olunmush datalar Cancel ola biler");
        }

        booking.setStatus(Status.WATCHED);

        Booking saved = bookingRepository.save(booking);

        return bookingMapper.toDto(saved);

    }

    public Page<BookingResponseDto> getAllBookings(Pageable pageable) {
        return bookingRepository.findAll(pageable)
                .map(bookingMapper::toDto);
    }

    void deleteById(Long id) {
        bookingRepository.deleteById(id);
    }


    public BookingResponseDto updateBooking(Long id , BookingRequestDto bookingRequestDto) {
        Booking booking = bookingRepository.findById(id).orElseThrow(()-> new BookingNotFoundExceptin("Booking Not Found"));


        if (booking.getStatus() != Status.RESERVED) {
            throw new BookingNotFoundExceptin("Yalniz Reserved olunmush datalar Update ola biler");
        }


        Movie movie = movieRepository.findById(bookingRequestDto.getMovieId()).orElseThrow(()-> new MovieNotFoundException("Movie Not Found"));
        Hall hall = hallRepository.findById(bookingRequestDto.getHallId()).orElseThrow(()-> new HallNotFoundException("Hall Not Found"));

        bookingMapper.updateBookingFromDto(bookingRequestDto, booking);

        booking.setMovie(movie);
        booking.setHalls(hall);

        Booking saved = bookingRepository.save(booking);

        return bookingMapper.toDto(saved);

    }


    public BookingResponseDto updateStatus(Long id , UpdateStatusDto updateStatusDto) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()-> new BookingNotFoundExceptin("Booking Not Found"));

        if (booking.getStatus() != Status.RESERVED) {
            throw new BookingNotFoundExceptin("Yalniz Reserved olunmush datalar Update ola biler");
        }

//        Status newStatus = Status.valueOf(updateStatusDto.getStatus());

        booking.setStatus(Status.valueOf(updateStatusDto.getStatus().toUpperCase()));
        Booking saved = bookingRepository.save(booking);

        return bookingMapper.toDto(saved);



    }










}
