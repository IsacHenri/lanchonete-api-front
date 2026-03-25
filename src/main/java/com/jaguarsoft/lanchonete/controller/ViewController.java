package com.jaguarsoft.lanchonete.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/home")
    public String home() {
        return "home"; // você cria depois
    }
    
}