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

import java.util.concurrent.locks.ReentrantLock;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;

    private final VenueMapper venueMapper;

    private final ReentrantLock venueLock = new ReentrantLock();


    @Transactional
    public VenueDto save(CreateVenueCommand command) {
        venueLock.lock();
        try {
            if (venueRepository.findVenueByCode(command.getCode()).isPresent()) {
                throw new ExceedingResourceException("Venue with code " + command.getCode() + " already exists!");
            }


            Venue newVenue = venueMapper.fromDto(command);
            Venue savedVenue = venueRepository.save(newVenue);

            return venueMapper.toDto(savedVenue);
        } finally {
            venueLock.unlock();
        }
    }

    public Page<VenueDto> getAllVenues(Pageable pageable) {
        Page<Venue> venuePage = venueRepository.findAllBy(pageable);
        return venuePage.map(VenueMapper::toDtoWithEventCount);
    }
}
