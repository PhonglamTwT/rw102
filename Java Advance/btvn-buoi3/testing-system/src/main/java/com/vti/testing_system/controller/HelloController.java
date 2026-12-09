package com.vti.testing_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //đánh dấu đây là class controller
public class HelloController {

    @GetMapping("hello")
    public String hello () {
        return "Hello World";
    }
}
