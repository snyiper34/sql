package com.example.demo.controller;

import com.example.demo.Faculty;
import com.example.demo.service.FacultyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FacultyController.class)
@DisplayName("Задание 2: Модульные тесты FacultyController с WebMvcTest")
class FacultyControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FacultyService facultyService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /faculties - создание факультета")
    void createFaculty_ShouldReturnCreatedFaculty() throws Exception {
        Faculty faculty = new Faculty("Гриффиндор", "красный");
        Faculty savedFaculty = new Faculty("Гриффиндор", "красный");
        savedFaculty.setId(1L);

        when(facultyService.createFaculty(any(Faculty.class))).thenReturn(savedFaculty);

        mockMvc.perform(post("/faculties")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(faculty)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Гриффиндор"));
    }

    @Test
    @DisplayName("GET /faculties - получение всех факультетов")
    void getAllFaculties_ShouldReturnListOfFaculties() throws Exception {
        Faculty faculty1 = new Faculty("Гриффиндор", "красный");
        faculty1.setId(1L);
        Faculty faculty2 = new Faculty("Слизерин", "зеленый");
        faculty2.setId(2L);

        when(facultyService.getAllFaculties()).thenReturn(Arrays.asList(faculty1, faculty2));

        mockMvc.perform(get("/faculties"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("GET /faculties/{id} - получение факультета по ID")
    void getFacultyById_WhenExists_ShouldReturnFaculty() throws Exception {
        Faculty faculty = new Faculty("Гриффиндор", "красный");
        faculty.setId(1L);

        when(facultyService.getFaculty(1L)).thenReturn(Optional.of(faculty));

        mockMvc.perform(get("/faculties/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Гриффиндор"));
    }

    @Test
    @DisplayName("GET /faculties/{id} - несуществующий ID возвращает 404")
    void getFacultyById_WhenNotExists_ShouldReturnNotFound() throws Exception {
        when(facultyService.getFaculty(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/faculties/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("PUT /faculties/{id} - обновление факультета")
    void updateFaculty_WhenExists_ShouldReturnUpdatedFaculty() throws Exception {
        Faculty updatedFaculty = new Faculty("Слизерин", "зеленый");
        updatedFaculty.setId(1L);

        when(facultyService.updateFaculty(eq(1L), any(Faculty.class))).thenReturn(updatedFaculty);

        mockMvc.perform(put("/faculties/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedFaculty)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Слизерин"));
    }

    @Test
    @DisplayName("DELETE /faculties/{id} - удаление факультета")
    void deleteFaculty_ShouldReturnNoContent() throws Exception {
        doNothing().when(facultyService).deleteFaculty(1L);

        mockMvc.perform(delete("/faculties/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /faculties/search - поиск факультета по имени или цвету")
    void searchFaculties_ShouldReturnFilteredFaculties() throws Exception {
        Faculty faculty = new Faculty("Гриффиндор", "красный");
        faculty.setId(1L);

        when(facultyService.searchFaculties("гри")).thenReturn(Arrays.asList(faculty));

        mockMvc.perform(get("/faculties/search")
                        .param("query", "гри"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}