package com.example.First_API;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String greet(){
        return "HELLO WORLD!";
    }

    @GetMapping("about")
    public String about(){
        return "FIRST API PAGE!";
    }
}
