package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.EventDto;
import com.example.testmapperyszlify.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/event")
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<Page<EventDto>> getAllEvents (Pageable pageable){
        Page<EventDto> eventDtoPage = eventService.getAllEvents(pageable);
        return ResponseEntity.ok(eventDtoPage);
    }

    @PostMapping("/{venueCode}/events")
    public ResponseEntity<EventDto> createEvent (@PathVariable int venueCode, @RequestBody @Valid CreateEventCommand command) {
        EventDto createdEvent = eventService.saveEvent(venueCode,command);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEvent);
    }
}
