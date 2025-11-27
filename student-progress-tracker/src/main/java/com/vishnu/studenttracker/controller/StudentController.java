package com.vishnu.studenttracker.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.vishnu.studenttracker.entity.Student;
import com.vishnu.studenttracker.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Show all students
    @GetMapping("/list")
    public String listStudents(Model model) {
        List<Student> students = service.findAll();
        model.addAttribute("students", students);
        return "students-list";   // maps to students-list.html
    }

    // Show empty form to add a new student
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";    // student-form.html
    }

    // Show pre-filled form to update
    @GetMapping("/update")
    public String showUpdateForm(@RequestParam("id") Long id, Model model) {
        Student student = service.findById(id);
        model.addAttribute("student", student);
        return "student-form";
    }

    // Save student (both add + update)
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.save(student);
        return "redirect:/students/list";
    }

    // Delete student
    @GetMapping("/delete")
    public String deleteStudent(@RequestParam("id") Long id) {
        service.deleteById(id);
        return "redirect:/students/list";
    }

    // Optional: when you go to /, redirect to list
    @GetMapping("/")
    public String home() {
        return "redirect:/students/list";
    }
}
