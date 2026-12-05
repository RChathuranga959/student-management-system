package com.example.student;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentControllerTest {

    private final StudentRepository repository =
            mock(StudentRepository.class);

    private final StudentController controller =
            new StudentController(repository);

    @Test
    void testGetAllStudents() {
        Student student = new Student(
                "Test Student",
                "student@example.com",
                "Cloud Computing");

        when(repository.findAll()).thenReturn(List.of(student));

        assertEquals(1, controller.getAllStudents().size());
    }

    @Test
    void testAddStudent() {
        Student student = new Student(
                "Test Student",
                "student@example.com",
                "Cloud Computing");

        when(repository.save(org.mockito.ArgumentMatchers.any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertEquals(HttpStatus.CREATED,
                controller.addStudent(new StudentRequest(student.getName(), student.getEmail(), student.getCourse())).getStatusCode());
    }

    @Test
    void testStudentNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertEquals(HttpStatus.NOT_FOUND,
                controller.getStudent(1L).getStatusCode());
    }

    @Test
    void testDeleteStudent() {
        when(repository.existsById(1L)).thenReturn(true);

        assertEquals(HttpStatus.NO_CONTENT,
                controller.deleteStudent(1L).getStatusCode());

        verify(repository).deleteById(1L);
    }
}
