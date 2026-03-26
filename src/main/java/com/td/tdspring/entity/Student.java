package com.td.tdspring.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    private String reference;
    private String firstName;
    private String lastName;
    private Integer age;
}
