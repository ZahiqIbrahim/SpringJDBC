package com.example.SpringJDBCDemo.service;

import com.example.SpringJDBCDemo.model.Student;
import com.example.SpringJDBCDemo.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepo repo;

    public void addStudent(Student s){
        repo.save(s);
    }


    public StudentRepo getRepo() {
        return repo;
    }

    @Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }

    public List<Student> getStudent() {
        return repo.findAll();
    }
}
