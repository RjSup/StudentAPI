package com.example.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// data access

// add type of data and the id for it
@Repository // tell app its a repo interfacing with data
public interface StudentRepository extends JpaRepository<Student, Long> {

    // find user by email
    // @Query("SELECT s FROM Student s WHERE s.email = ?1")
    Optional<Student> findStudentByEmail(String email);
}
