package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Web {
    @GetMapping("/")
    public String greetings(){
        return "hello welcome to ou websites";
    }
    @GetMapping("/home")
    public String home(){
        return "welcome to Home Page";
    }
    @GetMapping("/about")
    public String about(){
        return "this is all about page";
    }

}
