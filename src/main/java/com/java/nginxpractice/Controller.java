package com.java.nginxpractice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("check")
@RestController
public class Controller {

    @GetMapping("test")
    public String test1() {
        return "TEST SERVER 1";
    }

}
