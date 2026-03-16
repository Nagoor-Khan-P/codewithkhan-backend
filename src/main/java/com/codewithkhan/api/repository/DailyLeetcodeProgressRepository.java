package com.codewithkhan.api.repository;

import com.codewithkhan.api.entity.DailyLeetcodeProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DailyLeetcodeProgressRepository extends JpaRepository<DailyLeetcodeProgress, UUID> {
    List<DailyLeetcodeProgress> findByUserId(UUID userId);
    Optional<DailyLeetcodeProgress> findByUserIdAndProblemId(UUID userId, UUID problemId);
    List<DailyLeetcodeProgress> findByUserIdAndProblemIdIn(UUID userId, List<UUID> problemIds);
}
