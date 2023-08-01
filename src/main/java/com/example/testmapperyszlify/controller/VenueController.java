package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.EventDto;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.service.EventService;
import com.example.testmapperyszlify.service.VenueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping
    public ResponseEntity<Page<VenueDto>> getAllVenues(Pageable pageable){
        Page<VenueDto> venueDtoPage = venueService.getAllVenues(pageable);
        return ResponseEntity.ok(venueDtoPage);
    }

    @PostMapping("/{id}/events")
    public EventDto createEvent (@PathVariable int venueId, @RequestBody CreateEventCommand command) {
        return eventService.saveEvent(venueId,command);
    }

}
