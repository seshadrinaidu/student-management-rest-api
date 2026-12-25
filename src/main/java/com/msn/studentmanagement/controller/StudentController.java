package com.msn.studentmanagement.controller;

import com.msn.studentmanagement.entity.StudentEntity;
import com.msn.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    // CREATE - Add a new student
    // POST: http://localhost:8431/students
    @PostMapping
    StudentEntity createStudent(@RequestBody StudentEntity studentEntity) {
        return studentService.createStudent(studentEntity);
    }

    // READ - Retrieve all students
    // GET: http://localhost:8431/students/getAllStudents
    @GetMapping("/getAllStudents")
    List<StudentEntity> getAllStudents() {
        return studentService.getAllStudents();
    }

    // READ - Retrieve a student by ID
    // GET: http://localhost:8431/students/getStudentById/3
    @GetMapping("/getStudentById/{id}")
    StudentEntity getStudentById(@PathVariable("id") Long studentId) {
        return studentService.getStudentById(studentId);
    }

    // UPDATE - Update an existing student by ID
    // PUT: http://localhost:8431/students/updateById/3
    @PutMapping("/updateById/{id}")
    StudentEntity updateStudentById(
            @RequestBody StudentEntity studentEntity,
            @PathVariable("id") Long studentId) {
        return studentService.updateStudentById(studentEntity, studentId);
    }

    // DELETE - Delete an existing student by ID
    // DELETE: http://localhost:8431/students/deleteById/3
    @DeleteMapping("/deleteById/{id}")
    String deleteStudentById(@PathVariable("id") Long studentId) {
        studentService.deleteStudentById(studentId);
        return "Student Deleted Successfully";
    }
}