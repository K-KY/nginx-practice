package com.java.testserver1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("reverse")
@RestController
public class ReverseController {

    @GetMapping("test")
    public String test(){
        return "SECOND REVERSE TEST1";
    }

    @GetMapping("test2")
    public String test2(){
        return "SECOND REVERSE TEST2";
    }
}
