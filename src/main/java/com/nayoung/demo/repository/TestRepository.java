package com.nayoung.demo.repository;

import com.nayoung.demo.model.TestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


//<, TestEntity에, id 어노테이션이 있는 , 필드의 데이터타입>
public interface TestRepository extends JpaRepository<TestEntity, Long> , TestRepositoryCustom{
    public List<TestEntity> findAllByName(String name);



}
