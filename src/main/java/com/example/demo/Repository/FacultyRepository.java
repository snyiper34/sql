package com.example.demo.Repository;

import com.example.demo.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    List<Faculty> findByName(String name);
    List<Faculty> findByColor(String color);
}