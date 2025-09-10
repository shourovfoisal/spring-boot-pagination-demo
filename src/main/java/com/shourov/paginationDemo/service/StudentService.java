package com.shourov.paginationDemo.service;

import com.shourov.paginationDemo.dto.StudentDto;
import com.shourov.paginationDemo.model.Student;
import com.shourov.paginationDemo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository repository;
    
    public Page<StudentDto> getAllStudents(Pageable pageable) {
        return repository.findAll(pageable).map(this::convert);
    }
    
    private StudentDto convert(Student student) {
        return StudentDto
                .builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .build();
    }
}
