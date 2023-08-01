package com.example.testmapperyszlify.mapper;

import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import org.springframework.stereotype.Component;

@Component
public class VenueMapper {

    public static VenueDto toDto(Venue venue){

        return VenueDto.builder()
                .id(venue.getId())
                .name(venue.getName())
                .code(venue.getCode())
                .availableSeats(venue.getAvailableSeats())
                .build();
    }
    public static Venue fromDto(CreateVenueCommand command) {

        return Venue.builder()
                .name(command.getName())
                .code(command.getCode())
                .availableSeats(command.getAvailableSeats())
                .build();
    }
}
