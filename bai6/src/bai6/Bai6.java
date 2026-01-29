package bai6;

import models.Product;

public class Bai6 {

    public static void main(String[] args) {

        Product p = new Product();

        p.input();
        p.display();

        System.out.println("Tong tien: " + p.getTotalPrice());

        // Giảm giá 10%
        p.discount(10);
        System.out.println("Sau khi giam gia 10%:");
        p.display();
    }
}
