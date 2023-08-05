package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.exception.ResourceNotFoundException;
import com.example.testmapperyszlify.mapper.EventMapper;
import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.EventDto;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.repository.EventRepository;
import com.example.testmapperyszlify.repository.VenueRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    private final VenueRepository venueRepository;

    private final EventMapper eventMapper;



    public EventDto saveEvent(int venueCode, CreateEventCommand command) {

        Venue venue = venueRepository.findVenueByCode(venueCode)
                .orElseThrow(() -> new ResourceNotFoundException("Venue","id",venueCode));

        if (command.getSize() > venue.getAvailableSeats()) {
            throw new IllegalArgumentException("Event size cannot exceed available seats in the venue.");
        }

        if(eventRepository.existsByVenueCodeAndDate(venueCode,command.getDate())){
            throw new IllegalArgumentException("Event is already happening at this venue on that day!");
        }

        Event toSave = EventMapper.fromDto(command);
        toSave.setVenue(venue);

        Event saved = eventRepository.save(toSave);

        return EventMapper.toDto(saved);
    }

    public Page<EventDto> getAllEvents(Pageable pageable) {
        Page<Event> eventPage = eventRepository.findAll(pageable);
        return eventPage.map(EventMapper::toDto);
    }
}
