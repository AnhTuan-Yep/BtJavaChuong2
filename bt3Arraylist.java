package Chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class bt3Arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSachSV = new ArrayList<>();

      
        int n;
        do {
            System.out.print("Nhap so luong sinh vien n (>= 0): ");
            n = Integer.parseInt(sc.nextLine());
            if (n < 0) {
                System.out.println("Loi: So luong sinh vien khong duoc am.");
            }
        } while (n < 0);

       
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");
            String hoTen = sc.nextLine().trim();
            danhSachSV.add(hoTen);
        }

       
        System.out.println("\nDanh sach sinh vien:");
        if (danhSachSV.isEmpty()) {
            System.out.println("(Danh sach trong)");
        } else {
            for (int i = 0; i < danhSachSV.size(); i++) {
                System.out.println((i + 1) + ". " + danhSachSV.get(i));
            }
        }

     
        System.out.println("Tong so sinh vien: " + danhSachSV.size());

        sc.close();
    }
}
