package com.nayoung.demo.service;

import com.nayoung.demo.model.TestEntity;
import com.nayoung.demo.repository.TestRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class TestService {
    //final인데 초기화를 안해서, (생성자 주입)
    private final TestRepository testRepository;

    public void create(String name, Integer age){
        TestEntity testentity = new TestEntity(name,age);
        testRepository.save(testentity);
    }

    public void update(Long id, String name, Integer age){
        TestEntity testEntity = testRepository.findById(id).orElseThrow();
        //테스트엔티티는 이전에 저장한 엔티티
        testEntity.changeNameAndAge(name, age);
        testRepository.save(testEntity);
    }


    public void delete(Long id){
        TestEntity testEntity = testRepository.findById(id).get();
        testRepository.delete(testEntity);

    }

    public List<TestEntity> findAllByNameByJPA(String name){
        return testRepository.findAllByName(name);
    }
    public List<TestEntity> findAllByNameByQuerydsl(String name){
        return testRepository.findAllByNameByQuerydsl(name);
    }
}
