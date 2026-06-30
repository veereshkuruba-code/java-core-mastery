package com.example.corejava.oops_01.helper;

import java.util.Objects;

public class EmployeeEquals {

    private int id;
    private String name;

    public EmployeeEquals(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        EmployeeEquals employee = (EmployeeEquals) obj;

        return id == employee.id &&
                Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}