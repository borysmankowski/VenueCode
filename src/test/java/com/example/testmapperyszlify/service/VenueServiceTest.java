package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.exception.ExceedingResourceException;
import com.example.testmapperyszlify.exception.UniqueConstraintViolationException;
import com.example.testmapperyszlify.mapper.VenueMapper;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.repository.VenueRepository;
import jakarta.persistence.OptimisticLockException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VenueServiceTest {

    @InjectMocks
    private VenueService venueService;

    @Mock
    private VenueRepository venueRepository;

    @Mock
    private VenueMapper venueMapper;

    @Captor
    private ArgumentCaptor<Venue> venueArgumentCaptor;


    @Test
    public void testCreateVenue() {

        CreateVenueCommand createVenueCommand = new CreateVenueCommand("Examplecomm", 10, 1234);


        Venue venue = new Venue();
        venue.setId(1);
        venue.setName("Example");
        venue.setCode(123);
        venue.setAvailableSeats(1000);

        VenueDto venueDto = new VenueDto();
        venueDto.setId(1);
        venueDto.setName("Example");
        venueDto.setCode(123);
        venueDto.setAvailableSeats(1000);

        when(venueMapper.fromDto(createVenueCommand)).thenReturn(venue);
        when(venueRepository.save(venue)).thenReturn(venue);
        when(venueMapper.toDto(venue)).thenReturn(venueDto);

        VenueDto result = venueService.save(createVenueCommand);

        verify(venueRepository).save(venueArgumentCaptor.capture());

        Venue capturedVenue = venueArgumentCaptor.getValue();

        assertEquals(venueDto, result);
        assertEquals(1, capturedVenue.getId());
        assertEquals("Example", capturedVenue.getName());
        assertEquals(123, capturedVenue.getCode());
        assertEquals(1000, capturedVenue.getAvailableSeats());

    }

    @Test
    void testSave_UniqueConstraintViolation() {
        CreateVenueCommand command = new CreateVenueCommand();
        command.setName("Venue 1");
        command.setCode(1);
        command.setAvailableSeats(100);

        when(venueRepository.save(any(Venue.class))).thenThrow(DataIntegrityViolationException.class);

        assertThrows(UniqueConstraintViolationException.class, () -> venueService.save(command));

        verify(venueRepository).save(any(Venue.class));
    }

    @Test
    void testSave_OptimisticLockException() {
        CreateVenueCommand command = new CreateVenueCommand();
        command.setName("Venue 1");
        command.setCode(1);
        command.setAvailableSeats(100);

        when(venueRepository.save(any(Venue.class))).thenThrow(OptimisticLockException.class);

        assertThrows(ConcurrentModificationException.class, () -> venueService.save(command));

        verify(venueRepository).save(any(Venue.class));
    }

    @Test
    public void getAllVenueTest() {
        Pageable pageable = PageRequest.of(0, 20);

        Event event = new Event();
        event.setId(1);

        Venue venue = new Venue();
        venue.setId(1);
        venue.setName("Example");
        venue.setCode(123);
        venue.setAvailableSeats(1000);
        venue.setListOfEvents(Set.of(event));

        VenueDto venueDto = new VenueDto();
        venueDto.setId(1);
        venueDto.setName("Example");
        venueDto.setCode(123);
        venueDto.setAvailableSeats(1000);

        List<Venue> venues = Arrays.asList(venue);

        Page<Venue> venuePage = new PageImpl(venues, pageable, venues.size());

        when(venueRepository.findAllBy(pageable)).thenReturn(venuePage);

        Page<VenueDto> result = venueService.getAllVenues(pageable);

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);

        verify(venueRepository).findAllBy(captor.capture());

        Pageable captured = captor.getValue();

        assertEquals(1, result.getContent().size());
        assertEquals(venueDto.getId(), result.getContent().get(0).getId());
        assertEquals(venueDto.getName(), result.getContent().get(0).getName());
        assertEquals(venueDto.getAvailableSeats(), result.getContent().get(0).getAvailableSeats());
        assertEquals(venueDto.getCode(), result.getContent().get(0).getCode());
        assertEquals(0, captured.getPageNumber());
        assertEquals(20, captured.getPageSize());
    }

}