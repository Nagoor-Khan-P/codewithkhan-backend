package com.codewithkhan.api.repository;

import com.codewithkhan.api.entity.DailyLeetcode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface DailyLeetcodeRepository extends JpaRepository<DailyLeetcode, java.util.UUID> {
    Optional<DailyLeetcode> findByDatePosted(LocalDate datePosted);
    Page<DailyLeetcode> findAllByOrderByDatePostedDesc(Pageable pageable);
}
