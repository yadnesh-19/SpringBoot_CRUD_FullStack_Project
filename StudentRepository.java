package com.example.studentcrud.repository;

import com.example.studentcrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already provides save, findAll, findById and delete methods.
public interface StudentRepository extends JpaRepository<Student, Long> {
}
