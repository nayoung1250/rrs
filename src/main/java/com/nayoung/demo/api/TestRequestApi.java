package com.nayoung.demo.api;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestRequestApi {
    @GetMapping("/test.param")
    //request parameter
    public String RequestParam(
            @RequestParam("name") String name,
            @RequestParam("age") Integer age
    ){
        return "hello request Param, name:" +name+"age:"+age;
    }

    //Path Variable (Path를 변수처럼 사용한다)
    @GetMapping("/test/path/{name}/{age}")
    public String requestPatVariable(
            @PathVariable("name") String name,
            @PathVariable("age") Integer age
    ){
        return "hello request path variable I am " +name+"age: "+age;
    }
    //request Body
    @PostMapping("/test/body")
    public String requestBody(
            @RequestBody TestRequestBody request
    ){
        return "hello request Body I am "+request.name + "age: " + request.age;
    }

    public static class TestRequestBody{
        String name;
        Integer age;

        public TestRequestBody(Integer age, String name) {
            this.age = age;
            this.name = name;
        }
    }
}
