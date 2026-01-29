package bai1;

import models.Student;

public class Bai1 {

    public static void main(String[] args) {

        Student st = new Student();

        st.input();
        st.display();

        if (st.isPass()) {
            System.out.println("Sinh viên DAT");
        } else {
            System.out.println("Sinh viên KHONG DAT");
        }
    }
}
