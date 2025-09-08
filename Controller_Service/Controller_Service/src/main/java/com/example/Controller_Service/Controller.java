package com.example.Controller_Service;

import org.apache.catalina.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
    Service s;

    @GetMapping("/")
    public void greet(){
        return s.A;
    }

}
