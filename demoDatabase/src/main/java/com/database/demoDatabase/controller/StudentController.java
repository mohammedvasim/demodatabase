package com.database.demoDatabase.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.database.demoDatabase.model.Student;
import com.database.demoDatabase.service.StudentService;


@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins="*") //for frontend access
public class StudentController {
    
    private final StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }

    //create 
    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return service.addStudent(student);
    }

    //Read All
    @GetMapping
    public List<Student> getAllStudents(){
        return service.getAllStudent();
    }

    //Read By Id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return service.getStudentById(id);
    }

    //update
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,@RequestBody Student updated){
        return service.updaStudent(id, updated);
    }

    //Delete
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){
        service.deleteStudent(id);
        return "Student with id "+ id +" deleted successfully";
    }

}
