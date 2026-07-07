package org.example.controller;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController (StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudentHandler(@RequestBody Student studntReq){
        return ResponseEntity.ok(studentService.createStudent(studntReq));
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") int id) {
        return studentService.getStudentById(id);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudentsHandler(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }
}
