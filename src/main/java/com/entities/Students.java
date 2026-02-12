package com.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="student")
public class Students {

    @Id
    private int rollNumber;
    private String studentName;

    private int marks;
    @ManyToMany(mappedBy = "student")
    private List<Laptop> laptop = new ArrayList<>();

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public List<Laptop> getLaptop() {
        return laptop;
    }

    public void setLaptop(List <Laptop> laptop) {
        this.laptop = laptop;
    }

    @Override
    public String toString() {
        return "Students{" +
                "rollNumber=" + rollNumber +
                ", studentName='" + studentName + '\'' +
                ", marks=" + marks +
                '}';
    }
}
