package com.example.demo;

import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import com.example.demo.mappers.StudentMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
public class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void testAddCourseToStudent() {
        // Create student
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setName("Test Student");
        Student student = StudentMapper.toEntity(studentDTO);
        student = studentRepository.save(student);

        // Create course
        Course course = new Course();
        course.setName("Test Course");
        course = courseRepository.save(course);

        // Add course to student
        Student updated = studentService.addCourseToStudent(student.getId(), List.of(course.getId()));

        assertEquals(1, updated.getCourses().size());
        assertEquals("Test Course", updated.getCourses().iterator().next().getName());
    }
}
