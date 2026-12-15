package com.sumit.demo.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Dev {

    @Id
    private Integer id;

    private String name;
}
