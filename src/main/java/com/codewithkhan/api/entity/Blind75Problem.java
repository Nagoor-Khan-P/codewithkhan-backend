package com.codewithkhan.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "blind_75_problems")
@com.fasterxml.jackson.annotation.JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Blind75Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private java.util.UUID id;

    private Integer sequenceNumber;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String difficulty;

    @ElementCollection
    @CollectionTable(name = "blind_75_problem_topics", joinColumns = @JoinColumn(name = "problem_id"))
    @Column(name = "topic")
    private java.util.List<String> topics;

    private String leetcodeUrl;
    
    private String videoUrl;
}
