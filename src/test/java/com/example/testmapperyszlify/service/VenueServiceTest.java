package com.example.testmapperyszlify.service;

import ch.qos.logback.core.net.server.Client;
import com.example.testmapperyszlify.mapper.VenueMapper;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.repository.VenueRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class VenueServiceTest {

    @InjectMocks
    private VenueService venueService;

    @Mock
    private VenueRepository venueRepository;

    private VenueMapper venueMapper;

    @Captor
    private ArgumentCaptor<Venue> venueArgumentCaptor;


    @Test
    void testCreateVenue() {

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

        verify(venueRepository.save(venueArgumentCaptor.capture()));

        Venue capturedVenue = venueArgumentCaptor.getValue();

        assertEquals(venueDto, result);
        assertEquals(1, capturedVenue.getId());
        assertEquals("Example", capturedVenue.getName());
        assertEquals(123, capturedVenue.getCode());
        assertEquals(1000, capturedVenue.getAvailableSeats());

    }

    @Test
    void getAllVenueTest() {
        Pageable pageable = PageRequest.of(0, 20);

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

        List<Venue> venues = Arrays.asList(venue);

        Page<Venue> venuePage = new PageImpl(venues, pageable, venues.size());

        when(venueRepository.findAll(pageable)).thenReturn(venuePage);
        when(venueMapper.toDto(venue)).thenReturn(venueDto);

        Page<VenueDto> result = venueService.getAllVenues(pageable);

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);

        verify(venueRepository).findAll(captor.capture());

        Pageable captured = captor.getValue();

        assertEquals(1, result.getContent().size());
        assertEquals(venueDto, result.getContent().get(0));
        assertEquals(0, captured.getPageNumber());
        assertEquals(20, captured.getPageSize());

    }


}