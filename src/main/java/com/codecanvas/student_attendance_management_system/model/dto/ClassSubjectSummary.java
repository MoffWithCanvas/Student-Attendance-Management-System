package com.codecanvas.student_attendance_management_system.model.dto;

public record ClassSubjectSummary(
        Long id,
        String className,
        String subjectCode,
        String subjectName
) {
}
