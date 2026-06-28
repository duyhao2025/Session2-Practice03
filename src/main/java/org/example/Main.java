package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap mot so nguyen: ");
        int n = sc.nextInt();

        // Nếu là số âm thì chuyển thành số dương
        if (n < 0) {
            n = -n;
        }

        int tong = 0;

        // Tính tổng các chữ số
        while (n > 0) {
            int chuSo = n % 10;
            tong += chuSo;
            n = n / 10;
        }

        System.out.println("Tong cac chu so la: " + tong);

        sc.close();
    }
}