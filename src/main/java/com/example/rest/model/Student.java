package com.example.rest.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "student")
public class Student {
    private int id;
    private String name;
    private String course;

    public Student() {
    }

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    @XmlElement
    public int getId() {
        return id;
    }
    public void setId(int id) { this.id = id; }

    @XmlElement
    public String getName() {
        return name;
    }
    public void setName(String name) { this.name = name; }

    @XmlElement
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) { this.course = course; }
}
