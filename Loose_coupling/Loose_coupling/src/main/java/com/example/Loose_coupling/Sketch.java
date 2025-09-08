package com.example.Loose_coupling;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Sketch implements Writer{
    public void write(){
        System.out.println("Sketch writing");
    }
}
