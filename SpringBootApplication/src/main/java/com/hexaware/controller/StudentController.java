package com.hexaware.controller;

import com.hexaware.entity.Student;
import com.hexaware.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/student")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService){
        super();
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> CreateUser(@RequestBody Student stud)
    {
        Student savedStudent = studentService.createUser(stud);

        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);

    }
    @GetMapping
    public ResponseEntity<List<Student> >getStudents(){
        List<Student> getStudent = studentService.getAllStudents();
          return new ResponseEntity<>(getStudent,HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") int studId){
        Student getStudentById = studentService.getStudentById(studId);
        return new ResponseEntity<>(getStudentById,HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable("id") int studId) {
        studentService.deleteStudent(studId);
        return new ResponseEntity<>("Student deleted successfully!", HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable("id") int studId,
                                                 @RequestBody Student stud) {
        Student updatedStudent = studentService.updateStudent(studId, stud);
        return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
    }





}
