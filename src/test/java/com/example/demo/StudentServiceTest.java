package com.example.demo;

import com.example.demo.entity.Student;
import com.example.demo.entity.Course;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.CourseService;
import com.example.demo.service.StudentService;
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
    private CourseService courseService;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Test
    void testAddCourseToStudent() {
        Student student = new Student();
        student.setName("Test Student");
        student = studentRepository.save(student);

        Course course = new Course();
        course.setName("Test Course");
        course = courseRepository.save(course);

        Student updated = studentService.addCourseToStudent(student.getId(), List.of(course.getId()));
        assertEquals(1,updated.getCourses().size());
    }
}

