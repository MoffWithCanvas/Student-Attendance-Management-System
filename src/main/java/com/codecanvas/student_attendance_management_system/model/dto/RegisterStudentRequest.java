package com.codecanvas.student_attendance_management_system.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RegisterStudentRequest(
        @NotNull
        @Valid
        UserDetailsRequest user,

        @NotNull(message = "enrollment date is required")
        @FutureOrPresent(message = "enrollment date cannot be in the past")
        @Valid
        LocalDate enrollmentDate,

        @NotBlank(message = "enrollment number is required")
        @Valid
        String enrollmentNumber,

        @NotNull (message = "school class required")
        @Valid
        Long SchoolClassId
) {
}
