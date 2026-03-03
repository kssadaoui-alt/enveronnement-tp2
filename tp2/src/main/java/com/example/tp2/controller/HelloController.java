package com.example.tp2.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
@RequestMapping("/web")

public class HelloController {
    @GetMapping("/welcome")
    public String welcome(Model model) {
        model.addAttribute("message" ,
                "welcome to thymeleaf");
        return "welcome-view";
    }

    @GetMapping("/user")
    public String user(@RequestParam String nom, Model model) {
        model.addAttribute("nom", nom);
        return "user-view";
    }
}
