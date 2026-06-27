package com.example.demo.controller;

import com.example.demo.Student;
import com.example.demo.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {

    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        logger.info("Was invoked method for create student");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(student));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        logger.info("Was invoked method for get student by id: {}", id);
        return studentService.getStudent(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        logger.info("Was invoked method for get all students");
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        logger.info("Was invoked method for update student with id: {}", id);
        try {
            return ResponseEntity.ok(studentService.updateStudent(id, student));
        } catch (RuntimeException e) {
            logger.error("Student with id = {} not found", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        logger.info("Was invoked method for delete student with id: {}", id);
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/age-between")
    public ResponseEntity<List<Student>> getStudentsByAgeBetween(
            @RequestParam int min,
            @RequestParam int max) {
        logger.info("Was invoked method for get students by age between {} and {}", min, max);
        return ResponseEntity.ok(studentService.findStudentsByAgeBetween(min, max));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getStudentsCount() {
        logger.info("Was invoked method for get students count");
        return ResponseEntity.ok(studentService.getTotalStudentsCount());
    }

    @GetMapping("/average-age")
    public ResponseEntity<Double> getAverageAge() {
        logger.info("Was invoked method for get average age");
        return ResponseEntity.ok(studentService.getAverageAge());
    }

    @GetMapping("/last-five")
    public ResponseEntity<List<Student>> getLastFiveStudents() {
        logger.info("Was invoked method for get last five students");
        return ResponseEntity.ok(studentService.getLastFiveStudents());
    }

    @GetMapping("/names-starting-with-a")
    public ResponseEntity<List<String>> getStudentNamesStartingWithA() {
        logger.info("Was invoked method for get student names starting with 'A'");

        List<String> result = studentService.getAllStudents().stream()
                .map(Student::getName)
                .map(String::toUpperCase)
                .filter(name -> name.startsWith("A"))
                .sorted()
                .collect(Collectors.toList());

        logger.debug("Found {} students with names starting with 'A'", result.size());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/average-age-stream")
    public ResponseEntity<Double> getAverageAgeStream() {
        logger.info("Was invoked method for get average age using stream");

        double average = studentService.getAllStudents().stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);

        logger.debug("Average age: {}", average);
        return ResponseEntity.ok(average);
    }
}