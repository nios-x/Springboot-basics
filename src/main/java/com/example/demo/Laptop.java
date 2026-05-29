package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Laptop{
    // Field injetion
    @Autowired
    public KeyInterface keys;

    // Constructor injection 
    public KeyInterface keys2;
    public Laptop(KeyInterface keys2){
        this.keys2 = keys2;
    }

    public KeyInterface keys3;
    // Setter Injection
    @Autowired
    @Qualifier("keys")
    public void setterInjection(KeyInterface keys){
        this.keys3 = keys; 
    }


    public void run(){
        System.out.println("System is running..");
        keys.keypress();
        keys2.keypress();
        keys3.keypress();
    }
}