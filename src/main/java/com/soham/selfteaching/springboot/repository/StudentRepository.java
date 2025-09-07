package com.soham.selfteaching.springboot.repository;

import com.soham.selfteaching.springboot.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
