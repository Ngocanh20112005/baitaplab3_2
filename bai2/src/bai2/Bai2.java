package bai2;

import models.Rectangle;

public class Bai2 {

    public static void main(String[] args) {

        Rectangle r = new Rectangle();

        // Nhập chiều dài & chiều rộng
        r.input();

        // Hiển thị thông tin
        r.display();

        // In diện tích và chu vi
        System.out.println("Dien tich: " + r.getArea());
        System.out.println("Chu vi: " + r.getPerimeter());
    }
}
