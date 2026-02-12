package com.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "softwareCourses")
public class Courses {

    @Id
    private int cid;

    private String courseName;


    private FullName tutor;

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public FullName getTutor() {
        return tutor;
    }

    public void setTutor(FullName tutor) {
        this.tutor = tutor;
    }

    @Override
    public String toString() {
        return "Courses{" +
                "cid=" + cid +
                ", courseName='" + courseName + '\'' +
                ", tutor='" + tutor + '\'' +
                '}';
    }
}
