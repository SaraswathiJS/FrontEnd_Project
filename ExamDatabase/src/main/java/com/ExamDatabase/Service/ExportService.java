package com.ExamDatabase.Service;
import com.ExamDatabase.Entity.Students;
import com.ExamDatabase.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ExportService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Students> getAllStudentsWithRollNumbers() {
        // fetch all students with their roll numbers
        return studentRepository.findAll();
    }
}
