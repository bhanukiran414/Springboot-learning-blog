package com.bhanu.spring_boot_learning.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping(path="/admin")
    public String hello(){
        return "Hello ,this is admin";
    }

    @GetMapping(path = "client")
    public String client(){
        return "Hello ,this is client";
    }
}
