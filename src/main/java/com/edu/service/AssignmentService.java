package com.edu.service;

import com.edu.model.Assignment;
import com.edu.model.Submission;
import com.edu.repository.AssignmentRepository;
import com.edu.repository.SubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;

    public AssignmentService(AssignmentRepository assignmentRepository,
                             SubmissionRepository submissionRepository) {
        this.assignmentRepository = assignmentRepository;
        this.submissionRepository = submissionRepository;
    }

    public List<Assignment> findAllActive() {
        return assignmentRepository.findByActiveTrueOrderByDueDateAsc();
    }

    public List<Assignment> findAll() {
        return assignmentRepository.findAll();
    }

    public Optional<Assignment> findById(Long id) {
        return assignmentRepository.findById(id);
    }

    public List<Assignment> findByCourseId(Long courseId) {
        return assignmentRepository.findByCourseIdAndActiveTrue(courseId);
    }

    @Transactional
    public Assignment save(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    @Transactional
    public Assignment update(Long id, Assignment updated) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("作业不存在: " + id));
        assignment.setTitle(updated.getTitle());
        assignment.setDescription(updated.getDescription());
        assignment.setMaxScore(updated.getMaxScore());
        assignment.setDueDate(updated.getDueDate());
        assignment.setActive(updated.getActive());
        return assignmentRepository.save(assignment);
    }

    @Transactional
    public void deleteById(Long id) {
        assignmentRepository.deleteById(id);
    }

    public List<Submission> getSubmissions(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    @Transactional
    public Submission submit(Submission submission) {
        Optional<Submission> existing = submissionRepository
                .findByAssignmentIdAndStudentIdAndGradedFalse(submission.getAssignmentId(), submission.getStudentId());
        if (existing.isPresent()) {
            Submission s = existing.get();
            s.setContent(submission.getContent());
            s.setSubmittedAt(java.time.LocalDateTime.now());
            return submissionRepository.save(s);
        }
        return submissionRepository.save(submission);
    }

    public List<Submission> getUngradedSubmissions() {
        return submissionRepository.findByGradedFalse();
    }

    public List<Submission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }
}
