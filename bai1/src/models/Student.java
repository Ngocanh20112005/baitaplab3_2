package models;

import java.util.Scanner;

public class Student {

    private String id;
    private String name;
    private double score;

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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập ID: ");
        id = sc.nextLine();

        System.out.print("Nhập tên: ");
        name = sc.nextLine();

        System.out.print("Nhập điểm: ");
        score = Double.parseDouble(sc.nextLine());
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Score: " + score);
    }

    // Kiểm tra đậu / rớt
    public boolean isPass() {
        return score >= 5;
    }
}
