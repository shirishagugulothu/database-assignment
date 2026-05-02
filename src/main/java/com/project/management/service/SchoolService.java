package com.project.management.service;

import com.project.management.entity.Student;
import com.project.management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SchoolService {
    
    @Autowired
    private StudentRepository studentRepo;

    public void saveStudent(Student s) {
        studentRepo.save(s);
    }

    public List<Student> getAll() {
        return studentRepo.findAllStudentsWithCourse();
    }

    public Student getById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }
}