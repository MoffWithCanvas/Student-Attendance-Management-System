package com.codecanvas.student_attendance_management_system.model.dto;

import com.codecanvas.student_attendance_management_system.model.entity.SchoolClass;
import com.codecanvas.student_attendance_management_system.model.entity.Subject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record ClassSubjectRequest(
        @NotNull
        @Valid
        Long schoolClassId,

        @NotNull
        @Valid
        Long subjectId,

        @NotNull
        @Valid
        Boolean wholeClassRequired

) {
}
