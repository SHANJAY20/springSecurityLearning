package com.example.SpringSecuritylearn.Controller;

import com.example.SpringSecuritylearn.Repository.Repo;
import com.example.SpringSecuritylearn.entity.User;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {
    @Autowired
    Repo rep;
    @Autowired
    PasswordEncoder passwordEncoder;
    @GetMapping("/user")
    public String display(Authentication authentication){
        return "hello world"+authentication.getName();
    }
    @PostMapping("/signup")
    public String createuser(@ModelAttribute User user){
        User user1=new User();
        user1.setName(user.getName());
        user1.setPassword(passwordEncoder.encode(user.getPassword()));
        User u=rep.save(user1);
        if (u!=null){
            return "user created";
        }
        return "user not created";
    }
}
