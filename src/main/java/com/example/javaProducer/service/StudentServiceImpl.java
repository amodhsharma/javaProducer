package com.example.javaProducer.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.javaProducer.entity.Student;
import com.example.javaProducer.repository.StudentRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class StudentServiceImpl implements ServiceInterface {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student createStudentTag(Student student) {
        return studentRepository.save(student);
    }

    //the name here is the instance name ( here TryFetchingAgain). it needs to match exactly in the application.properties and impl file.
    @Override
    @Retry(name = "TryFetchingAgain", fallbackMethod = "fallback")
    @CircuitBreaker(name = "TryFetchingAgain", fallbackMethod = "fallback")
    public List<Student> getAllStudentTags() {
        List<Student> AllTheStudents = studentRepository.findAll();

        if (AllTheStudents.size() > 1) {
            throw new RuntimeException();
        }
        return AllTheStudents;
    }

    public List<Student> fallback(Throwable ees) {
        Student s1 = new Student();
        s1.setStudentName("Dummy");
        s1.setStudentId(100);
        s1.setStudentAge(100);
        s1.setFatherName("dummy");

        List<Student> finalList = new ArrayList<Student>();
        finalList.add(s1);
        return finalList;
    }

    @Override
    public Student getSingleStudentInformation(int studentId) {
        System.out.println(studentId);
        Optional<Student> student = studentRepository.findById(studentId);
        return student.get();
    }

    @Override
    public Student editSingleStudentInformation(int studentId, Student student) {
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
    public String deleteSingleStudentInformation(int studentId) {
        if (studentRepository.existsById(studentId)) {
            studentRepository.deleteById(studentId);
            return "Deleted student with ID: " + studentId;
        }
        return "Student with ID " + studentId + " not found.";
    }
}
