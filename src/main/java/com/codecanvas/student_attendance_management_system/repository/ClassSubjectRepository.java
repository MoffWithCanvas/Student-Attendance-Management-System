package com.codecanvas.student_attendance_management_system.repository;

import com.codecanvas.student_attendance_management_system.model.entity.ClassSubject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassSubjectRepository extends JpaRepository<ClassSubject, Long> {
    boolean existsBySchoolClassIdAndSubjectId(Long schoolClassId, Long subjectId);

    List<ClassSubject> findBySchoolClassIdAndWholeClassRequiredTrue(Long classId);
}
