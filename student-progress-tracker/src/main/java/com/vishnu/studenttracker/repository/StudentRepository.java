package com.vishnu.studenttracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vishnu.studenttracker.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // No code needed: CRUD comes from JpaRepository
}
