package com.SpringSecurityWithJWT.JWTSecurity.Controller;

import com.SpringSecurityWithJWT.JWTSecurity.Models.Student;
import com.SpringSecurityWithJWT.JWTSecurity.Repository.StudentRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Data
public class HomeController {
    public final StudentRepository studentRepository;
    @GetMapping()
    public String homeController(HttpServletRequest request) {
        return "Hlo World " + request.getSession().getId();
    }

    @GetMapping("/csrf-token")
    public CsrfToken csrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping("/student")
    public List<Student> studentController() {
        return studentRepository.findAll();
    }

    @PostMapping("/student")
    public Student studentController(@RequestBody Student student) {
        studentRepository.save(student);
        return student;
    }

}
