package models;

public class BankAccount {

    private String accountNumber;
    private String ownerName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Nạp tiền
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Nap tien thanh cong: " + amount);
        }
    }

    // Rút tiền
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Rut tien thanh cong: " + amount);
        } else {
            System.out.println("So du khong du");
        }
    }

    // Kiểm tra số dư
    public double checkBalance() {
        return balance;
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("STK: " + accountNumber
                + " - Chu tai khoan: " + ownerName
                + " - So du: " + balance);
    }
}
