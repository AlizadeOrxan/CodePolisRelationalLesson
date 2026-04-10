package com.ltc.bookingservicemanagement.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "movies")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;


    @Column(nullable = false,length = 50)
    String title;

    @Column(nullable = false,length = 50)
    String genre;

    @Column(nullable = false)
    Double price ;



    @OneToMany(mappedBy = "movie",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
    List<Booking> bookings ;

}
