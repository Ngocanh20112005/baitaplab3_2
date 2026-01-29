package bai8;

import models.Book;

public class Bai8 {

    public static void main(String[] args) {

        Book b = new Book();

        b.input();
        b.display();

        if (b.isExpensive()) {
            System.out.println("Sach co gia cao");
        }

        if (b.isOldBook()) {
            System.out.println("Sach xuat ban truoc nam 2015");
        }
    }
}
