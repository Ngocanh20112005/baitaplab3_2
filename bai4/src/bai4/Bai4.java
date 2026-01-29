package bai4;

import models.Circle;

public class Bai4 {

    public static void main(String[] args) {

        Circle c = new Circle();

        c.input();

        System.out.println("Dien tich: " + c.getArea());
        System.out.println("Chu vi: " + c.getPerimeter());

        if (c.isBigCircle()) {
            System.out.println("Hinh tron lon");
        } else {
            System.out.println("Hinh tron nho");
        }
    }
}
