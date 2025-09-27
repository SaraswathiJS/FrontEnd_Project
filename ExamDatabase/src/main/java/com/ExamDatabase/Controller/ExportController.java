package com.ExamDatabase.Controller;

import com.ExamDatabase.Entity.Students;
import com.ExamDatabase.Service.ExportService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@Controller
public class ExportController {

    @Autowired
    private ExportService exportService;

    @GetMapping("/export")
    public void exportToCSV(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=exam_roll_numbers.csv");

        PrintWriter writer = response.getWriter();
        writer.println("Student ID, Name, Email, Course, Roll ID, Exam Roll No");

        List<Students> students = exportService.getAllStudentsWithRollNumbers();

        for (Students student : students) {
            String rollId = student.getRollNumber() != null ? student.getRollNumber().getRollId().toString() : "N/A";
            String examRollNo = student.getRollNumber() != null ? student.getRollNumber().getExamRollNo() : "N/A";

            writer.println(student.getStudentId() + "," +
                    student.getStudentName() + "," +
                    student.getEmail() + "," +
                    student.getCourse() + "," +
                    rollId + "," +
                    examRollNo);
        }

        writer.flush();
        writer.close();
    }
}
