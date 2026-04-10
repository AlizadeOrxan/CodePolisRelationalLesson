package com.ltc.bookingservicemanagement.mapper;

import com.ltc.bookingservicemanagement.dto.booking.BookingRequestDto;
import com.ltc.bookingservicemanagement.dto.booking.BookingResponseDto;
import com.ltc.bookingservicemanagement.model.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(source = "movie.title" , target = "movieTitle")
    @Mapping(source = "halls.name" , target = "hallName")
    @Mapping(source = "movie.price",target = "price" )
    BookingResponseDto toDto(Booking booking);


    @Mapping(target = "id",ignore = true)
    @Mapping(target = "movie",ignore = true)
    @Mapping(target = "halls",ignore = true)
    @Mapping(target = "status",ignore = true)
    void updateBookingFromDto(BookingRequestDto bookingRequestDto, @MappingTarget Booking booking);


//    List<BookingResponseDto> toDto(List<Booking> bookings);

}
