package com.example.testmapperyszlify.repository;

import com.example.testmapperyszlify.model.Venue;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface VenueRepository extends JpaRepository<Venue,Integer> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT v FROM Venue v WHERE v.code = :code")
    Optional<Venue> findVenueByCodeForLock(@Param("code")int code);

    Optional<Venue> findVenueByCode(@Param("code")int code);

}
