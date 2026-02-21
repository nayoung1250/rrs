package com.nayoung.demo.repository;

import com.nayoung.demo.model.TestEntity;

import java.util.List;

public interface TestRepositoryCustom {

    public List<TestEntity> findAllByNameByQuerydsl(String name);

}
