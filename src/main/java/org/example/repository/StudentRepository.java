package org.example.repository;

import org.example.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentRepository {
    Map<Integer, Student> userDb;
    public StudentRepository(){
        userDb = new HashMap<>();
    }

    public Student save(Student student){
        userDb.put(student.getId(),student);
        return student;
    }
    public Student findById(int id){
        return userDb.get(id);
    }
    public List<Student> findAll() {
        return new ArrayList<>(userDb.values());
    }
}
