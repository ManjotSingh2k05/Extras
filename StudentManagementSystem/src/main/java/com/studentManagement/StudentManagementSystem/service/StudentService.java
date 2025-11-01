package com.studentManagement.StudentManagementSystem.service;

import com.studentManagement.StudentManagementSystem.model.Student;
import com.studentManagement.StudentManagementSystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;
    
    public Student createStudent(Student student){

        return repository.save(student);

    }
}
