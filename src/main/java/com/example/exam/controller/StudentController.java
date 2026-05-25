package com.example.exam.controller;

import com.example.exam.entity.Student;
import com.example.exam.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public Student enrollStudent(@PathVariable Long studentId,
                                 @PathVariable Long courseId) {

        return studentService.enrollStudent(studentId, courseId);
    }
}