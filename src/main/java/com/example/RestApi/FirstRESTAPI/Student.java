package com.example.RestApi.FirstRESTAPI;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Student {
    private String name;
    private int id;
    private String department;

    public Student()
    {

    }
    public Student(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }
    public String getName() { return name; }
    public int getId() { return id; }
    public String getDepartment() { return department; }
}