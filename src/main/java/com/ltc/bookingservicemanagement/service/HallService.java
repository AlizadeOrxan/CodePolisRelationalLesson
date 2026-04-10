package com.ltc.bookingservicemanagement.service;

import com.ltc.bookingservicemanagement.dto.hall.HallRequestDto;
import com.ltc.bookingservicemanagement.dto.hall.HallResponseDto;
import com.ltc.bookingservicemanagement.mapper.HallMapper;
import com.ltc.bookingservicemanagement.model.Hall;
import com.ltc.bookingservicemanagement.repository.HallRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class HallService {

    private final HallRepository hallRepository;
    private final HallMapper hallMapper;

    public HallService(HallRepository hallRepository, HallMapper hallMapper) {
        this.hallRepository = hallRepository;
        this.hallMapper = hallMapper;
    }

    public HallResponseDto createMovie(HallRequestDto hallRequestDto) {

        Hall hall = hallMapper.toEntity(hallRequestDto);

        Hall save = hallRepository.save(hall);

        return hallMapper.toDto(save);
    }


    public Page<HallResponseDto> getAllMovies(Pageable pageable) {
        return hallRepository.findAll(pageable).map(hallMapper::toDto);
    }

    public void deleteMovie(Long hallId) {
        hallRepository.deleteById(hallId);
    }
}
