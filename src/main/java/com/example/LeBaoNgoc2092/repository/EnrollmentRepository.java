package com.example.LeBaoNgoc2092.repository;

import com.example.LeBaoNgoc2092.entity.Enrollment;
import com.example.LeBaoNgoc2092.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
    
    @Query("SELECT e FROM Enrollment e WHERE e.student.studentId = :studentId AND e.course.id = :courseId")
    Optional<Enrollment> findByStudentIdAndCourseId(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
}
