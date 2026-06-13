package com.example.demo.service;

import com.example.demo.Student;
import com.example.demo.Repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        logger.info("Was invoked method for create student");
        logger.debug("Creating student with name: {} and age: {}", student.getName(), student.getAge());

        Student savedStudent = studentRepository.save(student);
        logger.info("Student created successfully with id: {}", savedStudent.getId());
        return savedStudent;
    }

    public Optional<Student> getStudent(Long id) {
        logger.info("Was invoked method for get student by id: {}", id);

        Optional<Student> student = studentRepository.findById(id);

        if (student.isEmpty()) {
            logger.warn("Student with id = {} not found", id);
        } else {
            logger.debug("Found student: {}", student.get().getName());
        }

        return student;
    }

    public List<Student> getAllStudents() {
        logger.info("Was invoked method for get all students");
        List<Student> students = studentRepository.findAll();
        logger.debug("Found {} students", students.size());
        return students;
    }

    public Student updateStudent(Long id, Student student) {
        logger.info("Was invoked method for update student with id: {}", id);
        logger.debug("Updating student: name={}, age={}", student.getName(), student.getAge());

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Student with id = {} not found for update", id);
                    return new RuntimeException("Student not found");
                });

        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        Student updatedStudent = studentRepository.save(existingStudent);

        logger.info("Student with id = {} updated successfully", id);
        return updatedStudent;
    }

    public void deleteStudent(Long id) {
        logger.info("Was invoked method for delete student with id: {}", id);
        logger.warn("Deleting student with id: {}", id);

        if (!studentRepository.existsById(id)) {
            logger.error("Student with id = {} not found for deletion", id);
            throw new RuntimeException("Student not found");
        }

        studentRepository.deleteById(id);
        logger.info("Student with id = {} deleted successfully", id);
    }

    public List<Student> findStudentsByName(String name) {
        logger.info("Was invoked method for find students by name: {}", name);
        List<Student> students = studentRepository.findByName(name);
        logger.debug("Found {} students with name: {}", students.size(), name);
        return students;
    }

    public List<Student> findStudentsByAgeBetween(int min, int max) {
        logger.info("Was invoked method for find students by age between {} and {}", min, max);
        List<Student> students = studentRepository.findByAgeBetween(min, max);
        logger.debug("Found {} students in age range", students.size());
        return students;
    }

    public List<Student> findStudentsByAgeGreaterThan(int age) {
        logger.info("Was invoked method for find students by age greater than {}", age);
        List<Student> students = studentRepository.findByAgeGreaterThan(age);
        logger.debug("Found {} students older than {}", students.size(), age);
        return students;
    }

    public long getTotalStudentsCount() {
        logger.info("Was invoked method for get total students count");
        long count = studentRepository.getTotalStudentsCount();
        logger.debug("Total students count: {}", count);
        return count;
    }

    public double getAverageAge() {
        logger.info("Was invoked method for get average age of students");
        Double avg = studentRepository.getAverageAge();
        double result = avg != null ? avg : 0.0;
        logger.debug("Average student age: {}", result);
        return result;
    }

    public List<Student> getLastFiveStudents() {
        logger.info("Was invoked method for get last five students");
        List<Student> students = studentRepository.findLastFiveStudents();
        logger.debug("Returned {} last students", students.size());
        return students;
    }
}