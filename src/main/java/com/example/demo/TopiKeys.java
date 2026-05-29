package com.example.demo;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class TopiKeys implements KeyInterface{
    public void keypress(){
        System.out.println("Topi KEy pressed");
    }
}
