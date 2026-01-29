package bai3;

import models.Employee;

public class Bai3 {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.input();
        emp.display();

        double tax = emp.calculateTax();

        if (tax == 0) {
            System.out.println("Khong phai dong thue");
        } else {
            System.out.println("So tien thue phai dong: " + tax);
        }
    }
}
