package com.ltc.bookingservicemanagement.service;

import com.ltc.bookingservicemanagement.dto.movie.MovieRequestDto;
import com.ltc.bookingservicemanagement.dto.movie.MovieResponseDto;
import com.ltc.bookingservicemanagement.mapper.MovieMapper;
import com.ltc.bookingservicemanagement.model.Movie;
import com.ltc.bookingservicemanagement.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }


    public MovieResponseDto createMovie(MovieRequestDto movieRequestDto) {

        Movie movie = movieMapper.toEntity(movieRequestDto);

//        Movie save = movieRepository.save(movie);

        return movieMapper.toDto(movieRepository.save(movie));
    }


    public Page<MovieResponseDto> getAllMovies(Pageable pageable) {
        return movieRepository.findAll(pageable).map(movieMapper::toDto);
    }

    public void deleteMovie(Long movieId) {
        movieRepository.deleteById(movieId);
    }


    public List<MovieResponseDto> getMovieById(Long movieId) {
        return movieRepository.getMovieById(movieId).stream()
                .map(movieMapper::toDto)
                .toList();
    }

    public List<MovieResponseDto> getPriceRange(Double min, Double max) {
        return movieRepository.getPriceRange(min, max).stream()
                .map(movieMapper::toDto)
                .toList();
    }

    public List<MovieResponseDto> searchByGenre(String genre) {
        return movieRepository.searchByGenre(genre).stream()
                .map(movieMapper::toDto)
                .toList();
    }

}
