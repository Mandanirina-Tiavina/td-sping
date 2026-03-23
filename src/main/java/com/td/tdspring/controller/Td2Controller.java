package com.td.tdspring.controller;

import java.util.List;

import com.td.tdspring.entity.Student;
import com.td.tdspring.service.StudentStore;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class Td2Controller {

    private final StudentStore store;

    public Td2Controller(StudentStore store) {
        this.store = store;
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam(defaultValue="World") String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> students) {
        store.addAll(students);
        return store.findAll().stream()
                .map(s -> s.firstName() + " " + s.lastName())
                .reduce((a, b) -> a + "," + b)
                .orElse("");
    }

    @GetMapping("/students")
    public ResponseEntity<String> listStudents(@RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        if (accept != null && !accept.contains(MediaType.TEXT_PLAIN_VALUE)) {
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "Format non supporté");
        }

        String body = store.findAll().stream()
                .map(s -> s.firstName() + " " + s.lastName())
                .reduce((a, b) -> a + "," + b)
                .orElse("");

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(body);
    }
}
