package com.codecanvas.student_attendance_management_system.model.dto;

import com.codecanvas.student_attendance_management_system.model.entity.*;

import java.time.LocalDate;

public record StudentSubjectResponse(
        Long id,
        StudentSummary student,
        ClassSubjectSummary classSubject,
        LocalDate enrollmentDate
) {
    public static StudentSubjectResponse from(StudentSubject studentSubject){
        Student s = studentSubject.getStudent();
        ClassSubject cs = studentSubject.getClassSubject();
        User u = s.getUser();
        SchoolClass sc = cs.getSchoolClass();
        Subject sub = cs.getSubject();
        return new StudentSubjectResponse(
                studentSubject.getId(),
                new StudentSummary(s.getId(), u.getFirstName(), u.getLastName()),
                new ClassSubjectSummary(
                        cs.getId(),
                        sc.getClassName(),
                        sub.getSubjectCode(),
                        sub.getSubjectName()),
                studentSubject.getEnrollmentDate()
        );
    }
}
