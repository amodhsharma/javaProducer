package com.example.javaProducer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.javaProducer.entity.Student;
import com.example.javaProducer.repository.StudentRepository;

@Service
public class StudentServiceImpl implements ServiceInterface {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student createStudentTag(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudentTags() {
        return studentRepository.findAll();
    }

    @Override
    public Student getSingleStudentInformation(long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        return student.orElse(null);
    }

    @Override
    public Student editSingleStudentInformation(long studentId, Student student) {
        Optional<Student> existingStudentOptional = studentRepository.findById(studentId);
        if (existingStudentOptional.isPresent()) {
            Student existingStudent = existingStudentOptional.get();
            existingStudent.setStudentName(student.getStudentName());
            existingStudent.setStudentAge(student.getStudentAge());
            existingStudent.setFatherName(student.getFatherName());
            return studentRepository.save(existingStudent);
        }
        return null;
    }

    @Override
    public String deleteSingleStudentInformation(long studentId) {
        if (studentRepository.existsById(studentId)) {
            studentRepository.deleteById(studentId);
            return "Deleted student with ID: " + studentId;
        }
        return "Student with ID " + studentId + " not found.";
    }
}
