package com.shourov.paginationDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class StudentDto {
    private int id;
    private String firstName;
}
