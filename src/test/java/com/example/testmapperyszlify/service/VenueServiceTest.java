package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.exception.ExceedingResourceException;
import com.example.testmapperyszlify.mapper.VenueMapper;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.repository.VenueRepository;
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

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;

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
    void testSaveEvent_findVenueForLock() {
        Venue venue = new Venue();
        venue.setId(1);
        venue.setName("John");
        venue.setCode(1);
        venue.setAvailableSeats(100);

        CreateVenueCommand createVenueCommand = new CreateVenueCommand();
        createVenueCommand.setCode(456); // Match with venue.getCode()

        Optional<VenueDto> result = venueRepository.findVenueByCodeForLock(venue.getCode())).thenReturn(Optional.of(venue));

        // Act
//        Optional<VenueDto> result = Optional.ofNullable(venueService.save(createVenueCommand));
//
//        // Assert
//        assertTrue(result.isPresent());
//        assertEquals(venue.getId(), result.get().getId());
//        assertEquals(venue.getName(), result.get().getName());
//        assertEquals(venue.getCode(), result.get().getCode());
//        assertEquals(venue.getAvailableSeats(), result.get().getAvailableSeats());
//
//        verify(venueRepository, times(1)).findVenueByCodeForLock(venue.getCode());

         Optional.ofNullable(venueService.save(createVenueCommand));

        assertTrue(result.isPresent());
        assertEquals(venue.getId(), result.get().getId());
        assertEquals(venue.getName(), result.get().getName());
        assertEquals(venue.getCode(), result.get().getCode());
        assertEquals(venue.getAvailableSeats(), result.get().getAvailableSeats());

        verify(venueRepository, times(1)).findVenueByCodeForLock(venue.getCode());
    }


    @Test
    void testSaveEvent_findVenueForLock_AlreadyExists_ThrowsException(){
        String exceptionMsg = "Venue with code 456 already exists!";
        Venue venue = new Venue();

        CreateVenueCommand createVenueCommand = new CreateVenueCommand();

        createVenueCommand.setCode(456);
        when(venueRepository.findVenueByCode(createVenueCommand.getCode())).thenReturn(Optional.of(venue));

        ExceedingResourceException exception = assertThrows(
                ExceedingResourceException.class,
                ()-> venueService.save(createVenueCommand));

        assertEquals(exceptionMsg,exception.getMessage());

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

        when(venueRepository.findAll(pageable)).thenReturn(venuePage);

        Page<VenueDto> result = venueService.getAllVenues(pageable);

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);

        verify(venueRepository).findAll(captor.capture());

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