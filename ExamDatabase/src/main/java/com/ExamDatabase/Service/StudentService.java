package com.ExamDatabase.Service;

import com.ExamDatabase.Entity.RollNumber;
import com.ExamDatabase.Entity.Students;
import com.ExamDatabase.Repository.RollnumberRepository;
import com.ExamDatabase.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private RollnumberRepository rollnumberRepository;

    // Save student and generate roll number
    public Students saveStudent(Students student) {
        // save student first
        Students savedStudent = studentRepository.save(student);

        // generate random roll number
        String rollNo = "EXAM" + new Random().nextInt(10000);

        RollNumber roll = new RollNumber();
        roll.setExamRollNo(rollNo);
        roll.setStudent(savedStudent);

        rollnumberRepository.save(roll);

        // set back reference
        savedStudent.setRollNumber(roll);

        return savedStudent;
    }

    public List<Students> getAllStudents() {
        return studentRepository.findAll();
    }
}