package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.repository.EventRepository;
import com.example.testmapperyszlify.repository.VenueRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;


import java.time.LocalDate;
import java.util.Optional;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private VenueRepository venueRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Venue venue;
    private Event event;

    @BeforeEach
    void init(){
        Venue venueToSave = Venue.builder()
                .id(1)
                .name("Example")
                .code(1)
                .availableSeats(100)
                .build();
        venue = venueToSave;
        venueRepository.saveAndFlush(venueToSave);

        Event eventToSave = Event.builder()
                .id(1)
                .name("event")
                .size(1)
                .price(1)
                .date(LocalDate.now().plusDays(45))
                .venue(venue)
                .build();
        event = eventToSave;
        eventRepository.save(eventToSave);
    }

    @Test
    public void shouldCreateEvent() throws Exception {

        CreateEventCommand createEventCommand = new CreateEventCommand();
        createEventCommand.setSize(1);
        createEventCommand.setName("Tadziu");
        createEventCommand.setPrice(1);
        createEventCommand.setDate(LocalDate.now().plusDays(30));

        mockMvc.perform(post("/api/event/{venueCode}/events",venue.getCode())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createEventCommand)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(createEventCommand.getName()))
                .andExpect(jsonPath("$.size").value(createEventCommand.getSize()))
                .andExpect(jsonPath("$.price").value(createEventCommand.getPrice()))
                .andExpect(jsonPath("$.date").value(createEventCommand.getDate().toString()));

        Optional<Venue> savedVenue = venueRepository.findVenueByCodeForLock(venue.getCode());
        assertTrue(savedVenue.isPresent());

    }

    @Test
    public void shouldGetAllEvents() throws Exception {
        mockMvc.perform(get("/api/event")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()", is(1)))
                .andExpect(jsonPath("$.content[0].name", is(event.getName())))
                .andExpect(jsonPath("$.content[0].size", is(event.getSize())))
                .andExpect(jsonPath("$.content[0].date", is(event.getDate().toString())));
    }
}
