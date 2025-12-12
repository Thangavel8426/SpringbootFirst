package com.example.Firstspringboot;

import org.springframework.stereotype.Component;

@Component
public class Pencil implements Writer{
     public void write(){
        System.out.println("this is from pencil");
    }
}
