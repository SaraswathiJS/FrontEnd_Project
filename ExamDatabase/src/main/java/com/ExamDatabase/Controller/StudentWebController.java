package com.ExamDatabase.Controller;

import com.ExamDatabase.Entity.Students;
import com.ExamDatabase.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentWebController {
    @Autowired
    private final StudentService studentService;

    public StudentWebController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Show all students
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "ListStudent"; // templates/list-students.html
    }

    // Show form to add student
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Students());
        return "AddStudent"; // templates/add-student.html
    }

    // Save student from form
    @PostMapping
    public String saveStudent(@ModelAttribute Students student,
                              RedirectAttributes redirectAttrs) {
        Students saved = studentService.saveStudent(student);
        redirectAttrs.addFlashAttribute("success",
                "Saved with Roll No: " + saved.getRollNumber().getExamRollNo());
        return "redirect:/students";
    }
}
