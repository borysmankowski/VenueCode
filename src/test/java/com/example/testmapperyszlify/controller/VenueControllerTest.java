package com.example.testmapperyszlify.controller;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.repository.EventRepository;
import com.example.testmapperyszlify.repository.VenueRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
class VenueControllerTest {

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
    void shouldCreateVenueTest() throws Exception {

        CreateVenueCommand createVenueCommand = new CreateVenueCommand();
        createVenueCommand.setName("Example");
        createVenueCommand.setCode(3456);
        createVenueCommand.setAvailableSeats(100);



        MvcResult result = mockMvc.perform(post("/api/venue")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createVenueCommand)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(createVenueCommand.getName()))
                .andExpect(jsonPath("$.code").value(createVenueCommand.getCode()))
                .andExpect(jsonPath("$.availableSeats").value(createVenueCommand.getAvailableSeats()))
                        .andReturn();

        String responseContent = result.getResponse().getContentAsString();
        int createdVenueCode = objectMapper.readValue(responseContent,Venue.class).getCode();

        Optional<Venue> createdVenueOptional = venueRepository.findVenueByCodeForLock(createdVenueCode);
        assertTrue(createdVenueOptional.isPresent());

        Venue createdVenue = createdVenueOptional.get();
        assertEquals(createVenueCommand.getName(),createdVenue.getName());
        assertEquals(createVenueCommand.getCode(),createdVenue.getCode());
        assertEquals(createVenueCommand.getAvailableSeats(),createdVenue.getAvailableSeats());
    }

    @Test
    public void shouldGetAllVenues() throws Exception {
        venue.setListOfEvents(Set.of(event));

        mockMvc.perform(get("/api/venue")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()", is(1)))
                .andExpect(jsonPath("$.content[0].name", is(venue.getName())))
                .andExpect(jsonPath("$.content[0].code", is(venue.getCode())))
                .andExpect(jsonPath("$.content[0].availableSeats", is(venue.getAvailableSeats())));
    }

    @Test
    public void shouldCreateEvent() throws Exception {

        CreateEventCommand createEventCommand = new CreateEventCommand();
        createEventCommand.setSize(1);
        createEventCommand.setName("Tadziu");
        createEventCommand.setPrice(1);
        createEventCommand.setDate(LocalDate.now().plusDays(30));

        mockMvc.perform(post("/api/venue/{venueCode}/events",venue.getCode())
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
        mockMvc.perform(get("/api/venue/events")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()", is(1)))
                .andExpect(jsonPath("$.content[0].name", is(event.getName())))
                .andExpect(jsonPath("$.content[0].size", is(event.getSize())))
                .andExpect(jsonPath("$.content[0].date", is(event.getDate().toString())));
    }


    @AfterEach
    void teardown() {
        venueRepository.deleteAll();
    }
}