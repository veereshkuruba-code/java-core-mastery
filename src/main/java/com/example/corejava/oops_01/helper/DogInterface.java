
package com.example.corejava.oops_01.helper;

public class DogInterface implements AnimalInterface {

    @Override
    public void makeSound() {
        System.out.println("Dog is barking");
    }
}