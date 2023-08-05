package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.model.*;
import com.example.testmapperyszlify.service.EventService;
import com.example.testmapperyszlify.service.VenueService;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/venue")
public class VenueController {

    private final EventService eventService;
    private final VenueService venueService;

    @PostMapping
    public ResponseEntity<VenueDto> createVenue(@RequestBody @Valid CreateVenueCommand command){
        VenueDto createdVenue = venueService.save(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVenue);
    }

    @GetMapping
    public ResponseEntity<Page<VenueDto>> getAllVenues(Pageable pageable){
        Page<VenueDto> venueDtoPage = venueService.getAllVenues(pageable);
        return ResponseEntity.ok(venueDtoPage);
    }

    @PostMapping("/{venueCode}/events")
    public ResponseEntity<EventDto> createEvent (@PathVariable int venueCode, @RequestBody @Valid CreateEventCommand command) {
        EventDto createdEvent = eventService.saveEvent(venueCode,command);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEvent);
    }

    @GetMapping("/events")
    public ResponseEntity<Page<EventDto>> getAllEvents (Pageable pageable){
        Page<EventDto> eventDtoPage = eventService.getAllEvents(pageable);
        return ResponseEntity.ok(eventDtoPage);
    }

}
