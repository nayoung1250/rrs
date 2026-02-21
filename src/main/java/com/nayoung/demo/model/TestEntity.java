package com.nayoung.demo.model;

import jakarta.persistence.*;
//import jdk.incubator.vector.VectorOperators;
import lombok.Getter;


@Getter
@Table(name="Test")
@Entity
public class TestEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;

    public TestEntity(String name, Integer age ){
        this.name=name;
        this.age=age;
    }
    public TestEntity(){
    }

    public void changeNameAndAge(String name, Integer age){
        this.name=name;
        this.age=age;
    }
}
