package com.codecanvas.student_attendance_management_system.repository;

import com.codecanvas.student_attendance_management_system.model.entity.StudentSubject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;

public interface StudentSubjectRepository extends JpaRepository<StudentSubject, Long> {
    boolean existsByStudentIdAndClassSubjectId(Long studentId, Long classSubjectId);
    boolean existsByStudentIdAndClassSubjectSubjectId(Long studentId, Long subjectId);

    List<StudentSubject> findByStudentId(Long studentId);
    List<StudentSubject> findByClassSubjectId(Long classSubjectId);

    @Query("select ss.classSubject.id from StudentSubject ss where ss.student.id = :studentId")
    Set<Long> findClassSubjectIdsByStudentId(@Param("studentId") Long studentId);

    long countByStudentIdAndClassSubjectWholeClassRequiredFalse(Long studentId);
}
