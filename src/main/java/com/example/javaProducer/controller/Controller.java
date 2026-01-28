package com.example.javaProducer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.javaProducer.entity.Student;
import com.example.javaProducer.service.ServiceInterface;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController
@RequestMapping("studentportal/v1/student")
public class Controller {
    
    @Autowired
    private ServiceInterface serviceInterface;

    @PostMapping
    public Student createStudentTag(@RequestBody Student student){
        return serviceInterface.createStudentTag(student);
    }

    @GetMapping
    public List<Student> getAllStudentTags(){
        return serviceInterface.getAllStudentTags();
    }

    @GetMapping("/{studentId}")
    public Student getSingleStudentInformation(@PathVariable("studentId") int studentId){
        // System.out.println(studentId);
        return serviceInterface.getSingleStudentInformation(studentId);
    }

    @PutMapping("{studentId}")
    public Student editSingleStudentInformation(@PathVariable("studentId") int studentId, @RequestBody Student student){
        return serviceInterface.editSingleStudentInformation(studentId, student);
    }

    @DeleteMapping("{studentId}")
        public String deleteSingleStudentInformation(@PathVariable("studentId") int studentId){
            return serviceInterface.deleteSingleStudentInformation(studentId);
    }
}
