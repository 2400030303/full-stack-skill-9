package com.klu.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.model.StudentAttendance;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private List<StudentAttendance> students = new ArrayList<>();
    private int idCounter = 100;

    // CREATE
    @PostMapping
    public ResponseEntity<StudentAttendance> addStudent(@RequestBody StudentAttendance student) {
        student.setId(++idCounter);
        student.setLastUpdated(LocalDateTime.now().toString());
        students.add(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public List<StudentAttendance> getAllStudents() {
        return students;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        for (StudentAttendance s : students) {
            if (s.getId() == id) {
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student with ID " + id + " not found");
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id,
                                           @RequestBody StudentAttendance updated) {
        for (StudentAttendance s : students) {
            if (s.getId() == id) {
                s.setName(updated.getName());
                s.setSection(updated.getSection());
                s.setAttendancePercent(updated.getAttendancePercent());
                s.setLastUpdated(LocalDateTime.now().toString());
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student with ID " + id + " not found");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        for (StudentAttendance s : students) {
            if (s.getId() == id) {
                students.remove(s);
                return ResponseEntity.ok("Student deleted successfully");
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student with ID " + id + " not found");
    }

    // SEARCH
    @GetMapping("/search")
    public List<StudentAttendance> searchStudents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String section) {

        List<StudentAttendance> result = new ArrayList<>();

        for (StudentAttendance s : students) {
            boolean match = true;

            if (name != null && !s.getName().toLowerCase().contains(name.toLowerCase())) {
                match = false;
            }

            if (section != null && !s.getSection().equalsIgnoreCase(section)) {
                match = false;
            }

            if (match) {
                result.add(s);
            }
        }
        return result;
    }
}
