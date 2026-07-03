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

    @GetMapping("/print-parallel")
    public ResponseEntity<String> printStudentsParallel() {
        logger.info("Was invoked method for print students in parallel mode");

        List<Student> students = studentService.getAllStudents();

        if (students.size() < 6) {
            logger.warn("Not enough students (need at least 6, have {})", students.size());
            return ResponseEntity.badRequest().body("Need at least 6 students");
        }

        List<String> names = students.stream()
                .limit(6)
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println("=== PARALLEL MODE ===");

        System.out.println("Main thread - Student 1: " + names.get(0));
        System.out.println("Main thread - Student 2: " + names.get(1));

        Thread thread1 = new Thread(() -> {
            System.out.println("Thread-1 - Student 3: " + names.get(2));
            System.out.println("Thread-1 - Student 4: " + names.get(3));
        });

        Thread thread2 = new Thread(() -> {
            System.out.println("Thread-2 - Student 5: " + names.get(5));
            System.out.println("Thread-2 - Student 6: " + names.get(4));
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            logger.error("Thread interrupted: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println("=== END PARALLEL ===");

        logger.info("All students printed in parallel mode");
        return ResponseEntity.ok("Students printed in parallel mode. Check console.");
    }

    @GetMapping("/print-synchronized")
    public ResponseEntity<String> printStudentsSynchronized() {
        logger.info("Was invoked method for print students in synchronized mode");

        List<Student> students = studentService.getAllStudents();

        if (students.size() < 6) {
            logger.warn("Not enough students (need at least 6, have {})", students.size());
            return ResponseEntity.badRequest().body("Need at least 6 students");
        }

        List<String> names = students.stream()
                .limit(6)
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println("=== SYNCHRONIZED MODE ===");

        printNameSynchronized(names.get(0), "Main thread");
        printNameSynchronized(names.get(1), "Main thread");

        Thread thread1 = new Thread(() -> {
            printNameSynchronized(names.get(2), "Thread-1");
            printNameSynchronized(names.get(3), "Thread-1");
        });

        Thread thread2 = new Thread(() -> {
            printNameSynchronized(names.get(4), "Thread-2");
            printNameSynchronized(names.get(5), "Thread-2");
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            logger.error("Thread interrupted: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println("=== END SYNCHRONIZED ===");

        logger.info("All students printed in synchronized mode");
        return ResponseEntity.ok("Students printed in synchronized mode. Check console.");
    }

    private synchronized void printNameSynchronized(String name, String threadName) {
        System.out.println(threadName + " - " + name);
    }
}