package com.example.testmapperyszlify.repository;

import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Integer> {

    boolean existsByVenueCodeAndDate(@Param("code")int code,@Param("date") LocalDate date);
    @Query("SELECT e FROM Event e LEFT JOIN FETCH e.venue")
    Page<Event> findAllBy(Pageable pageable);

}
