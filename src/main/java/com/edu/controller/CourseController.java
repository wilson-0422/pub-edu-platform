package com.edu.controller;

import com.edu.model.Course;
import com.edu.model.Enrollment;
import com.edu.model.Assignment;
import com.edu.model.User;
import com.edu.service.CourseService;
import com.edu.service.EnrollmentService;
import com.edu.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final UserRepository userRepository;

    public CourseController(CourseService courseService,
                            EnrollmentService enrollmentService,
                            UserRepository userRepository) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        List<Course> courses = courseService.findAllActive();
        model.addAttribute("courses", courses);
        return "courses/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("课程不存在: " + id));
        List<Enrollment> enrollments = courseService.getEnrollments(id);
        List<Assignment> assignments = courseService.getAssignments(id);
        long enrollmentCount = courseService.getEnrollmentCount(id);

        model.addAttribute("course", course);
        model.addAttribute("enrollments", enrollments);
        model.addAttribute("assignments", assignments);
        model.addAttribute("enrollmentCount", enrollmentCount);
        return "courses/detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        List<User> teachers = userRepository.findByRole("TEACHER");
        model.addAttribute("course", new Course());
        model.addAttribute("teachers", teachers);
        return "courses/create";
    }

    @PostMapping("/create")
    public String create(@Valid Course course, BindingResult result,
                         @RequestParam Long teacherId, Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("teachers", userRepository.findByRole("TEACHER"));
            return "courses/create";
        }
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("教师不存在"));
        course.setTeacherId(teacherId);
        course.setTeacherName(teacher.getName());
        courseService.save(course);
        redirectAttributes.addFlashAttribute("message", "课程创建成功");
        return "redirect:/courses";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("课程不存在: " + id));
        List<User> teachers = userRepository.findByRole("TEACHER");
        model.addAttribute("course", course);
        model.addAttribute("teachers", teachers);
        return "courses/edit";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id, @Valid Course course,
                       BindingResult result, Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("teachers", userRepository.findByRole("TEACHER"));
            return "courses/edit";
        }
        courseService.update(id, course);
        redirectAttributes.addFlashAttribute("message", "课程更新成功");
        return "redirect:/courses/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        courseService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "课程已删除");
        return "redirect:/courses";
    }

    @PostMapping("/{courseId}/enroll")
    public String enroll(@PathVariable Long courseId,
                         @RequestParam Long studentId,
                         RedirectAttributes redirectAttributes) {
        try {
            enrollmentService.enroll(studentId, courseId);
            redirectAttributes.addFlashAttribute("message", "选课成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/courses/" + courseId;
    }

    @PostMapping("/{courseId}/unenroll")
    public String unenroll(@PathVariable Long courseId,
                           @RequestParam Long studentId,
                           RedirectAttributes redirectAttributes) {
        try {
            enrollmentService.unenroll(studentId, courseId);
            redirectAttributes.addFlashAttribute("message", "退课成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/courses/" + courseId;
    }
}
