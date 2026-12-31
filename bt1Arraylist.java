package Chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class bt1Arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> danhSach = new ArrayList<>();

        int n;
        do {
            System.out.print("Nhap so luong phan tu n (>= 0): ");
            n = Integer.parseInt(sc.nextLine());
            if (n < 0) {
                System.out.println("Loi: n khong duoc am.");
            }
        } while (n < 0);

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            int giaTri = Integer.parseInt(sc.nextLine());
            danhSach.add(giaTri);
        }

        
        System.out.println("Danh sach vua nhap: " + danhSach);

        
        System.out.println("So luong phan tu trong danh sach: " + danhSach.size());

        sc.close();
    }
}

