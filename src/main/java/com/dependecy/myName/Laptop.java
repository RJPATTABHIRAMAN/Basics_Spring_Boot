package com.dependecy.myName;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Laptop implements Computer{
    public void get() {
        System.out.println("Laptop method called successfully through dependency injection!");
    }
}
