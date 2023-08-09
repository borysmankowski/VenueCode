package com.example.testmapperyszlify.service;

import com.example.testmapperyszlify.exception.ExceedingResourceException;
import com.example.testmapperyszlify.mapper.VenueMapper;
import com.example.testmapperyszlify.model.CreateVenueCommand;
import com.example.testmapperyszlify.model.Venue;
import com.example.testmapperyszlify.model.VenueDto;
import com.example.testmapperyszlify.repository.VenueRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;

    private final VenueMapper venueMapper;

    @Transactional
    public VenueDto save(CreateVenueCommand command) {

        if (venueRepository.findVenueByCodeForLock(command.getCode()).isPresent()) {
            throw new ExceedingResourceException("Venue with code " + command.getCode() + " already exists!");
        }

        Venue newVenue = venueMapper.fromDto(command);
        Venue savedVenue = venueRepository.save(newVenue);

        return venueMapper.toDto(savedVenue);
    }

    public Page<VenueDto> getAllVenues(Pageable pageable) {
        Page<Venue> venuePage = venueRepository.findAllBy(pageable);
        return venuePage.map(VenueMapper::toDtoWithEventCount);
    }
}
