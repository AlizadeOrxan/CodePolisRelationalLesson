package com.ltc.bookingservicemanagement.repository;

import com.ltc.bookingservicemanagement.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {


    boolean existsByHallsIdAndShowTimeAndSeatNumber(
            Long hallId , LocalDateTime showTime , String seatNumber
    );


}
