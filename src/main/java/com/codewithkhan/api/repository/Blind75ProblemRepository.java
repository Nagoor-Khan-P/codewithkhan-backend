package com.codewithkhan.api.repository;

import com.codewithkhan.api.entity.Blind75Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Blind75ProblemRepository extends JpaRepository<Blind75Problem, java.util.UUID> {
    boolean existsByTitle(String title);
    Blind75Problem findByTitle(String title);
    java.util.List<Blind75Problem> findAllByOrderBySequenceNumberAsc();
}
