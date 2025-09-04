package com.example.demo.controller;

import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    private StudentDTO studentDTO;
    private Student savedStudent;

    @BeforeEach
    void setUp() {
        studentDTO = new StudentDTO();
        studentDTO.setName("Student A");

        savedStudent = new Student();
        savedStudent.setId(1L);
        savedStudent.setName("Student A");
    }

    @Test
    void createStudent_shouldReturnSavedStudent() {
        when(studentService.createStudent(any(StudentDTO.class))).thenReturn(savedStudent);

        Student result = studentController.createStudent(studentDTO);

        assertThat(result.getName()).isEqualTo("Student A");
        assertThat(result.getId()).isEqualTo(1L);

        verify(studentService, times(1)).createStudent(studentDTO);
        verifyNoMoreInteractions(studentService);
    }
}
