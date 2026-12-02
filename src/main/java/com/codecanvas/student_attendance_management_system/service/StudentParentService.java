package com.codecanvas.student_attendance_management_system.service;

import com.codecanvas.student_attendance_management_system.model.dto.StudentParentRequest;
import com.codecanvas.student_attendance_management_system.model.dto.StudentParentResponse;
import com.codecanvas.student_attendance_management_system.model.dto.StudentResponse;
import com.codecanvas.student_attendance_management_system.model.entity.Parent;
import com.codecanvas.student_attendance_management_system.model.entity.Student;
import com.codecanvas.student_attendance_management_system.model.entity.StudentParent;
import com.codecanvas.student_attendance_management_system.repository.ParentRepository;
import com.codecanvas.student_attendance_management_system.repository.StudentParentRepository;
import com.codecanvas.student_attendance_management_system.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentParentService {
    private final StudentParentRepository studentParentRepository;
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;

    public StudentParentService(StudentParentRepository studentParentRepository, StudentRepository studentRepository, ParentRepository parentRepository) {
        this.studentParentRepository = studentParentRepository;
        this.studentRepository = studentRepository;
        this.parentRepository = parentRepository;
    }

    @Transactional
    public StudentParentResponse addStudentParent(Long studentId, Long parentId, StudentParentRequest request){
        //load the student and parent
        Student student = studentRepository.findById(studentId)
                .orElseThrow(()-> new EntityNotFoundException("Student not found"));
        Parent parent = parentRepository.findById(parentId)
                .orElseThrow(()-> new EntityNotFoundException("Parent not found"));

        //check if parent is already linked
        if (studentParentRepository.existsByStudentIdAndParentId(studentId,parentId)){
            throw new IllegalArgumentException("Parent already linked to this student");
        }

        StudentParent link = StudentParent.createStudentParent(student, parent, request.relation());
        return StudentParentResponse.from(studentParentRepository.save(link));
    }
}
