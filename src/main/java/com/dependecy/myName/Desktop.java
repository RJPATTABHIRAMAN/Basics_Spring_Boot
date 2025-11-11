package com.dependecy.myName;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer{
    public void get()
    {
        System.out.println("you are chosen desktop");
    }

}
