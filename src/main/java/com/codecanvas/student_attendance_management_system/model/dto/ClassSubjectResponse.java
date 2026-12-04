package com.codecanvas.student_attendance_management_system.model.dto;

import com.codecanvas.student_attendance_management_system.model.entity.ClassSubject;
import com.codecanvas.student_attendance_management_system.model.entity.SchoolClass;
import com.codecanvas.student_attendance_management_system.model.entity.Subject;

public record ClassSubjectResponse(
        Long id,
        SchoolClassSummary classSummary,
        SubjectSummary subjectSummary,
        Boolean wholeClassRequired
) {
    public static ClassSubjectResponse from(ClassSubject classSubject){
        SchoolClass sc = classSubject.getSchoolClass();
        Subject subject = classSubject.getSubject();
        return new ClassSubjectResponse(
                classSubject.getId(),
                new SchoolClassSummary(sc.getId(), sc.getClassName(), sc.getAcademicYear()),
                new SubjectSummary(subject.getId(), subject.getSubjectCode(), subject.getSubjectName()),
                classSubject.isWholeClassRequired()
        );
    }
}
