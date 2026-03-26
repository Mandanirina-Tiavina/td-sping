package com.td.tdspring.validator;

import java.util.List;

import org.springframework.stereotype.Component;

import com.td.tdspring.entity.Student;

@Component
public class StudentValidator {

    public void validateStudents(List<Student> students) {
        if (students == null || students.isEmpty()) {
            throw new BadRequestException("Students list cannot be null or empty");
        }

        for (Student s : students) {
            if (s == null) {
                throw new BadRequestException("Student cannot be null");
            }
            if (s.getReference() == null || s.getReference().isBlank()) {
                throw new BadRequestException("Student.reference cannot be null");
            }
            if (s.getFirstName() == null || s.getFirstName().isBlank()) {
                throw new BadRequestException("Student.firstName cannot be null");
            }
            if (s.getLastName() == null || s.getLastName().isBlank()) {
                throw new BadRequestException("Student.lastName cannot be null");
            }
        }
    }
}
