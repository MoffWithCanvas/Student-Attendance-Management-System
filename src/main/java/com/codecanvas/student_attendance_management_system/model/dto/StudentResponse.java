package com.codecanvas.student_attendance_management_system.model.dto;

import com.codecanvas.student_attendance_management_system.model.entity.SchoolClass;
import com.codecanvas.student_attendance_management_system.model.entity.Student;
import com.codecanvas.student_attendance_management_system.repository.StudentRepository;

import java.time.LocalDate;

public record StudentResponse(
        Long id,
        UserDetailsResponse user,
        LocalDate enrollmentDate,
        String enrollmentNumber,
        SchoolClassDetailsResponse schoolClass
) {
    public static StudentResponse from(Student student){
        SchoolClass sc = student.getSchoolClass();
        return new StudentResponse(
                student.getId(),
                UserDetailsResponse.from(student.getUser()),
                student.getEnrollmentDate(),
                student.getEnrollmentNumber(),
                sc == null ? null : new SchoolClassDetailsResponse(sc.getId(), sc.getClassName(), sc.getFormLevel(), sc.getAcademicYear())
        );
    }
}
