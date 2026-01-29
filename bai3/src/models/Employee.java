package models;

import java.util.Scanner;

public class Employee {

    private String id;
    private String name;
    private double salary;

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Nhập thông tin nhân viên
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ID: ");
        id = sc.nextLine();

        System.out.print("Nhap ten: ");
        name = sc.nextLine();

        System.out.print("Nhap luong: ");
        salary = Double.parseDouble(sc.nextLine());
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Salary: " + salary);
    }

    // Tính thuế (10% nếu lương > 10 triệu)
    public double calculateTax() {
        if (salary > 10000000) {
            return salary * 0.1;
        }
        return 0;
    }
}
