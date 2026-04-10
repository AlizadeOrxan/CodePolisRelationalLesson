package com.ltc.bookingservicemanagement.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "halls")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Hall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, unique = true , length = 20)
    String name;

    @Column(nullable = false)
    Integer capacity;

    @OneToMany(mappedBy = "halls",cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,orphanRemoval = true)
    List<Booking> bookings;

}
