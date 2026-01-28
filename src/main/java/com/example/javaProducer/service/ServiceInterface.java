package com.example.javaProducer.service;

import java.util.List;

import com.example.javaProducer.entity.Student;

public interface ServiceInterface {

    Student createStudentTag(Student student);

    List<Student> getAllStudentTags();

    Student getSingleStudentInformation(int studentId);

    Student editSingleStudentInformation(int studentId, Student student);

    String deleteSingleStudentInformation(int studentId);
}
