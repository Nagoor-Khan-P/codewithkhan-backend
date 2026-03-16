package com.codewithkhan.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "daily_leetcode")
@com.fasterxml.jackson.annotation.JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class DailyLeetcode {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private java.util.UUID id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String difficulty;

    private String leetcodeUrl;

    private String videoUrl;

    @Column(columnDefinition = "TEXT")
    private String intuition;

    @Column(columnDefinition = "TEXT")
    private String solutionCode;

    @Column(nullable = false, unique = true)
    private LocalDate datePosted;
}
