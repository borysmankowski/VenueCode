package com.example.testmapperyszlify.repository;

import com.example.testmapperyszlify.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Integer> {
}
