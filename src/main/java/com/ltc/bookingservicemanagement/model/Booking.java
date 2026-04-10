package com.ltc.bookingservicemanagement.model;

import com.ltc.bookingservicemanagement.model.enumerated.Status;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "bookings",uniqueConstraints = {
        @UniqueConstraint(columnNames = {"hall_id","showTime","seatNumber"})
})
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    LocalDateTime showTime;

    @Enumerated(EnumType.STRING)
    Status status;

    @Column(nullable = false,unique = true)
    String seatNumber;

    String note;

    @ManyToOne(fetch = FetchType.EAGER)
            @JoinColumn(name = "movie_id")
    Movie movie;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hall_id")
    Hall halls;


}
