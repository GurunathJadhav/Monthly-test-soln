package com.aseuro.repository;

import com.aseuro.entity.Enrollment;
import com.aseuro.entity.EnrollmentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, EnrollmentId> {

    List<Enrollment> findByIdStudentId(Long studentId);

    List<Enrollment> findByIdCourseId(Long courseId);

    List<Enrollment> findByIdStudentIdAndStatus(Long studentId, String status);
}
