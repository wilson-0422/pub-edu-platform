package com.edu.service;

import com.edu.model.Course;
import com.edu.model.Enrollment;
import com.edu.model.Assignment;
import com.edu.repository.CourseRepository;
import com.edu.repository.EnrollmentRepository;
import com.edu.repository.AssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final AssignmentRepository assignmentRepository;

    public CourseService(CourseRepository courseRepository,
                         EnrollmentRepository enrollmentRepository,
                         AssignmentRepository assignmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.assignmentRepository = assignmentRepository;
    }

    public List<Course> findAllActive() {
        return courseRepository.findByActiveTrueOrderByCreatedAtDesc();
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    public List<Course> findByTeacherId(Long teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }

    public List<Course> findByCategory(String category) {
        return courseRepository.findByCategory(category);
    }

    @Transactional
    public Course save(Course course) {
        return courseRepository.save(course);
    }

    @Transactional
    public Course update(Long id, Course updated) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("课程不存在: " + id));
        course.setTitle(updated.getTitle());
        course.setDescription(updated.getDescription());
        course.setCategory(updated.getCategory());
        course.setMaxStudents(updated.getMaxStudents());
        course.setActive(updated.getActive());
        return courseRepository.save(course);
    }

    @Transactional
    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }

    public List<Enrollment> getEnrollments(Long courseId) {
        return enrollmentRepository.findByCourseIdAndActiveTrue(courseId);
    }

    public long getEnrollmentCount(Long courseId) {
        return enrollmentRepository.countByCourseIdAndActiveTrue(courseId);
    }

    public List<Assignment> getAssignments(Long courseId) {
        return assignmentRepository.findByCourseIdAndActiveTrue(courseId);
    }
}
