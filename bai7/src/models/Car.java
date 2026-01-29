package models;

public class Car {

    private String brand;
    private String model;
    private int speed;

    // Constructor
    public Car(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    // Tăng tốc
    public void accelerate(int value) {
        speed += value;
    }

    // Giảm tốc
    public void brake(int value) {
        speed -= value;
        if (speed < 0) {
            speed = 0;
        }
    }

    // Hiển thị trạng thái
    public void displayStatus() {
        System.out.println("Model: " + model + " - Speed: " + speed);
    }

    // Kiểm tra vượt tốc
    public boolean isOverSpeed() {
        return speed > 100;
    }
}
