package com.java.testserver1;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("check")
@RestController
public class TestServerController {

    @GetMapping("test")
    public String test() {
        return "TEST SERVER 2";
    }

}
