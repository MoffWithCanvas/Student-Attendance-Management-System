package com.codecanvas.student_attendance_management_system.service;

import com.codecanvas.student_attendance_management_system.model.dto.ClassSubjectRequest;
import com.codecanvas.student_attendance_management_system.model.dto.ClassSubjectResponse;
import com.codecanvas.student_attendance_management_system.model.entity.ClassSubject;
import com.codecanvas.student_attendance_management_system.model.entity.SchoolClass;
import com.codecanvas.student_attendance_management_system.model.entity.Subject;
import com.codecanvas.student_attendance_management_system.repository.ClassSubjectRepository;
import com.codecanvas.student_attendance_management_system.repository.SchoolClassRepository;
import com.codecanvas.student_attendance_management_system.repository.SubjectRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ClassSubjectService {
 private final ClassSubjectRepository classSubjectRepository;
 private final SchoolClassRepository schoolClassRepository;
 private final SubjectRepository subjectRepository;

    public ClassSubjectService(ClassSubjectRepository classSubjectRepository, SchoolClassRepository schoolClassRepository, SubjectRepository subjectRepository) {
        this.classSubjectRepository = classSubjectRepository;
        this.schoolClassRepository = schoolClassRepository;
        this.subjectRepository = subjectRepository;
    }

    @Transactional
    public ClassSubjectResponse addClassSubject(ClassSubjectRequest request){
        SchoolClass schoolClass = schoolClassRepository.findById(request.schoolClassId())
                .orElseThrow(()-> new EntityNotFoundException("Class not found"));

        Subject subject = subjectRepository.findById(request.subjectId())
                .orElseThrow(()-> new EntityNotFoundException("Subject not found"));
        //check if a class subjects exists
        if (classSubjectRepository.existsBySchoolClassIdAndSubjectId(request.schoolClassId(),request.subjectId())){
            throw new IllegalArgumentException("Class subject already exists");
        }
        ClassSubject classSubject = ClassSubject.createClassSubject(
                schoolClass,
                subject,
                request.wholeClassRequired()
        );
        return ClassSubjectResponse.from(classSubjectRepository.save(classSubject));
    }
}
