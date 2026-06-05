package com.edu.controller;

import com.edu.model.*;
import com.edu.repository.UserRepository;
import com.edu.service.CourseService;
import com.edu.service.AssignmentService;
import com.edu.service.GradeService;
import com.edu.service.EnrollmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Controller
public class HomeController {

    private final CourseService courseService;
    private final AssignmentService assignmentService;
    private final GradeService gradeService;
    private final EnrollmentService enrollmentService;
    private final UserRepository userRepository;

    public HomeController(CourseService courseService,
                          AssignmentService assignmentService,
                          GradeService gradeService,
                          EnrollmentService enrollmentService,
                          UserRepository userRepository) {
        this.courseService = courseService;
        this.assignmentService = assignmentService;
        this.gradeService = gradeService;
        this.enrollmentService = enrollmentService;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Course> courses = courseService.findAllActive();
        List<Assignment> assignments = assignmentService.findAllActive();
        List<User> teachers = userRepository.findByRole("TEACHER");
        List<User> students = userRepository.findByRole("STUDENT");

        model.addAttribute("courseCount", courses.size());
        model.addAttribute("studentCount", students.size());
        model.addAttribute("teacherCount", teachers.size());
        model.addAttribute("assignmentCount", assignments.size());
        model.addAttribute("recentCourses", courses.stream().limit(5).toList());
        model.addAttribute("recentAssignments", assignments.stream().limit(5).toList());

        return "index";
    }
}
