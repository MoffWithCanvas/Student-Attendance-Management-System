package com.codecanvas.student_attendance_management_system.model.dto;

public record StudentSubjectRequest(
        /*
            ids are in the URL hence an empty request DTO and enrollment date is
            handled by the service via LocalDate.now()
         */
) {
}
