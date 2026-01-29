package bai5;

import models.BankAccount;

public class Bai5 {

    public static void main(String[] args) {

        // Khởi tạo tài khoản
        BankAccount acc = new BankAccount("001", "Pham Thi Ngoc Anh", 5000000);

        // Hiển thị ban đầu
        acc.display();

        // Nạp tiền
        acc.deposit(2000000);
        System.out.println("So du hien tai: " + acc.checkBalance());

        // Rút tiền
        acc.withdraw(1000000);
        System.out.println("So du hien tai: " + acc.checkBalance());
    }
}
