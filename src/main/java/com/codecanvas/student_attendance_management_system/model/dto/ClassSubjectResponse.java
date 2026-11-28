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
                sc == null ? null: new SchoolClassSummary(sc.getId(), sc.getClassName(), sc.getAcademicYear()),
                subject == null ? null: new SubjectSummary(subject.getId(), subject.getSubjectCode(), subject.getSubjectName()),
                classSubject.getWholeClassRequired()
        );
    }
}
