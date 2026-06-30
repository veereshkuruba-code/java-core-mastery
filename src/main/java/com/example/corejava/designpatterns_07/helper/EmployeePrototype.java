package com.example.corejava.designpatterns_07.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Prototype Helper Class
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeePrototype implements Cloneable {

    private Integer id;

    private String name;

    @Override
    public Object clone()
            throws CloneNotSupportedException {

        return super.clone();
    }
}