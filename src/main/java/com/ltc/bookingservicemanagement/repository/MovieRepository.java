package com.ltc.bookingservicemanagement.repository;

import com.ltc.bookingservicemanagement.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {

    @Query("SELECT m FROM Movie m WHERE m.id = :movieId")
    List<Movie> getMovieById(@Param("movieId") Long movieId);


    @Query("SELECT m FROM Movie m WHERE m.price BETWEEN :min AND :max")
    List<Movie> getPriceRange(@Param("min") Double min ,  @Param("max") Double max);


    @Query(value = "SELECT * FROM movies m  WHERE m.genre LIKE %:genre%", nativeQuery = true)
    List<Movie> searchByGenre(@Param("genre") String genre);
}
