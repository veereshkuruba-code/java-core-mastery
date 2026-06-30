package com.example.corejava.designpatterns_07.helper;

public class ShapeFactory {

    private ShapeFactory() {

    }

    public static Shape getShape(String shapeType) {

        if ("CIRCLE".equalsIgnoreCase(shapeType)) {

            return new Circle();
        }

        if ("RECTANGLE".equalsIgnoreCase(shapeType)) {

            return new Rectangle();
        }

        throw new IllegalArgumentException(
                "Invalid Shape Type");
    }
}