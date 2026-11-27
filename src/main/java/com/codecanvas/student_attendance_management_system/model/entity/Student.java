package com.codecanvas.student_attendance_management_system.model.entity;

import jakarta.persistence.*;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

@Entity
@Table(name = "students")
public class Student{
    @Id
    @Column(name = "student_id")
    private Long id;  //same value as users.id

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "student_id")
    private User user;

    @Column(nullable = false)
    private LocalDate enrollmentDate;

    @Column(unique = true, nullable = false)
    private String enrollmentNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "school_class_id", nullable = false)
    private SchoolClass schoolClass;

    protected Student() {
    }

    private Student(User user, LocalDate enrollmentDate, String enrollmentNumber, SchoolClass schoolClass) {
        this.user = user;
        this.enrollmentDate = enrollmentDate;
        // Automatically assigns the generated number when Student is created
        this.enrollmentNumber = generateEnrollmentNumber();
        this.schoolClass = schoolClass;
    }

    public Long getId() {
        return id;
    }
    public User getUser() {
        return user;
    }
    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
    public String getEnrollmentNumber() {
        return enrollmentNumber;
    }
    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public static String generateEnrollmentNumber(){
        int currentYear = Year.now().getValue();
        Random random = new Random();

        //generate a 5 digit random number
        int randomSuffix = 10_000 + random.nextInt(90_000);
        return currentYear + "_" + randomSuffix;
    }

    public static Student createStudent(User user, LocalDate enrollmentDate, String enrollmentNumber, SchoolClass schoolClass){
        //Validation checks for data entry
        if (user == null){
            throw new IllegalArgumentException("user details required");
        }
        if (user.getRole() != Role.STUDENT){
            throw new IllegalArgumentException("User must have STUDENT role");
        }
        if (schoolClass == null){
            throw new IllegalArgumentException("School class required");
        }
        return new Student(user, enrollmentDate, enrollmentNumber,schoolClass);
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Student student = (Student) o;
        return getId() != null && Objects.equals(getId(), student.getId());
    }
    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "id = " + id + ", " +
                "enrollmentDate = " + enrollmentDate + ")";
    }
}
