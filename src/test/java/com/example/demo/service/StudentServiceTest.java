package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    private Student existingStudent;
    private Course testCourse;

    @BeforeEach
    void setUp() {
        existingStudent = new Student();
        existingStudent.setId(1L);
        existingStudent.setName("Test Student");

        testCourse = new Course();
        testCourse.setId(10L);
        testCourse.setName("Test Course");
    }

    @Test
    void addCourseToStudent_shouldAttachCourses_andPersist_andReturnUpdatedStudent() {
        Long studentId = existingStudent.getId();
        List<Long> courseIds = List.of(testCourse.getId());

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(existingStudent));
        when(courseRepository.findAllById(courseIds)).thenReturn(List.of(testCourse));
        when(studentRepository.save(any(Student.class))).thenAnswer(inv -> inv.getArgument(0));

        Student updated = studentService.addCourseToStudent(studentId, courseIds);

        assertThat(updated.getCourses()).hasSize(1);
        assertThat(updated.getCourses().iterator().next().getName()).isEqualTo("Test Course");

        verify(studentRepository, times(1)).findById(studentId);
        verify(courseRepository, times(1)).findAllById(courseIds);

        ArgumentCaptor<Student> captor = ArgumentCaptor.forClass(Student.class);
        verify(studentRepository, times(1)).save(captor.capture());

        Student savedEntity = captor.getValue();
        assertThat(savedEntity.getId()).isEqualTo(studentId);
        assertThat(savedEntity.getCourses())
                .hasSize(1)
                .first()
                .satisfies(c -> {
                    assertThat(c.getId()).isEqualTo(10L);
                    assertThat(c.getName()).isEqualTo("Test Course");
                });

        verifyNoMoreInteractions(studentRepository, courseRepository);
    }
}
