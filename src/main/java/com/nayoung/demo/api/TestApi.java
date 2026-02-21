package com.nayoung.demo.api;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestApi {
    @GetMapping("/hello/world")
    public String getHelloWorld()
    {
        return "[Get] Hello World";
    }
    @PostMapping("/hello/world")
    public String postHelloWorld(){
        return "[Post] Hello World";
    }
    @PutMapping
    public String putHelloWorld(){
        return "[Put] Hello World";
    }
    @DeleteMapping
    public String deleteHelloWorld(){
        return "[Delete] Hello World";
    }
}
