package com.codewithkhan.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user_blind_75_progress", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "problem_id"})
})
public class UserBlind75Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Blind75Problem problem;

    @Column(nullable = false)
    private String status; // TODO, DOING, SOLVED

    @Column(columnDefinition = "TEXT")
    private String notes;
    
    private Instant lastUpdated;
}
