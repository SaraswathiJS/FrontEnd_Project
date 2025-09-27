package com.ExamDatabase.Controller;

import com.ExamDatabase.Entity.Students;
import com.ExamDatabase.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public Students addStudent(@RequestBody Students student) {
        return studentService.saveStudent(student);
    }
    // 👉 Get all students
    @GetMapping("/all")
    public java.util.List<Students> getAllStudents() {
        return studentService.getAllStudents();
    }
}
