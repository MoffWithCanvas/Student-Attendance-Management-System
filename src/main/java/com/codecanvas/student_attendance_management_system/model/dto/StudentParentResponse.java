package com.codecanvas.student_attendance_management_system.model.dto;

import com.codecanvas.student_attendance_management_system.model.entity.*;

public record StudentParentResponse(
        Long id,
        StudentSummary student,
        ParentSummary parent,
        Relation relation
) {
    public static StudentParentResponse from(StudentParent studentParent){
        Student s = studentParent.getStudent();
        Parent p = studentParent.getParent();
        User u = s.getUser();
        return new StudentParentResponse(
                studentParent.getId(),
                new StudentSummary(s.getId(), u.getFirstName(), u.getLastName()),
                new ParentSummary(p.getId(), p.getFirstName(), p.getLastName(), p.getPhoneNumber()),
                studentParent.getRelation()
        );
    }
}
