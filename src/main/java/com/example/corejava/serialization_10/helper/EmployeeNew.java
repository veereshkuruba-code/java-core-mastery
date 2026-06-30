package com.example.corejava.serialization_10.helper;



import lombok.Data;

import lombok.NoArgsConstructor;



import java.io.Serializable;



@Data

@NoArgsConstructor

public class EmployeeNew 

        extends Person

        implements Serializable {



    private static final long serialVersionUID = 1L;



    private int id;



    private String name;



    public EmployeeNew (

            int id,

            String name) {



        this.id = id;

        this.name = name;

    }

}