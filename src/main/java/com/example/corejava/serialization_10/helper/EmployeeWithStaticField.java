package com.example.corejava.serialization_10.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeWithStaticField
        implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;

    private String name;

    private static String companyName =
            "OpenAI";

    public static String getCompanyName() {
        return companyName;
    }

    public static void setCompanyName(
            String companyName) {

        EmployeeWithStaticField.companyName =
                companyName;
    }
}