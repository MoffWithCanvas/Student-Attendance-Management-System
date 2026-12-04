package com.codecanvas.student_attendance_management_system.service;

import com.codecanvas.student_attendance_management_system.Exceptions.BusinessRuleException;
import com.codecanvas.student_attendance_management_system.Exceptions.DuplicateResourceException;
import com.codecanvas.student_attendance_management_system.model.dto.StudentSubjectRequest;
import com.codecanvas.student_attendance_management_system.model.dto.StudentSubjectResponse;
import com.codecanvas.student_attendance_management_system.model.entity.*;
import com.codecanvas.student_attendance_management_system.repository.ClassSubjectRepository;
import com.codecanvas.student_attendance_management_system.repository.StudentRepository;
import com.codecanvas.student_attendance_management_system.repository.StudentSubjectRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentSubjectService {
    private final StudentRepository studentRepository;
    private final StudentSubjectRepository studentSubjectRepository;
    private final ClassSubjectRepository classSubjectRepository;

    public StudentSubjectService(StudentRepository studentRepository, StudentSubjectRepository studentSubjectRepository, ClassSubjectRepository classSubjectRepository) {
        this.studentRepository = studentRepository;
        this.studentSubjectRepository = studentSubjectRepository;
        this.classSubjectRepository = classSubjectRepository;
    }

    /*
        This method is responsible for auto-enrolling students
        to compulsory subjects upon registration
     */
    @Transactional
    List<StudentSubject> assignCompulsorySubject(Student student){
        //get the student's class id
        Long classId = student.getSchoolClass().getId();

        //load the class's compulsory subjects
        List<ClassSubject> compulsorySubjects = classSubjectRepository
                .findBySchoolClassIdAndWholeClassRequiredTrue(classId);

        //load the IDs the student is already enrolled in
        Set<Long> alreadyEnrolled = studentSubjectRepository
                .findClassSubjectIdsByStudentId(student.getId());

        LocalDate today = LocalDate.now();

        //for each subject not enrolled, build
        List<StudentSubject> toSave = compulsorySubjects.stream()
                .filter(cs -> !alreadyEnrolled.contains(cs.getId()))
                .map(cs -> StudentSubject.createStudentSubject(student, cs, today))
                .toList();
        return studentSubjectRepository.saveAll(toSave);
    }

    @Transactional
    public StudentSubjectResponse enrollOptional(Long studentId, Long classSubjectId){
        //load the student and class subject
        Student student = studentRepository.findById(studentId)
                .orElseThrow(()-> new EntityNotFoundException("Student not found"));
        ClassSubject cs = classSubjectRepository.findById(classSubjectId)
                .orElseThrow(()-> new EntityNotFoundException("Class subject not found"));

        // must be an optional subject
        if (cs.isWholeClassRequired()){
            throw new BusinessRuleException("Compulsory subjects are assigned automatically");
        }

        // student must belong to the subject's combined group e.g. 4JPU
        SchoolClass studentClass = student.getSchoolClass();
        SchoolClass subjectClass = cs.getSchoolClass();
        boolean sameGroup = studentClass.getFormLevel().equals(subjectClass.getFormLevel())
                && studentClass.getAcademicYear().equals(subjectClass.getAcademicYear());
        if (!sameGroup){
            throw new BusinessRuleException("Student is not in this subject's group");
        }

        //check for duplicates
        if (studentSubjectRepository.existsByStudentIdAndClassSubjectId(studentId,classSubjectId)){
            throw new DuplicateResourceException("Student already enrolled in this subject");
        }

        //check if a student already takes the same Subject through a different ClassSubject
        if (studentSubjectRepository.existsByStudentIdAndClassSubjectSubjectId(studentId, cs.getSubject().getId())){
            throw new BusinessRuleException("Student already takes this subject");
        }

        //only 1 optional subject per student
        if (studentSubjectRepository
                .countByStudentIdAndClassSubjectWholeClassRequiredFalse(studentId) >= 1){
            throw new BusinessRuleException("Student has already chosen an optional subject");
        }

        StudentSubject enrollment = StudentSubject.createStudentSubject(
                student,
                cs,
                LocalDate.now());
        return StudentSubjectResponse.from(studentSubjectRepository.save(enrollment));
    }
}
