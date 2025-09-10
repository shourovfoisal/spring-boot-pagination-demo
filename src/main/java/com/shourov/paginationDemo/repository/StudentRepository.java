package com.shourov.paginationDemo.repository;

import com.shourov.paginationDemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {}