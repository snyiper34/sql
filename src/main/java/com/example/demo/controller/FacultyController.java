package com.example.demo.controller;

import com.example.demo.Faculty;
import com.example.demo.Student;
import com.example.demo.service.FacultyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/faculties")
public class FacultyController {

    private static final Logger logger = LoggerFactory.getLogger(FacultyController.class);
    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @PostMapping
    public ResponseEntity<Faculty> createFaculty(@RequestBody Faculty faculty) {
        logger.info("Was invoked method for create faculty");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(facultyService.createFaculty(faculty));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFaculty(@PathVariable Long id) {
        logger.info("Was invoked method for get faculty by id: {}", id);
        return facultyService.getFaculty(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Faculty>> getAllFaculties() {
        logger.info("Was invoked method for get all faculties");
        return ResponseEntity.ok(facultyService.getAllFaculties());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Faculty> updateFaculty(@PathVariable Long id, @RequestBody Faculty faculty) {
        logger.info("Was invoked method for update faculty with id: {}", id);
        try {
            return ResponseEntity.ok(facultyService.updateFaculty(id, faculty));
        } catch (RuntimeException e) {
            logger.error("Faculty with id = {} not found", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable Long id) {
        logger.info("Was invoked method for delete faculty with id: {}", id);
        facultyService.deleteFaculty(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/search")
    public ResponseEntity<List<Faculty>> searchFaculties(@RequestParam String query) {
        logger.info("Was invoked method for search faculties by query: {}", query);
        List<Faculty> result = facultyService.searchFaculties(query);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<Student>> getFacultyStudents(@PathVariable Long id) {
        logger.info("Was invoked method for get faculty students by faculty id: {}", id);
        return facultyService.getFaculty(id)
                .map(Faculty::getStudents)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/longest-name")
    public ResponseEntity<String> getLongestFacultyName() {
        logger.info("Was invoked method for get longest faculty name");

        String longestName = facultyService.getAllFaculties().stream()
                .map(Faculty::getName)
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        logger.debug("Longest faculty name: '{}' (length: {})", longestName, longestName.length());
        return ResponseEntity.ok(longestName);
    }
}