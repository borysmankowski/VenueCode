package com.example.testmapperyszlify.repository;

import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue,Integer> {
}
