package com.example.corejava.serialization_10.helper;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

@Data
@AllArgsConstructor
public class EmployeeExternalizable
        implements Externalizable {

    private int id;

    private String name;

    private String password;

    /**
     * Mandatory Public No-Arg Constructor
     */
    public EmployeeExternalizable() {

        System.out.println(
                "Public No-Arg Constructor Invoked"
        );
    }

    @Override
    public void writeExternal(
            ObjectOutput out)
            throws IOException {

        out.writeInt(id);

        out.writeObject(name);

        // password intentionally skipped
    }

    @Override
    public void readExternal(
            ObjectInput in)
            throws IOException,
            ClassNotFoundException {

        this.id = in.readInt();

        this.name =
                (String) in.readObject();

        // password not restored
    }
}