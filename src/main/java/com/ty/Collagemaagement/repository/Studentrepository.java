package com.ty.Collagemaagement.repository;

import com.ty.Collagemaagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Studentrepository extends JpaRepository<Student, Long> {
}

