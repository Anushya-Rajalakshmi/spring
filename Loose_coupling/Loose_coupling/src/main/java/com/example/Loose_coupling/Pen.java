package com.example.Loose_coupling;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Pen implements Writer{
    public void write(){
        System.out.println("Pen writing");
    }
}
