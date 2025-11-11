package com.dependecy.myName;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyNameApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(MyNameApplication.class, args);

        Hellow hello = context.getBean(Hellow.class);
        hello.get();
    }
}
