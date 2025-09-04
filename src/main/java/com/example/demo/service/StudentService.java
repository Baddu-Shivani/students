package com.example.demo.service;

import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.entity.Course;
import com.example.demo.mappers.StudentMapper;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentService(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    public Student createStudent(StudentDTO studentDTO) {
        Student student = StudentMapper.toEntity(studentDTO);
        return studentRepo.save(student);
    }

    public Optional<Student> getStudent(Long id) {
        return studentRepo.findById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student updateStudent(Long id, Student studentData) {
        return studentRepo.findById(id).map(s -> {
            s.setName(studentData.getName());
            return studentRepo.save(s);
        }).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }

    public Student addCourseToStudent(Long studentId, List<Long> courseIds) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        List<Course> courses = courseRepo.findAllById(courseIds);
        student.getCourses().addAll(courses);
        return studentRepo.save(student);
    }

    public Student removeCourseFromStudent(Long studentId, List<Long> courseIds) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        List<Course> courses = courseRepo.findAllById(courseIds);
        student.getCourses().removeAll(courses);
        return studentRepo.save(student);
    }
}
