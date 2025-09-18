package com.packages.demo.controller.test;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @PreAuthorize("hasAnyAuthority('User')")
    @GetMapping("/hello")
    public String HelloWorld() {
        return "Hello world";
    }
}
