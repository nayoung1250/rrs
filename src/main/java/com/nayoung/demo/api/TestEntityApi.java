package com.nayoung.demo.api;

import com.nayoung.demo.service.TestService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
public class TestEntityApi {
    private final TestService testService;

    @PostMapping("/test/entity/create")
    public void createTestEntity(@RequestBody CreateTestEntityRequest request)
    {
        testService.create(request.getName(), request.getAge());
    }

    //생성할때 사용했던 requestbody, 삭제할때 사용한 pathvariable
    @PutMapping("/test/entity/{id}")
    public void putTestEntity(
            @PathVariable Long id,
            @RequestBody CreateTestEntityRequest request
    ){
        testService.update(id, request.getName(), request.getAge());
    }

    @DeleteMapping("/test/entity/{id}")
    public void deleteTestEntity(@PathVariable Long id){
        testService.delete(id);
    }

    @Getter
    @AllArgsConstructor
    public static class CreateTestEntityRequest{
        private final String name;
        private final Integer age;
    }

}
