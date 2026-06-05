package com.edu.controller;

import com.edu.model.User;
import com.edu.model.Enrollment;
import com.edu.model.Submission;
import com.edu.model.Grade;
import com.edu.repository.UserRepository;
import com.edu.service.EnrollmentService;
import com.edu.service.AssignmentService;
import com.edu.service.GradeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final UserRepository userRepository;
    private final EnrollmentService enrollmentService;
    private final AssignmentService assignmentService;
    private final GradeService gradeService;

    public StudentController(UserRepository userRepository,
                             EnrollmentService enrollmentService,
                             AssignmentService assignmentService,
                             GradeService gradeService) {
        this.userRepository = userRepository;
        this.enrollmentService = enrollmentService;
        this.assignmentService = assignmentService;
        this.gradeService = gradeService;
    }

    @GetMapping
    public String list(Model model) {
        List<User> students = userRepository.findByRole("STUDENT");
        model.addAttribute("students", students);
        return "students/list";
    }

    @GetMapping("/{id}")
    public String profile(@PathVariable Long id, Model model) {
        User student = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("学生不存在: " + id));

        List<Enrollment> enrollments = enrollmentService.findByStudentId(id);
        List<Submission> submissions = assignmentService.getSubmissionsByStudent(id);
        List<Grade> grades = gradeService.findByStudentId(id);
        double avgScore = gradeService.getAverageScoreByStudent(id);

        model.addAttribute("student", student);
        model.addAttribute("enrollments", enrollments);
        model.addAttribute("submissions", submissions);
        model.addAttribute("grades", grades);
        model.addAttribute("avgScore", avgScore);
        return "students/profile";
    }
}
