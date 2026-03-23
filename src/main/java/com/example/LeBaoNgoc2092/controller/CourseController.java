package com.example.LeBaoNgoc2092.controller;

import com.example.LeBaoNgoc2092.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CourseController {
    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @GetMapping("/courses")
    public String listCourses(Model model, 
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(required = false, defaultValue = "") String search) {
        int pageSize = 5;
        Page<?> coursePage;
        
        if (search != null && !search.isEmpty()) {
            coursePage = courseRepository.searchByName(search, PageRequest.of(page, pageSize));
            model.addAttribute("search", search);
        } else {
            coursePage = courseRepository.findAll(PageRequest.of(page, pageSize));
        }
        
        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", page);
        return "home";
    }
}
