package models;

import java.util.Scanner;

public class Book {

    private String title;
    private String author;
    private double price;
    private int year;

    // Nhập thông tin sách
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten sach: ");
        title = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        author = sc.nextLine();

        System.out.print("Nhap gia: ");
        price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap nam xuat ban: ");
        year = Integer.parseInt(sc.nextLine());
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("Title: " + title
                + " - Author: " + author
                + " - Price: " + price
                + " - Year: " + year);
    }

    // Kiểm tra sách đắt
    public boolean isExpensive() {
        return price > 200000;
    }

    // Kiểm tra sách cũ
    public boolean isOldBook() {
        return year < 2015;
    }
}
