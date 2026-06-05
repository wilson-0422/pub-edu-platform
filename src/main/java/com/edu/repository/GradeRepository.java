package com.edu.repository;

import com.edu.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

    List<Grade> findByStudentId(Long studentId);

    List<Grade> findByAssignmentId(Long assignmentId);

    List<Grade> findByGradedBy(Long gradedBy);

    double averageScoreByStudentId(Long studentId);

    double averageScoreByAssignmentId(Long assignmentId);
}
