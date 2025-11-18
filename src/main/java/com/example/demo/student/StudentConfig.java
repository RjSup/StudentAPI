package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static java.util.Calendar.AUGUST;
import static java.util.Calendar.JANUARY;

// adding student

@Configuration
public class StudentConfig {
    // bean
    @Bean
    CommandLineRunner init(StudentRepository studentRepository) {
        // add students
        return args -> {
            Student ryan = new Student(
                    "ryan",
                    "ryan@mail.com",
                    LocalDate.of(2000, Month.JANUARY, 8)
            );

            Student sam = new Student(
                    "sam",
                    "sam@mail.com",
                    LocalDate.of(2000, Month.AUGUST, 10)
            );

            // svae to db
            studentRepository.saveAll(
                    List.of(ryan, sam)
            );
        };
    }
}
