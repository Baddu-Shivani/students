package com.example.demo.controller;

import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.mappers.StudentMapper;
import com.example.demo.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping
    public StudentDTO create(@RequestBody StudentDTO studentDTO) {
        Student student = StudentMapper.toEntity(studentDTO);
        Student saved = studentService.createStudent(student);
        return StudentMapper.toDTO(saved);
    }


    @GetMapping("/{id}")
    public StudentDTO get(@PathVariable Long id) {
        Student student = studentService.getStudent(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return StudentMapper.toDTO(student);
    }


    @GetMapping
    public List<StudentDTO> getAll() {
        return studentService.getAllStudents().stream()
                .map(StudentMapper::toDTO)
                .collect(Collectors.toList());
    }


    @PutMapping("/{id}")
    public StudentDTO update(@PathVariable Long id, @RequestBody StudentDTO studentDTO) {
        Student student = StudentMapper.toEntity(studentDTO);
        Student updated = studentService.updateStudent(id, student);
        return StudentMapper.toDTO(updated);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }


    @PostMapping("/{studentId}/courses")
    public StudentDTO addCourses(@PathVariable Long studentId, @RequestBody List<Long> courseIds) {
        Student updated = studentService.addCourseToStudent(studentId, courseIds);
        return StudentMapper.toDTO(updated);
    }


    @DeleteMapping("/{studentId}/courses")
    public StudentDTO removeCourses(@PathVariable Long studentId, @RequestBody List<Long> courseIds) {
        Student updated = studentService.removeCourseFromStudent(studentId, courseIds);
        return StudentMapper.toDTO(updated);
    }
}
