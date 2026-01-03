package com.ty.Collagemaagement.service;

import com.ty.Collagemaagement.entity.Student;
import com.ty.Collagemaagement.repository.Studentrepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final Studentrepository studentRepository;


    public StudentService(Studentrepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }


    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id).orElseThrow();
        existing.setStudentName(student.getStudentName());
        existing.setEmail(student.getEmail());
        existing.setDepartment(student.getDepartment());
        return studentRepository.save(existing);
    }


    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }


    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}

