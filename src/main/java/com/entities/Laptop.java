package com.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "laptop")
public class Laptop {

    @Id
    private int laptopID;
    private String laptopName;

    @ManyToMany
    private List<Students> student = new ArrayList<>();

    public int getLaptopID() {
        return laptopID;
    }

    public void setLaptopID(int laptopID) {
        this.laptopID = laptopID;
    }

    public String getLaptopName() {
        return laptopName;
    }

    public void setLaptopName(String laptopName) {
        this.laptopName = laptopName;
    }

    public List<Students> getStudent() {
        return student;
    }

    public void setStudent(List<Students> student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "laptopID=" + laptopID +
                ", laptopName='" + laptopName + '\'' +
                '}';
    }
}
