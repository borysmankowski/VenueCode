package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.exception.ExceedingResourceException;
import com.example.testmapperyszlify.exception.ResourceNotFoundException;
import com.example.testmapperyszlify.mapper.EventMapper;
import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.EventDto;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.repository.EventRepository;
import com.example.testmapperyszlify.repository.VenueRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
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


    @Transactional
    public EventDto saveEvent(int venueCode, CreateEventCommand command) {

        Venue venue = venueRepository.findVenueByCodeForLock(venueCode)
                .orElseThrow(() -> new ResourceNotFoundException("resource","field", venueCode));

        if (command.getSize() > venue.getAvailableSeats()) {
            throw new ExceedingResourceException("Event size cannot exceed available seats in the venue.");
        }

        if(eventRepository.existsByVenueCodeAndDate(venueCode,command.getDate())){
            throw new ExceedingResourceException("Event is already happening at this venue on that day!");
        }

        Event toSave = EventMapper.fromDto(command,venueCode);
        toSave.setVenue(venue);

        Event saved = eventRepository.save(toSave);

        return EventMapper.toDto(saved);
    }

    public Page<EventDto> getAllEvents(Pageable pageable) {
        Page<Event> eventPage = eventRepository.findAllBy(pageable);
        return eventPage.map(EventMapper::toDto);
    }
}
