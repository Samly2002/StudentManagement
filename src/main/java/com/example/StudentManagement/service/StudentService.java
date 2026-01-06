package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.StudentRequest;
import com.example.StudentManagement.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {

    Student createStudent(StudentRequest request);

    Page<Student> getAllStudents(Pageable pageable);

    Student getStudentById(Long id);

    Student updateStudent(Long id, StudentRequest request);

    void deleteStudent(Long id);

    // ✅ Search support
    List<Student> searchStudents(String name, String course);
}
