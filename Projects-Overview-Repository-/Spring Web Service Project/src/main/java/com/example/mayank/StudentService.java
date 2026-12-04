package com.example.mayank;

import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service

public class StudentService {

        ArrayList<Student> students = new ArrayList<>();

        // Manually inserting student records
        public StudentService() {

            students.add(new Student(1, "Mayank", "Computer", 85.5));
            students.add(new Student(2, "Rahul", "IT", 90.0));
            students.add(new Student(3, "Amit", "Mechanical", 78.5));
            students.add(new Student(4, "Priya", "Computer", 92.5));

        }
    public String addStudent(Student s) {

        students.add(s);

        return "Student added successfully";
    }
        // Get all students
        public ArrayList<Student> getAllStudents() {

            return students;
        }

        // Get student by roll number
        public Student getStudentByRoll(int roll) {

            for(Student s : students) {

                if(s.getRoll() == roll) {
                    return s;
                }
            }

            return null;
        }
    }


