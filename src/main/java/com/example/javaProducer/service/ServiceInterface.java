package com.example.javaProducer.service;

import java.util.List;

import com.example.javaProducer.entity.Student;

public interface ServiceInterface {
    
    Student createStudentTag(Student student);
    List<Student> getAllStudentTags();
    Student getSingleStudentInformation(long studentId);
    Student editSingleStudentInformation(long studentId, Student student);
    String deleteSingleStudentInformation(long studentId);
}


