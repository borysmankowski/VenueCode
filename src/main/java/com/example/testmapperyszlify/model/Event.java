package com.example.testmapperyszlify.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Event {

    @Id
    private int id;
    private String name;
    private int price;
    private int size;
    private LocalDate date;

    @ManyToOne
    private Venue venue;

}
