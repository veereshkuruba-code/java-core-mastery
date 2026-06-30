package com.example.corejava.serialization_10.helper;



import lombok.AllArgsConstructor;

import lombok.Data;

import lombok.NoArgsConstructor;



import java.io.*;



@Data

@NoArgsConstructor

@AllArgsConstructor

public class EmployeeWithPasswordNew 

        implements Serializable {



    private static final long serialVersionUID = 1L;



    private int id;



    private String name;



    private transient String password;



    private void writeObject(

            ObjectOutputStream out)

            throws IOException {



        out.defaultWriteObject();



        String encrypted =

                new StringBuilder(password)

                        .reverse()

                        .toString();



        out.writeObject(encrypted);

    }



    private void readObject(

            ObjectInputStream in)

            throws IOException,

            ClassNotFoundException {



        in.defaultReadObject();



        String encrypted =

                (String) in.readObject();



        this.password =

                new StringBuilder(encrypted)

                        .reverse()

                        .toString();

    }

}