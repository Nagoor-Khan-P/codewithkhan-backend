package com.codewithkhan.api.repository;

import com.codewithkhan.api.entity.UserBlind75Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserBlind75ProgressRepository extends JpaRepository<UserBlind75Progress, Long> {
    List<UserBlind75Progress> findByUserId(UUID userId);
    Optional<UserBlind75Progress> findByUserIdAndProblemId(UUID userId, Long problemId);
}
