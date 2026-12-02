package com.codecanvas.student_attendance_management_system.repository;

import com.codecanvas.student_attendance_management_system.model.entity.Parent;
import com.codecanvas.student_attendance_management_system.model.entity.Student;
import com.codecanvas.student_attendance_management_system.model.entity.StudentParent;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentParentRepository extends JpaRepository<StudentParent, Long> {
    boolean existsByStudentIdAndParentId(Long studentId, Long parentId);
    @EntityGraph(attributePaths = {"student.user","parent"})
    Optional<StudentParent> findByStudentId (Long id);

    @EntityGraph(attributePaths = {"student.user","parent"})
    Optional<StudentParent> findByParentId (Long id);
}
