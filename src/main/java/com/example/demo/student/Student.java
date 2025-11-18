package com.example.demo.student;

import jakarta.persistence.*;

import java.lang.reflect.Constructor;
import java.time.LocalDate;
import java.time.Period;

// adding it as table to db
@Entity
@Table
public class Student {
    @Id
    @SequenceGenerator(
            name = "student_sequence",
            sequenceName = "student_sequence",
            allocationSize = 1
    )

    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "student_sequence"
    )
    private long id;
    private String name;
    private String email;
    // makes it not upload this one to the db
    @Transient
    private int age;
    private LocalDate dob;

    public Student() {
    }

    public Student(long id, LocalDate dob, String email, String name) {
        this.id = id;
        this.dob = dob;
        this.email = email;
        this.name = name;
    }

    // for creating new students
    public Student(String name, String email, LocalDate dob) {
        this.name = name;
        this.email = email;
        this.dob = dob;
    }

    public long getId() {
        return id;
    }

    public LocalDate getDob() {
        return dob;
    }

    // cal age instead
    public int getAge() {
        return Period.between(this.dob, LocalDate.now()).getYears();
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", dob=" + dob +
                '}';
    }
}
