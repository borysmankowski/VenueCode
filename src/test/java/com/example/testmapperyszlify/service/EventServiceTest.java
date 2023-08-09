package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.model.*;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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
        venue.setAvailableSeats(10);
        venue.setCode(10);
        int venueCode = 1;
        event.setVenue(venue);

        CreateEventCommand command = CreateEventCommand.builder()
                .name("example")
                .size(1)
                .price(10)
                .venueCode(venue.getCode())
                .date(LocalDate.now().plusDays(10))
                .build();

        when(venueRepository.findVenueByCodeForLock(1)).thenReturn(Optional.of(venue));
        when(eventRepository.save(any(Event.class))).thenReturn(event);

        EventDto result = eventService.saveEvent(venueCode,command);

        assertNotNull(result);
        verify(venueRepository,times(1)).findVenueByCodeForLock(venueCode);
        verify(eventRepository,times(1)).save(eventArgumentCaptor.capture());
        Event saved = eventArgumentCaptor.getValue();

        assertEquals(command.getName(),saved.getName());
        assertEquals(command.getSize(),saved.getSize());
        assertEquals(command.getPrice(),saved.getPrice());
        assertEquals(command.getDate(),saved.getDate());
        assertEquals(venue,saved.getVenue());
    }

    @Test
    void testFindAll() {

        Pageable pageable = PageRequest.of(0, 20);
        Venue venue = new Venue();
        venue.setCode(10);

        Event event = new Event();
        event.setId(1);
        event.setName("Example");
        event.setPrice(1);
        event.setSize(100);
        event.setVenue(venue);

        EventDto eventDto = new EventDto();
        eventDto.setId(1);
        eventDto.setName("Example");
        eventDto.setSize(100);
        eventDto.setPrice(1);
        eventDto.setVenueCode(1);

        List<Event> events = Arrays.asList(event);

        Page<Event> eventPage = new PageImpl(events, pageable, events.size());

        when(eventRepository.findAll(pageable)).thenReturn(eventPage);

        Page<EventDto> result = eventService.getAllEvents(pageable);

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);

        verify(eventRepository).findAll(captor.capture());

        Pageable captured = captor.getValue();

        assertEquals(1, result.getContent().size());
        assertEquals(eventDto.getId(),result.getContent().get(0).getId());
        assertEquals(eventDto.getName(),result.getContent().get(0).getName());
        assertEquals(eventDto.getSize(),result.getContent().get(0).getSize());
        assertEquals(eventDto.getPrice(),result.getContent().get(0).getPrice());
        assertEquals(0, captured.getPageNumber());
        assertEquals(20, captured.getPageSize());
    }
}