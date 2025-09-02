package com.hexaware.service;

import com.hexaware.repository.StudentRepository;
import com.hexaware.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImplementation implements  StudentService{
    private StudentRepository studentRepo;

    public StudentServiceImplementation(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }
    @Override
    public Student createUser(Student stud) {
        return studentRepo.save(stud);
    }
    @Override

    public List<Student>getAllStudents(){
        return studentRepo.findAll();
    }


    @Override
    public Student getStudentById(int studId) {
        Optional<Student> studentId = studentRepo.findById(studId);
        return studentId.get();
    }

    @Override
    public void deleteStudent(int id) {
        studentRepo.deleteById(id);
    }

    @Override
    public Student updateStudent(int id, Student stud) {
        Student existingStudent = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));

        existingStudent.setStudentName(stud.getStudentName());
        existingStudent.setStudentAge(stud.getStudentAge());
        existingStudent.setDepartment(stud.getDepartment());

        return studentRepo.save(existingStudent);
    }







}