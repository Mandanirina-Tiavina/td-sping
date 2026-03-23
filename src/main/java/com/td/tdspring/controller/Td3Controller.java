package com.td.tdspring.controller;

import java.util.List;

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

import com.td.tdspring.entity.Student;
import com.td.tdspring.service.StudentStore;

@RestController
public class Td3Controller {

    private final StudentStore store;

    public Td3Controller(StudentStore store) {
        this.store = store;
    }

    @GetMapping("/hello-world")
    public ResponseEntity<String> helloWorld() {
        return ResponseEntity.status(HttpStatus.OK)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.TEXT_PLAIN_VALUE)
                .header("X-Custom-Header", "my custom value")
                .body("Hello world!");
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam(value = "name", required = false) String name) {
        if (name == null || name.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Missing or invalid query parameter: name");
        }

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudents(@RequestBody List<Student> students) {
        try {
            store.addAll(students);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(store.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(null);
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> listStudents(@RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        if (accept == null || accept.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Missing header: Accept");
        }

        try {
            if (accept.contains(MediaType.TEXT_PLAIN_VALUE)) {
                String body = store.findAll().stream()
                        .map(s -> s.firstName() + " " + s.lastName())
                        .reduce((a, b) -> a + "," + b)
                        .orElse("");

                return ResponseEntity.ok()
                        .contentType(MediaType.TEXT_PLAIN)
                        .body(body);
            }

            if (accept.contains(MediaType.APPLICATION_JSON_VALUE)) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(store.findAll());
            }

            return ResponseEntity.status(501)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Format non supporté");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Internal server error");
        }
    }
}
