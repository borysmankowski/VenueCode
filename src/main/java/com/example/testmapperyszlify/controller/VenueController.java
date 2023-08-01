package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.service.EventService;
import com.example.testmapperyszlify.service.VenueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/venue")
public class VenueController {

    private final EventService eventService;
    private final VenueService venueService;

    @PostMapping
    public VenueDto createVenue(@RequestBody @Valid CreateVenueCommand command){
        return venueService.save(command);
    }
}
