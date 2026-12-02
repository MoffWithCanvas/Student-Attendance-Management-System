package com.codecanvas.student_attendance_management_system.model.dto;

import java.time.LocalDate;

public record SchoolClassSummary(
        Long id,
        String className,
        String academicYear
) {
}
