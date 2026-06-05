package com.edu.repository;

import com.edu.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTeacherId(Long teacherId);

    List<Course> findByCategory(String category);

    List<Course> findByActiveTrue();

    List<Course> findByActiveTrueOrderByCreatedAtDesc();
}
