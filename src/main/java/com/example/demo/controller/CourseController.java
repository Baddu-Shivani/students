package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseRepository courseRepo;

    public CourseController(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
    }

    @PostMapping
    public Course create(@RequestBody Course course) {
        return courseRepo.save(course);
    }

    @GetMapping("/{id}")
    public Optional<Course> get(@PathVariable Long id) {
        return courseRepo.findById(id);
    }

    @GetMapping
    public List<Course> getAll() {
        return courseRepo.findAll();
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody Course courseData) {
        return courseRepo.findById(id).map(c -> {
            c.setName(courseData.getName());
            return courseRepo.save(c);
        }).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        courseRepo.deleteById(id);
    }
}

