package com.example.LeBaoNgoc2092.controller;

import com.example.LeBaoNgoc2092.entity.Course;
import com.example.LeBaoNgoc2092.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {

    private final CourseRepository courseRepository;

    public AdminCourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public String allCourses(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Course> coursePage = courseRepository.findAll(PageRequest.of(page, 5));
        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", page);
        return "admin_courses";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        return "course_form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("course") Course course, BindingResult result) {
        if (result.hasErrors()) {
            return "course_form";
        }
        courseRepository.save(course);
        return "redirect:/admin/courses";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Course course = courseRepository.findById(id).orElseThrow();
        model.addAttribute("course", course);
        return "course_form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("course") Course course, BindingResult result) {
        if (result.hasErrors()) {
            return "course_form";
        }
        course.setId(id);
        courseRepository.save(course);
        return "redirect:/admin/courses";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "redirect:/admin/courses";
    }
}
