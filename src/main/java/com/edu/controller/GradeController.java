package com.edu.controller;

import com.edu.model.Grade;
import com.edu.model.Submission;
import com.edu.model.User;
import com.edu.service.GradeService;
import com.edu.service.AssignmentService;
import com.edu.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/grades")
public class GradeController {

    private final GradeService gradeService;
    private final AssignmentService assignmentService;
    private final UserRepository userRepository;

    public GradeController(GradeService gradeService,
                           AssignmentService assignmentService,
                           UserRepository userRepository) {
        this.gradeService = gradeService;
        this.assignmentService = assignmentService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        List<Submission> ungraded = assignmentService.getUngradedSubmissions();
        model.addAttribute("ungradedSubmissions", ungraded);
        return "grades/list";
    }

    @PostMapping("/submit")
    public String gradeSubmission(@RequestParam Long submissionId,
                                  @RequestParam Integer score,
                                  @RequestParam String feedback,
                                  @RequestParam Long gradedBy,
                                  RedirectAttributes redirectAttributes) {
        User grader = userRepository.findById(gradedBy)
                .orElseThrow(() -> new IllegalArgumentException("评分教师不存在"));
        try {
            gradeService.gradeSubmission(submissionId, score, feedback, gradedBy, grader.getName());
            redirectAttributes.addFlashAttribute("message", "评分成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/grades";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<User> teachers = userRepository.findByRole("TEACHER");
        List<User> students = userRepository.findByRole("STUDENT");

        List<Map<String, Object>> teacherStats = new ArrayList<>();
        for (User teacher : teachers) {
            List<Grade> grades = gradeService.findByGradedBy(teacher.getId());
            Map<String, Object> stat = new HashMap<>();
            stat.put("teacher", teacher);
            stat.put("gradeCount", grades.size());
            if (!grades.isEmpty()) {
                double avg = grades.stream().mapToInt(Grade::getScore).average().orElse(0);
                stat.put("avgScore", String.format("%.1f", avg));
            } else {
                stat.put("avgScore", "N/A");
            }
            teacherStats.add(stat);
        }

        List<Map<String, Object>> studentStats = new ArrayList<>();
        for (User student : students) {
            List<Grade> grades = gradeService.findByStudentId(student.getId());
            Map<String, Object> stat = new HashMap<>();
            stat.put("student", student);
            stat.put("gradeCount", grades.size());
            if (!grades.isEmpty()) {
                double avg = grades.stream().mapToInt(Grade::getScore).average().orElse(0);
                stat.put("avgScore", String.format("%.1f", avg));
            } else {
                stat.put("avgScore", "N/A");
            }
            studentStats.add(stat);
        }

        model.addAttribute("teacherStats", teacherStats);
        model.addAttribute("studentStats", studentStats);
        return "dashboard/overview";
    }
}
