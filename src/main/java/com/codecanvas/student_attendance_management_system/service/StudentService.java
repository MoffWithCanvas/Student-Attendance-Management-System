package com.codecanvas.student_attendance_management_system.service;

import com.codecanvas.student_attendance_management_system.model.dto.RegisterStudentRequest;
import com.codecanvas.student_attendance_management_system.model.dto.StudentResponse;
import com.codecanvas.student_attendance_management_system.model.entity.Role;
import com.codecanvas.student_attendance_management_system.model.entity.SchoolClass;
import com.codecanvas.student_attendance_management_system.model.entity.Student;
import com.codecanvas.student_attendance_management_system.model.entity.User;
import com.codecanvas.student_attendance_management_system.repository.SchoolClassRepository;
import com.codecanvas.student_attendance_management_system.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final UserService userService;
    private final SchoolClassRepository schoolClassRepository;
    private final StudentSubjectService studentSubjectService;

    public StudentService(StudentRepository studentRepository, UserService userService, SchoolClassRepository schoolClassRepository, StudentSubjectService studentSubjectService) {
        this.studentRepository = studentRepository;
        this.userService = userService;
        this.schoolClassRepository = schoolClassRepository;
        this.studentSubjectService = studentSubjectService;
    }

    @Transactional
    public StudentResponse registerStudent(RegisterStudentRequest studentRequest){
        //check if a student already exists
        String enrollmentNum = studentRequest.enrollmentNumber();
        if (studentRepository.existsByEnrollmentNumber(enrollmentNum)){
            throw new IllegalStateException("Student already exists");
        }

        User user = userService.createUser(studentRequest.user(), Role.STUDENT);
        SchoolClass sc = schoolClassRepository.findById(studentRequest.SchoolClassId())
                .orElseThrow(()-> new EntityNotFoundException("School class not found"));
        Student student = Student.createStudent(
                user,
                studentRequest.enrollmentDate(),
                enrollmentNum,
                sc
        );
        Student saved = studentRepository.save(student);
        studentSubjectService.assignCompulsorySubject(saved);
        return StudentResponse.from(saved);
    }

}
