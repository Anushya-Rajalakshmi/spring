package com.example.Loose_coupling;

import org.springframework.stereotype.Component;

@Component
public class Pencil implements Writer{
    public void write(){
        System.out.println("Pencil writes");
    }
}
