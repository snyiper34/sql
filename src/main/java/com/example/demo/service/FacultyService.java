package com.example.demo.service;

import com.example.demo.Faculty;
import com.example.demo.Repository.FacultyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.example.demo.Student;

@Service
public class FacultyService {

    private static final Logger logger = LoggerFactory.getLogger(FacultyService.class);

    private final FacultyRepository facultyRepository;

    @Autowired
    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty createFaculty(Faculty faculty) {
        logger.info("Was invoked method for create faculty");
        logger.debug("Creating faculty with name: {} and color: {}", faculty.getName(), faculty.getColor());

        Faculty savedFaculty = facultyRepository.save(faculty);
        logger.info("Faculty created successfully with id: {}", savedFaculty.getId());
        return savedFaculty;
    }

    public Optional<Faculty> getFaculty(Long id) {
        logger.info("Was invoked method for get faculty by id: {}", id);

        Optional<Faculty> faculty = facultyRepository.findById(id);

        if (faculty.isEmpty()) {
            logger.warn("Faculty with id = {} not found", id);
        } else {
            logger.debug("Found faculty: {}", faculty.get().getName());
        }

        return faculty;
    }

    public List<Faculty> getAllFaculties() {
        logger.info("Was invoked method for get all faculties");
        List<Faculty> faculties = facultyRepository.findAll();
        logger.debug("Found {} faculties", faculties.size());
        return faculties;
    }

    public Faculty updateFaculty(Long id, Faculty faculty) {
        logger.info("Was invoked method for update faculty with id: {}", id);
        logger.debug("Updating faculty: name={}, color={}", faculty.getName(), faculty.getColor());

        Faculty existingFaculty = facultyRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Faculty with id = {} not found for update", id);
                    return new RuntimeException("Faculty not found");
                });

        existingFaculty.setName(faculty.getName());
        existingFaculty.setColor(faculty.getColor());
        Faculty updatedFaculty = facultyRepository.save(existingFaculty);

        logger.info("Faculty with id = {} updated successfully", id);
        return updatedFaculty;
    }

    public void deleteFaculty(Long id) {
        logger.info("Was invoked method for delete faculty with id: {}", id);
        logger.warn("Deleting faculty with id: {}", id);

        if (!facultyRepository.existsById(id)) {
            logger.error("Faculty with id = {} not found for deletion", id);
            throw new RuntimeException("Faculty not found");
        }

        facultyRepository.deleteById(id);
        logger.info("Faculty with id = {} deleted successfully", id);
    }

    public List<Faculty> findFacultiesByName(String name) {
        logger.info("Was invoked method for find faculties by name: {}", name);
        List<Faculty> faculties = facultyRepository.findByNameContainingIgnoreCase(name);
        logger.debug("Found {} faculties with name containing: {}", faculties.size(), name);
        return faculties;
    }

    public List<Faculty> searchFaculties(String query) {
        logger.info("Was invoked method for search faculties by query: {}", query);
        List<Faculty> faculties = facultyRepository.findByNameContainingIgnoreCaseOrColorContainingIgnoreCase(query, query);
        logger.debug("Found {} faculties matching query", faculties.size());
        return faculties;
    }

    public List<Student> getFacultyStudents(Long facultyId) {
        logger.info("Was invoked method for get faculty students by faculty id: {}", facultyId);

        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> {
                    logger.error("Faculty with id = {} not found", facultyId);
                    return new RuntimeException("Faculty not found");
                });

        List<Student> students = faculty.getStudents();
        logger.debug("Faculty has {} students", students.size());
        return students;
    }
}