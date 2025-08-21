package com.example.RestApi.FirstRESTAPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

@RestController
public class StudentController {

    public void saveStudentToJson(Student student) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(new File("student.json"), student);
    }

    @GetMapping("/student")
    public Student getStudent() throws IOException {
        Student obj = new Student("Nihal", 200117, "CSE");
        saveStudentToJson(obj);
        return obj;
    }

    @GetMapping("/student-file")
    public String getStudentFile() throws IOException {
        return new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("student.json")));
    }
}