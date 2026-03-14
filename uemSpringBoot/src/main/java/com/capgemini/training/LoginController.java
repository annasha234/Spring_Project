package com.capgemini.training;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LoginController {

    @GetMapping("/")
    public String loginPage() {
        return "login.jsp";
    }

    @PostMapping("/login")
    public String validate(String user, String password) {
        System.out.println(user);
        System.out.println(password);

        return "home.jsp";
    }

    @GetMapping("/signup")
    public String signUp() {
    	System.out.println( " register page ....");
        return "register.jsp";
    }

    @PostMapping("/register")
    public String register(HttpServletRequest request) {

        String empId = request.getParameter("empId");

        System.out.println("Emp ID " + empId);

        return "register.jsp";
    }

    @GetMapping("/forget")
    public String forgetPage() {
        return "forget.jsp";
    }

}