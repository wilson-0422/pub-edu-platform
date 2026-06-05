package com.edu.controller;

import com.edu.model.Assignment;
import com.edu.model.Submission;
import com.edu.model.Course;
import com.edu.model.User;
import com.edu.service.AssignmentService;
import com.edu.service.CourseService;
import com.edu.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final CourseService courseService;
    private final UserRepository userRepository;

    public AssignmentController(AssignmentService assignmentService,
                                CourseService courseService,
                                UserRepository userRepository) {
        this.assignmentService = assignmentService;
        this.courseService = courseService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        List<Assignment> assignments = assignmentService.findAllActive();
        model.addAttribute("assignments", assignments);
        return "assignments/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("作业不存在: " + id));
        List<Submission> submissions = assignmentService.getSubmissions(id);
        List<User> students = userRepository.findByRole("STUDENT");

        model.addAttribute("assignment", assignment);
        model.addAttribute("submissions", submissions);
        model.addAttribute("students", students);
        return "assignments/detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        List<Course> courses = courseService.findAllActive();
        model.addAttribute("assignment", new Assignment());
        model.addAttribute("courses", courses);
        return "assignments/create";
    }

    @PostMapping("/create")
    public String create(@Valid Assignment assignment, BindingResult result,
                         @RequestParam Long courseId, Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.findAllActive());
            return "assignments/create";
        }
        Course course = courseService.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("课程不存在"));
        assignment.setCourseId(courseId);
        assignment.setCourseTitle(course.getTitle());
        assignmentService.save(assignment);
        redirectAttributes.addFlashAttribute("message", "作业创建成功");
        return "redirect:/assignments";
    }

    @PostMapping("/{id}/submit")
    public String submit(@PathVariable Long id,
                         @RequestParam Long studentId,
                         @RequestParam String content,
                         RedirectAttributes redirectAttributes) {
        Assignment assignment = assignmentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("作业不存在: " + id));
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("学生不存在"));

        Submission submission = new Submission(id, assignment.getTitle(), studentId, student.getName(), content);
        try {
            assignmentService.submit(submission);
            redirectAttributes.addFlashAttribute("message", "提交成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/assignments/" + id;
    }
}
