package com.example.corejava.designpatterns_07.helper;

import lombok.Builder;
import lombok.Data;

/**
 * Builder Pattern Helper Class
 */
@Data
@Builder
public class Employee {

    private Integer id;

    private String name;

    private Double salary;

    private String department;
}