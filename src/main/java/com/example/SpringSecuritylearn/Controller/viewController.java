package com.example.SpringSecuritylearn.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/view")
public class viewController {

    @GetMapping("/home")
    public String gethome(){
        return "home";
    }
    @GetMapping("/login")
    public String getlogin(){
        return "login";
    }
    @GetMapping("/signup")
    public String getsignup(){
        return "signup";
    }
}
