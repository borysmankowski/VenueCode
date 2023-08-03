package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.mapper.VenueMapper;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;

    private final VenueMapper venueMapper;

    public Venue save(VenueDto command) {

        Venue venue = new Venue();
        venue.setName(command.getName());
        venue.setCode(command.getCode());
        venue.setAvailableSeats(command.getAvailableSeats());

        return venueRepository.save(venue);
    }

    public Page<VenueDto> getAllVenues(Pageable pageable) {
        Page<Venue> venuePage = venueRepository.findAll(pageable);
        return venuePage.map(VenueMapper::toDto);
    }
}
