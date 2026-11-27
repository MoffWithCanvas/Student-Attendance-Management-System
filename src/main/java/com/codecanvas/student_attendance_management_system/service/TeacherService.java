package com.codecanvas.student_attendance_management_system.service;

import com.codecanvas.student_attendance_management_system.model.dto.RegisterTeacherRequest;
import com.codecanvas.student_attendance_management_system.model.dto.TeacherResponse;
import com.codecanvas.student_attendance_management_system.model.entity.Role;
import com.codecanvas.student_attendance_management_system.model.entity.Subject;
import com.codecanvas.student_attendance_management_system.model.entity.Teacher;
import com.codecanvas.student_attendance_management_system.model.entity.User;
import com.codecanvas.student_attendance_management_system.repository.SubjectRepository;
import com.codecanvas.student_attendance_management_system.repository.TeacherRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final UserService userService;

    public TeacherService(TeacherRepository teacherRepository, SubjectRepository subjectRepository, UserService userService) {
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
        this.userService = userService;
    }

    @Transactional
    public TeacherResponse registerTeacher(RegisterTeacherRequest request){
        //check if teacher already exists
        String registrationNum = request.registrationNumber();
        if (teacherRepository.existByRegistrationNumber(registrationNum)){
            throw new IllegalStateException("Teacher already exists");
        }

        User user = userService.createUser(request.user(), Role.TEACHER);
        Subject subject = subjectRepository.findById(request.subjectId())
                .orElseThrow(() -> new EntityNotFoundException("Subject not found"));
        Teacher teacher = Teacher.createTeacher(
                user,
                request.department(),
                registrationNum,
                subject);

        return TeacherResponse.from(teacherRepository.save(teacher));
    }
}
