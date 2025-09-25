package edu.cit.fortaleza.dalechristian.campusequipmentloan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int StudentId;
    private int studentNo;
    private String name;
    private String email;

    public StudentEntity(int StudentId, int studentNo, String name, String email) {
        this.StudentId = StudentId;
        this.studentNo = studentNo;
        this.name = name;
        this.email = email;
    }

    public int getStudentId() {
        return StudentId;
    }

    public int getStudentNo() {
        return studentNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setStudentId(int StudentId) {
        this.StudentId = StudentId;
    }

    public void setstudentNo(int studentNo) {
        this.studentNo = studentNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}