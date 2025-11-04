package com.aseuro.service;

import com.aseuro.entity.Course;
import com.aseuro.entity.Enrollment;
import com.aseuro.entity.Student;
import com.aseuro.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional
    public Enrollment enrollStudent(Student student, Course course, String grade, String status) {
        Enrollment enrollment = new Enrollment(student, course, LocalDate.now(), grade, status);
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> findByStudentId(Long studentId) {
        return enrollmentRepository.findByIdStudentId(studentId);
    }

    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollmentRepository.findByIdCourseId(courseId);
    }

    public List<Enrollment> findByStudentIdAndStatus(Long studentId, String status) {
        return enrollmentRepository.findByIdStudentIdAndStatus(studentId, status);
    }
}
