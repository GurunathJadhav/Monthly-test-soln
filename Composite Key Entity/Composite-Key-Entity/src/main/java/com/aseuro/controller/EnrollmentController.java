package com.aseuro.controller;

import com.aseuro.entity.Enrollment;
import com.aseuro.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping("/student/{studentId}")
    public List<Enrollment> getByStudentId(@PathVariable Long studentId) {
        return service.findByStudentId(studentId);
    }

    @GetMapping("/course/{courseId}")
    public List<Enrollment> getByCourseId(@PathVariable Long courseId) {
        return service.findByCourseId(courseId);
    }

    @GetMapping("/student/{studentId}/status/{status}")
    public List<Enrollment> getByStudentIdAndStatus(@PathVariable Long studentId, @PathVariable String status) {
        return service.findByStudentIdAndStatus(studentId, status);
    }
}
