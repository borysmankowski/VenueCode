package com.example.testmapperyszlify.model;

import lombok.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

@Setter
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Builder
public class EventDto {

    private int id;
    private String name;
    private int price;
    private int size;
    private LocalDate date;
    private int venueCode;

}
