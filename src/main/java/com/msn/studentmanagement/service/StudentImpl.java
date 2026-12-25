package com.msn.studentmanagement.service;


import com.msn.studentmanagement.entity.StudentEntity;
import com.msn.studentmanagement.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentImpl implements StudentService{

    @Autowired
    StudentRepo studentRepo;
    @Override
    public StudentEntity createStudent(StudentEntity studentEntity) {
        return studentRepo.save(studentEntity);
    }

    @Override
    public List<StudentEntity> getAllStudents() {
        return studentRepo.findAll();
    }

    @Override
    public StudentEntity getStudentById(Long studentId) {
        return studentRepo.findById(studentId).get();
    }

    @Override
    public StudentEntity updateStudentById(
            StudentEntity studentEntity, Long studentId) {

        StudentEntity existingStudent = studentRepo
                .findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student Not Found"));

        existingStudent.setStudentName(studentEntity.getStudentName());
        existingStudent.setRollNumber(studentEntity.getRollNumber());
        existingStudent.setClassName(studentEntity.getClassName());
        existingStudent.setGender(studentEntity.getGender());
        existingStudent.setSection(studentEntity.getSection());

        return studentRepo.save(existingStudent);
    }


    @Override
    public void deleteStudentById(Long studentId) {
         studentRepo.deleteById(studentId);
    }
}
