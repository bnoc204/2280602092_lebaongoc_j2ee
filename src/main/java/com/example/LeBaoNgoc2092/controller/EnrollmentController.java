package com.example.LeBaoNgoc2092.controller;

import com.example.LeBaoNgoc2092.entity.Course;
import com.example.LeBaoNgoc2092.entity.Enrollment;
import com.example.LeBaoNgoc2092.entity.Student;
import com.example.LeBaoNgoc2092.repository.CourseRepository;
import com.example.LeBaoNgoc2092.repository.EnrollmentRepository;
import com.example.LeBaoNgoc2092.repository.StudentRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/enroll")
public class EnrollmentController {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentController(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping("/my")
    public String myEnrollments(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Student student = studentRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        List<Enrollment> enrollments = enrollmentRepository.findByStudent(student);
        model.addAttribute("enrollments", enrollments);
        return "enrollments";
    }

    @GetMapping("/{courseId}")
    public String enroll(@PathVariable Long courseId, @AuthenticationPrincipal UserDetails userDetails, Model model) {
        Student student = studentRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        boolean already = enrollmentRepository.findByStudentIdAndCourseId(student.getStudentId(), courseId).isPresent();
        if (!already) {
            Enrollment enrollment = Enrollment.builder().student(student).course(course).build();
            enrollmentRepository.save(enrollment);
        }
        return "redirect:/enroll/my";
    }
}
