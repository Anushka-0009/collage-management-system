package com.ty.Collagemaagement.entity;

    import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
    import jakarta.persistence.*;
    import lombok.Data;


@Entity
    @Data
    public class Student {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;


        private String studentName;
        private String email;


        @ManyToOne
        @JoinColumn(name = "department_id")
        @JsonIgnoreProperties("students")
        private Department department;



// getters and setters
    }


