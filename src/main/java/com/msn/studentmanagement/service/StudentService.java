package com.msn.studentmanagement.service;

import com.msn.studentmanagement.entity.StudentEntity;

import java.util.List;

public interface StudentService {
    StudentEntity createStudent(StudentEntity studentEntity);
    List<StudentEntity> getAllStudents();
    StudentEntity getStudentById(Long studentId);
    StudentEntity updateStudentById(StudentEntity studentEntity, Long studentId);
    void deleteStudentById(Long studentId);
}
