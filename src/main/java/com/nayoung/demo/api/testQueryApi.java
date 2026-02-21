package com.nayoung.demo.api;


import com.nayoung.demo.model.TestEntity;
import com.nayoung.demo.service.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class testQueryApi {

    private final TestService testService;

    @GetMapping("/test/query/jpa")
    public List<TestEntity> queryJpa(){
        return testService.findAllByNameByJPA("haha");
    }

    //@GetMapping("test/query/querydsl")
    //public List<TestEntity> query
}
