package com.example.corejava.serialization_10.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Helper POJO for serialVersionUID example.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeV1 implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;

    private String name;
}