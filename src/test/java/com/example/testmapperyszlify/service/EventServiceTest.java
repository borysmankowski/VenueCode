package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.repository.EventRepository;
import com.example.testmapperyszlify.repository.VenueRepository;
import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @InjectMocks
    private EventService eventService;

    @Mock
    private EventRepository eventRepository;

    @Mock
    private VenueRepository venueRepository;

    @Captor
    private ArgumentCaptor<Event> eventArgumentCaptor;

    @Test
    void testSaveEvent(){

        Event event = new Event();
        Venue venue = new Venue();
        int venueCode = 1;

        CreateEventCommand command = CreateEventCommand.builder()
                .name("example")
                .size(100)
                .price(10)
                .date(LocalDate.now().plusDays(10))
                .build();

        when(venueRepository.findVenueByCodeForLock(1)).thenReturn(Optional.of(venue));
        when(eventRepository.save(any()))

    }


}