package com.example.testmapperyszlify.repository;

import com.example.testmapperyszlify.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Integer> {

    boolean existsByVenueCodeAndDate(@Param("code")int code,@Param("date") LocalDate date);
}
