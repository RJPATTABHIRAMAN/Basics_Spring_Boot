package com.dependecy.myName;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Hellow {

    // =======================
    // 1️⃣ FIELD INJECTION
    // =======================
    /*
    @Autowired
    private Laptop laptop;

    public void get() {
        laptop.Laptop_method();
        System.out.println("get() method called using Field Injection");
    }
    */

    // =======================
    // 2️⃣ CONSTRUCTOR INJECTION
    // =======================
    /*
    private final Laptop laptop;

    @Autowired
    public Hellow(Laptop laptop) {
        this.laptop = laptop;
    }

    public void get() {
        laptop.Laptop_method();
        System.out.println("get() method called using Constructor Injection");
    }
    */

    // =======================
    // 3️⃣ SETTER INJECTION (Active)
    // =======================
    private Computer com;

    @Autowired
    public void setLaptop(Computer com) {
        this.com = com;
    }

    public void get() {
        com.get();
        System.out.println("get() method called using Setter Injection");
    }
}
