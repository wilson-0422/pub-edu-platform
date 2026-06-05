package com.edu.service;

import com.edu.model.Enrollment;
import com.edu.model.Course;
import com.edu.model.User;
import com.edu.repository.EnrollmentRepository;
import com.edu.repository.CourseRepository;
import com.edu.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             CourseRepository courseRepository,
                             UserRepository userRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    public List<Enrollment> findByStudentId(Long studentId) {
        return enrollmentRepository.findByStudentIdAndActiveTrue(studentId);
    }

    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollmentRepository.findByCourseIdAndActiveTrue(courseId);
    }

    public Optional<Enrollment> findByStudentAndCourse(Long studentId, Long courseId) {
        return enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId);
    }

    @Transactional
    public Enrollment enroll(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("学生不存在: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("课程不存在: " + courseId));

        Optional<Enrollment> existing = enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId);
        if (existing.isPresent()) {
            Enrollment e = existing.get();
            if (e.getActive()) {
                throw new IllegalStateException("学生已选修该课程");
            }
            e.setActive(true);
            return enrollmentRepository.save(e);
        }

        long count = enrollmentRepository.countByCourseIdAndActiveTrue(courseId);
        if (count >= course.getMaxStudents()) {
            throw new IllegalStateException("课程已满，无法选修");
        }

        Enrollment enrollment = new Enrollment(studentId, student.getName(), courseId, course.getTitle());
        return enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void unenroll(Long studentId, Long courseId) {
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new IllegalArgumentException("未找到选课记录"));
        enrollment.setActive(false);
        enrollmentRepository.save(enrollment);
    }

    public long countByCourseId(Long courseId) {
        return enrollmentRepository.countByCourseIdAndActiveTrue(courseId);
    }
}
