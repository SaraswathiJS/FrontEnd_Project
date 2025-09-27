package com.ExamDatabase.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "roll_number")
public class RollNumber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rollId;   // 👉 Primary Key

    @Column(unique = true, nullable = false)
    private String examRollNo;

    @OneToOne
    @JoinColumn(name = "student_id", referencedColumnName = "studentId")
    @JsonBackReference
    private Students student;  // 👉 Foreign Key to student

    public Long getRollId() {
        return rollId;
    }

    public void setRollId(Long rollId) {
        this.rollId = rollId;
    }

    public String getExamRollNo() {
        return examRollNo;
    }

    public void setExamRollNo(String examRollNo) {
        this.examRollNo = examRollNo;
    }

    public Students getStudent() {
        return student;
    }

    public void setStudent(Students student) {
        this.student = student;
    }
}
