package bai7;

import models.Car;

public class Bai7 {

    public static void main(String[] args) {

        // Khởi tạo xe
        Car car = new Car("Honda", "Wave", 60);

        // Tăng tốc
        car.accelerate(50);

        // Giảm tốc
        car.brake(20);

        // Hiển thị trạng thái
        car.displayStatus();

        // Kiểm tra vượt tốc
        if (car.isOverSpeed()) {
            System.out.println("Xe dang vuot qua toc do cho phep");
        }
    }
}
