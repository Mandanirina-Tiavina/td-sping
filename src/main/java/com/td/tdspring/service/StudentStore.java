package com.td.tdspring.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.td.tdspring.entity.Student;

@Component
public class StudentStore {

    private final List<Student> students = new ArrayList<>();

    public synchronized void addAll(List<Student> newStudents) {
        students.addAll(newStudents);
    }

    public synchronized List<Student> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }
}
