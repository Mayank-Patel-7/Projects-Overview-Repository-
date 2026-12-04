package com.example.mayank;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
@RequestMapping("/student")
public class StudentController {
        private final StudentService service;

        public StudentController(StudentService service) {
            this.service = service;
        }
        @PostMapping
            public String addStudent(@RequestBody Student s) {
            return service.addStudent(s);
        }
        // Get all students
        @GetMapping
        public ArrayList<Student> getAllStudents() {

            return service.getAllStudents();
        }

        // Get student by roll number
        @GetMapping("/{roll}")
        public Student getStudent(@PathVariable int roll) {

            return service.getStudentByRoll(roll);
        }
    }

