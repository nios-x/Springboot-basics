package com.example.demo;
import org.springframework.stereotype.Component;

@Component
public class Keys implements KeyInterface{
    public void keypress(){
        System.out.println("KEy pressed");
    }
}
