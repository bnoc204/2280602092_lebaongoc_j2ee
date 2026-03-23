package com.example.LeBaoNgoc2092.controller;

import com.example.LeBaoNgoc2092.entity.Role;
import com.example.LeBaoNgoc2092.entity.Student;
import com.example.LeBaoNgoc2092.repository.RoleRepository;
import com.example.LeBaoNgoc2092.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashSet;

@Controller
public class AuthController {
    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(StudentRepository studentRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping({"/", "/home"})
    public String redirectHome() {
        return "redirect:/courses";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistration(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("student") Student student,
                           BindingResult result,
                           Model model) {
        if (result.hasErrors()) {
            return "register";
        }

        if (studentRepository.existsByUsername(student.getUsername())) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
        if (studentRepository.existsByEmail(student.getEmail())) {
            model.addAttribute("error", "Email already exists");
            return "register";
        }

        Role studentRole = roleRepository.findByName("STUDENT").orElseThrow();
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        student.setRoles(new HashSet<>());
        student.getRoles().add(studentRole);
        studentRepository.save(student);

        return "redirect:/login?registered";
    }
}
