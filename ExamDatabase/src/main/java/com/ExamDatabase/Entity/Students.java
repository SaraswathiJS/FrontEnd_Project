package com.ExamDatabase.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Students {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;
    private String studentName;
    private String email;
    private String course;

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public RollNumber getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(RollNumber rollNumber) {
        this.rollNumber = rollNumber;
    }



  @OneToOne(mappedBy = "student",cascade = CascadeType.ALL)
  @JsonManagedReference
    private RollNumber rollNumber;

  //@OneToOne
    //
    //It defines a one-to-one relationship.
    //
    //Meaning: one student ↔ one roll number.
    //
    //Example:
    //
    //Student S1 → Roll No EXAM123
    //
    //Student S2 → Roll No EXAM456
}
