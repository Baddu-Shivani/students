package com.example.demo.mappers;

import com.example.demo.dto.CourseDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Student;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StudentMapper {


    public static StudentDTO toDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());

        List<CourseDTO> courseDTOs = student.getCourses().stream()
                .map(course -> {
                    CourseDTO cDto = new CourseDTO();
                    cDto.setId(course.getId());
                    cDto.setName(course.getName());
                    return cDto;
                })
                .collect(Collectors.toList());

        dto.setCourses(courseDTOs);
        return dto;
    }


    public static Student toEntity(StudentDTO dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());


        Set<Course> courses = new HashSet<>();
        if (dto.getCourses() != null) {
            courses = dto.getCourses().stream()
                    .map(cDto -> {
                        Course course = new Course();
                        course.setId(cDto.getId());
                        course.setName(cDto.getName());
                        return course;
                    })
                    .collect(Collectors.toSet());
        }
        student.setCourses(courses);

        return student;
    }
}
