package models;

import java.util.Scanner;

public class Circle {

    private double radius;

    // Getter & Setter
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Nhập bán kính
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ban kinh: ");
        radius = Double.parseDouble(sc.nextLine());
    }

    // Tính diện tích
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Tính chu vi
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    // Kiểm tra hình tròn lớn
    public boolean isBigCircle() {
        return getArea() > 100;
    }
}
