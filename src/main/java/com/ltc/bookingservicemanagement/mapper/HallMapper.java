package com.ltc.bookingservicemanagement.mapper;

import com.ltc.bookingservicemanagement.dto.hall.HallRequestDto;
import com.ltc.bookingservicemanagement.dto.hall.HallResponseDto;
import com.ltc.bookingservicemanagement.model.Hall;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HallMapper {

    Hall toEntity (HallRequestDto hallRequestDto);

    HallResponseDto toDto (Hall hall);


}
