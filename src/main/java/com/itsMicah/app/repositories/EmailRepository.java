package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Email;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface EmailRepository extends PagingAndSortingRepository<Email, Long> {
    Optional<Email> findById(Long id);
}
