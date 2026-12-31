package Chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class bt2Arraylist {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> danhSach = new ArrayList<>();

        int n;
        do {
            System.out.print("Nhap so luong phan tu n (>= 0): ");
            n = Integer.parseInt(sc.nextLine());
            if (n < 0) {
                System.out.println("Loi: n khong duoc am.");
            }
        } while (n < 0);

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thuc thu " + (i + 1) + ": ");
            double giaTri = Double.parseDouble(sc.nextLine());
            danhSach.add(giaTri);
        }

        
        System.out.println("Danh sach vua nhap: " + danhSach);

       
        double tong = 0;
        for (double x : danhSach) {
            tong += x;
        }
        System.out.println("Tong cac phan tu: " + tong);

       
        if (danhSach.size() > 0) {
            double trungBinh = tong / danhSach.size();
            System.out.printf("Trung binh cong: %.2f%n", trungBinh);
        } else {
            System.out.println("Danh sach rong, khong tinh duoc trung binh cong.");
        }

        sc.close();
    }

}
