package com.codewithkhan.api.repository;

import com.codewithkhan.api.entity.DailyLeetcode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyLeetcodeRepository extends JpaRepository<DailyLeetcode, Long> {
    Optional<DailyLeetcode> findByDatePosted(LocalDate datePosted);
    List<DailyLeetcode> findAllByOrderByDatePostedDesc();
}
