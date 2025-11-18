package com.example.demo.student;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

// Service layer - business logic
@Service // where service is being used
public class StudentService {

    // init the repo into the service
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // gte all students
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    // add new student
    public void addNewStudent(Student student) {
        //find the matching email of if it dont exist
        Optional<Student> studentOptional = studentRepository.findStudentByEmail(student.getEmail());

        // if exists
        if(studentOptional.isPresent()) {
            throw new IllegalStateException("Email already in use");
        }
        // doesnt exist so add it
        studentRepository.save(student);
    }

    public void deleteStudent(Long studentId) {
        // does id exist
        boolean exists = studentRepository.existsById(studentId);
        // if exists
        if(!exists) {
            throw new IllegalStateException("Student not found with id: " + studentId);
        }
        // if not add
        studentRepository.deleteById(studentId);
    }

    @Transactional
    public void updateStudent(Long studentId, String name, String email) {
        // student exists
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalStateException("Student not found with id: " + studentId));

        // name things
        if(name != null && name.length() > 0 && !Objects.equals(student.getName(), name)) {
            student.setName(name);
        }
        // email things
        if(email != null && email.length() > 0 && !Objects.equals(student.getEmail(), email)) {
            Optional<Student> studentOptional = studentRepository.findStudentByEmail(email);
            if(studentOptional.isPresent()) {
                throw new IllegalStateException("Email already in use");
            }
            student.setEmail(email);
        }
    }
}

