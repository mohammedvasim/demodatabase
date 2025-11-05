package com.database.demoDatabase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.database.demoDatabase.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{

    
}
