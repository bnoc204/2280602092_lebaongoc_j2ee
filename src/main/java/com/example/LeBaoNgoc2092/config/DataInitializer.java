package com.example.LeBaoNgoc2092.config;

import com.example.LeBaoNgoc2092.entity.Course;
import com.example.LeBaoNgoc2092.entity.Role;
import com.example.LeBaoNgoc2092.entity.Student;
import com.example.LeBaoNgoc2092.repository.CourseRepository;
import com.example.LeBaoNgoc2092.repository.RoleRepository;
import com.example.LeBaoNgoc2092.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner init(RoleRepository roleRepository,
                                  StudentRepository studentRepository,
                                  CourseRepository courseRepository,
                                  PasswordEncoder passwordEncoder) {
        return args -> {
            // Chỉ tạo roles nếu chưa có
            Role adminRole = roleRepository.findByName("ADMIN").orElseGet(() -> roleRepository.save(Role.builder().name("ADMIN").build()));
            Role studentRole = roleRepository.findByName("STUDENT").orElseGet(() -> roleRepository.save(Role.builder().name("STUDENT").build()));

            // Nếu không có users, tạo từ SQL script sẵn
            // DataInitializer này chỉ chứ trách tạo roles
        };
    }
}
