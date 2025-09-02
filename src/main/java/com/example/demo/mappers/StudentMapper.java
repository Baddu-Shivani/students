package com.example.demo.mappers;

import com.example.demo.dto.CourseDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Student;

import java.util.List;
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
}
