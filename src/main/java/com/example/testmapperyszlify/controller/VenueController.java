package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.service.EventService;
import com.example.testmapperyszlify.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/venue")
public class VenueController {

    private final EventService eventService;
    private final VenueService venueService;
}
