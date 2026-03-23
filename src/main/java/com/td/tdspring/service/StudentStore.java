package com.td.tdspring.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.td.tdspring.entity.Student;

import org.springframework.stereotype.Component;

@Component
public class StudentStore {

    private final List<Student> students = new ArrayList<>();

    public synchronized List<Student> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    public synchronized void addAll(List<Student> newStudents) {
        students.addAll(newStudents);
    }
}
