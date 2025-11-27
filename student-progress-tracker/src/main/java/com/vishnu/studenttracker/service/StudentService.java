package com.vishnu.studenttracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vishnu.studenttracker.entity.Student;
import com.vishnu.studenttracker.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    // Spring will auto-inject StudentRepository here
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> findAll() {
        return repo.findAll();
    }

    public Student findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Student student) {
        double assignment = student.getAssignmentScore() != null ? student.getAssignmentScore() : 0;
        double exam = student.getExamScore() != null ? student.getExamScore() : 0;

        // Overall score formula: 40% assignment + 60% exam
        double overall = (0.4 * assignment) + (0.6 * exam);
        student.setOverallScore(overall);

        repo.save(student);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
