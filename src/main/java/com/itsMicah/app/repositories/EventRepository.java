package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Event;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EventRepository extends PagingAndSortingRepository<Event, Long> {
    Optional<Event> findById(Long id);

    @Query(value = "SELECT * FROM events WHERE code = :code AND active = true", nativeQuery = true)
    Optional<Event> getEventByCode(@Param("code") String code);

    @Query(value = "SELECT * FROM events WHERE code = :code AND uuid = :uuid AND active = true", nativeQuery = true)
    Optional<Event> getEventByCodeAndUuid(@Param("code") String code, @Param("uuid") String uuid);
}
