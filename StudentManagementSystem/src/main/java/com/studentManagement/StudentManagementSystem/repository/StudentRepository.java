package com.studentManagement.StudentManagementSystem.repository;

import com.studentManagement.StudentManagementSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,  Long> {



}
