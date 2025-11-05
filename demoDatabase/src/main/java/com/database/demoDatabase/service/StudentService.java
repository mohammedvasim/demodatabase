package com.database.demoDatabase.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.database.demoDatabase.exception.ResourceNotFoundException;
import com.database.demoDatabase.model.Student;
import com.database.demoDatabase.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;
    
    public StudentService(StudentRepository repo){
        this.repo=repo;
    }


    //create
    public Student addStudent(Student student){
        return repo.save(student);
    }

    //ReadALL
    public List<Student> getAllStudent(){
        return repo.findAll();
    }

    //Read by ID
    public Student getStudentById(Long id){
        return repo.findById(id)
                    .orElseThrow(()->new ResourceNotFoundException("Studnet not found with id "+ id));
    }

    //update
    public Student updaStudent(Long id,Student updated){
        Student existing=getStudentById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        return repo.save(existing);
    }

    //Delete
    public void deleteStudent(Long id){
        Student existing=getStudentById(id);
        repo.delete(existing);
    }

}
