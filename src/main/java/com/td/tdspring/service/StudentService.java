package com.td.tdspring.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.td.tdspring.entity.Student;

@Service
public class StudentService {

    private final List<Student> studentsInMemory = new ArrayList<>();

    public synchronized void addAll(List<Student> students) {
        studentsInMemory.addAll(students);
    }

    public synchronized List<Student> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(studentsInMemory));
    }
}
