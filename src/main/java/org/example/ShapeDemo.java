package org.example;

public class ShapeDemo {

    // Abstract class as static nested
    static abstract class Shape {
        abstract double area();
        abstract double perimeter();
    }

    // Circle as static nested class
    static class Circle extends Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }

        @Override
        double perimeter() {
            return 2 * Math.PI * radius;
        }

        @Override
        public String toString() {
            return "Circle [radius=" + radius + "]";
        }
    }

    // Rectangle as static nested class
    static class Rectangle extends Shape {
        private double length;
        private double width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }

        @Override
        double perimeter() {
            return 2 * (length + width);
        }

        @Override
        public String toString() {
            return "Rectangle [length=" + length + ", width=" + width + "]";
        }
    }

    // Main method
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println(circle);
        System.out.println("Circle Area: " + circle.area());
        System.out.println("Circle Perimeter: " + circle.perimeter());

        System.out.println();

        System.out.println(rectangle);
        System.out.println("Rectangle Area: " + rectangle.area());
        System.out.println("Rectangle Perimeter: " + rectangle.perimeter());
    }
}
