package models;

import java.util.Scanner;

public class Rectangle {

    private double length;
    private double width;

    // Getter & Setter
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    // Nhập thông tin (an toàn Scanner)
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        length = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap chieu rong: ");
        width = Double.parseDouble(sc.nextLine());
    }

    // Tính diện tích
    public double getArea() {
        return length * width;
    }

    // Tính chu vi
    public double getPerimeter() {
        return (length + width) * 2;
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("Length: " + length + " - Width: " + width);
    }
}
