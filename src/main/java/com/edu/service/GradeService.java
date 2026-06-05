package com.edu.service;

import com.edu.model.Grade;
import com.edu.model.Submission;
import com.edu.repository.GradeRepository;
import com.edu.repository.SubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;
    private final SubmissionRepository submissionRepository;

    public GradeService(GradeRepository gradeRepository,
                        SubmissionRepository submissionRepository) {
        this.gradeRepository = gradeRepository;
        this.submissionRepository = submissionRepository;
    }

    public List<Grade> findByStudentId(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    public List<Grade> findByAssignmentId(Long assignmentId) {
        return gradeRepository.findByAssignmentId(assignmentId);
    }

    public List<Grade> findByGradedBy(Long gradedBy) {
        return gradeRepository.findByGradedBy(gradedBy);
    }

    public double getAverageScoreByStudent(Long studentId) {
        return gradeRepository.averageScoreByStudentId(studentId);
    }

    public double getAverageScoreByAssignment(Long assignmentId) {
        return gradeRepository.averageScoreByAssignmentId(assignmentId);
    }

    @Transactional
    public Grade gradeSubmission(Long submissionId, Integer score, String feedback, Long gradedBy, String gradedByName) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new IllegalArgumentException("提交记录不存在: " + submissionId));

        submission.setGraded(true);
        submissionRepository.save(submission);

        Grade grade = new Grade(
                submissionId,
                submission.getAssignmentId(),
                submission.getStudentId(),
                submission.getStudentName(),
                score,
                feedback,
                gradedBy,
                gradedByName
        );
        return gradeRepository.save(grade);
    }

    public Optional<Grade> findBySubmissionId(Long submissionId) {
        return gradeRepository.findAll().stream()
                .filter(g -> g.getSubmissionId().equals(submissionId))
                .findFirst();
    }
}
