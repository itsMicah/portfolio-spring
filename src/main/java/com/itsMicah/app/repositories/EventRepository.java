package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Event;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface EventRepository extends PagingAndSortingRepository<Event, Long> {
    Optional<Event> findById(Long id);
}
