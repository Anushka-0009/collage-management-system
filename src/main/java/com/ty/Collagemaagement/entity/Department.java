package com.ty.Collagemaagement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Data
public class Department {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;


    private String departmentName;


    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Student> students;


}

