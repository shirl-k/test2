package com.example.test2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/hello")
    public String memberNickname(Model model) {
        model.addAttribute("nickname", "김세희");
        return "helloview";
    }

}
