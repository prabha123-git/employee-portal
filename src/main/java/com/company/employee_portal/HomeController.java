package com.company.employee_portal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("title", "Employee Portal");
        model.addAttribute("version", "Version 1");
        model.addAttribute("message", "Welcome to Employee Management System");

        return "index";
    }
}