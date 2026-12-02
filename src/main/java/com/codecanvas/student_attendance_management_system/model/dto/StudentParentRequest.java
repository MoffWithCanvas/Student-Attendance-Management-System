package com.codecanvas.student_attendance_management_system.model.dto;

import com.codecanvas.student_attendance_management_system.model.entity.Relation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record StudentParentRequest(
        @NotNull(message = "Relation id required")
        Relation relation
) {
}
