package com.java.nginxpractice;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReverseController {

    @GetMapping("reverse/test/**")
    public String test(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String query = request.getQueryString();

        return """
                method = %d
                uri = %s
                url = %s
                query = %s
                """.formatted(1, uri, url, query);
    }
    @GetMapping("reverse/test")
    public String testt(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String query = request.getQueryString();

        return """
                method = %d
                uri = %s
                url = %s
                query = %s
                """.formatted(11, uri, url, query);
    }

    @GetMapping("reverse/test2/")
    public String test2(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String query = request.getQueryString();

        return """
                method = %d
                uri = %s
                url = %s
                query = %s
                """.formatted(2, uri, url, query);
    }

    @GetMapping("reverse/test3")
    public String test3(HttpServletRequest request, String param) {
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String query = request.getQueryString();

        return """
                param = %s
                uri = %s
                url = %s
                query = %s
                """.formatted(param, uri, url, query);
    }

    @GetMapping("reverse/test3/*")
    public String test4(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String query = request.getQueryString();
        return """
                method = %d
                uri = %s
                url = %s
                query = %s
                """.formatted(3, uri, url, query);
    }

    @GetMapping("reverse")
    public String def(HttpServletRequest request, String param) {
        String uri = request.getRequestURI();
        String url = request.getRequestURL().toString();
        String query = request.getQueryString();
        return """
                param = %s
                method = %d
                uri = %s
                url = %s
                query = %s
                """.formatted(param, 4, uri, url, query);
    }
}
