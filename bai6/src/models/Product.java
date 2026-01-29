package models;

import java.util.Scanner;

public class Product {

    private String id;
    private String name;
    private double price;
    private int quantity;

    // Nhập thông tin sản phẩm
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ID san pham: ");
        id = sc.nextLine();

        System.out.print("Nhap ten san pham: ");
        name = sc.nextLine();

        System.out.print("Nhap gia: ");
        price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        quantity = Integer.parseInt(sc.nextLine());
    }

    // Tính tổng tiền
    public double getTotalPrice() {
        return price * quantity;
    }

    // Giảm giá theo %
    public void discount(double percent) {
        if (percent > 0 && percent <= 100) {
            price = price * (1 - percent / 100);
        }
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("id: " + id
                + " - Name: " + name
                + " - Price: " + price
                + " - Quantity: " + quantity);
    }
}
