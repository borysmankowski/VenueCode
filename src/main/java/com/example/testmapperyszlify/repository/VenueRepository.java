package com.example.testmapperyszlify.repository;

import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.util.Optional;

public interface VenueRepository extends JpaRepository<Venue,Integer> {

    Optional<Venue> findVenueByCode(@Param("code")int code);

}
