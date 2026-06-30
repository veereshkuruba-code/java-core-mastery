package com.example.corejava.serialization_10.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Helper class for transient keyword example.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeWithPassword
        implements Serializable {

    private int id;

    private String name;

    private transient String password;
}