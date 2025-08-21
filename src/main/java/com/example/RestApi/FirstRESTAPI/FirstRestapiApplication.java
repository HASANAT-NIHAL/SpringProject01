package com.example.RestApi.FirstRESTAPI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;

@SpringBootApplication
public class FirstRestapiApplication implements CommandLineRunner{
//    @Autowired

    public static void main(String[] args)
    {
        SpringApplication.run(FirstRestapiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Student obj= new Student("Nihal",200117,"CSE");
        System.out.println(obj.getName());
        System.out.println(obj.getDepartment());
        System.out.println(obj.getId());
    }
}
