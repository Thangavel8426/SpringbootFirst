package com.example.Firstspringboot;

import jdk.jfr.DataAmount;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Data




public class Student {

    @Autowired
    private Writer w;


    public void exam(){

        w.write();
    }
}
