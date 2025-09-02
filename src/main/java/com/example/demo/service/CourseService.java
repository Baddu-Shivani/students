package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepo;

    public CourseService(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
    }

    public Course createCourse(Course course) {
        return courseRepo.save(course);
    }

    public Optional<Course> getCourse(Long id) {
        return courseRepo.findById(id);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Course updateCourse(Long id, Course courseData) {
        return courseRepo.findById(id).map(c -> {
            c.setName(courseData.getName());
            return courseRepo.save(c);
        }).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public void deleteCourse(Long id) {
        courseRepo.deleteById(id);
    }
}
