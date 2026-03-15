package com.codewithkhan.api.config;

import com.codewithkhan.api.entity.Blind75Problem;
import com.codewithkhan.api.repository.Blind75ProblemRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private Blind75ProblemRepository blind75ProblemRepository;

    @Override
    public void run(String... args) throws Exception {
        seedBlind75Problems();
    }

    private void seedBlind75Problems() {
        System.out.println("Seeding Blind 75 problems from JSON...");

        ObjectMapper mapper = new ObjectMapper();
        TypeReference<List<Blind75Problem>> typeReference = new TypeReference<List<Blind75Problem>>(){};
        InputStream inputStream = TypeReference.class.getResourceAsStream("/blind75.json");
        
        if (inputStream == null) {
            System.out.println("Unable to find blind75.json");
            return;
        }

        try {
            List<Blind75Problem> problems = mapper.readValue(inputStream, typeReference);
            for (Blind75Problem problem : problems) {
                if (!blind75ProblemRepository.existsByTitle(problem.getTitle())) {
                    blind75ProblemRepository.save(problem);
                }
            }
            System.out.println("Finished seeding Blind 75 problems.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to seed Blind 75 problems from JSON.");
        }
    }
}
