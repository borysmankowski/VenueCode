package com.example.testmapperyszlify.model;

import jakarta.persistence.Id;
import lombok.*;

@Setter
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Builder
public class VenueDto {

    private int id;
    private String name;
    private int code;
    private int availableSeats;
    private int numberOfEvents;
}
