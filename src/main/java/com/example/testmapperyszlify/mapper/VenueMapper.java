package com.example.testmapperyszlify.mapper;

import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Component
public class VenueMapper {

    public VenueDto toDto(Venue venue){

        return VenueDto.builder()
                .id(venue.getId())
                .name(venue.getName())
                .code(venue.getCode())
                .availableSeats(venue.getAvailableSeats())
                .build();
    }
    public Venue fromDto(CreateVenueCommand command) {

        return Venue.builder()
                .name(command.getName())
                .code(command.getCode())
                .availableSeats(command.getAvailableSeats())
                .build();
    }

    public static VenueDto toDtoWithEventCount(Venue venue){

        return VenueDto.builder()
                .id(venue.getId())
                .name(venue.getName())
                .code(venue.getCode())
                .availableSeats(venue.getAvailableSeats())
                .numberOfEvents(Optional.ofNullable(venue.getListOfEvents()).map(Set::size).orElse(0))
                .build();

    }
}
