package Chuong2;

import java.util.Scanner;

public class bt7 {
    public String TenSanPham;
    public String TenSanPham2;
    public double GiaSanPham;
    public double GiamGia;
    public Scanner scanner;
    public double getThueNhapKhau() {
        return this.GiaSanPham * 0.1;
    }
    public bt7(){
        scanner = new Scanner(System.in);
        System.out.println("Nhap ten san pham 1: ");
        this.TenSanPham=scanner.nextLine();
        System.out.println("Nhap ten san pham 2: ");
        this.TenSanPham2=scanner.nextLine();
    }
    public bt7(String TenSanPham, String TenSanPham2, double GiaSanPham){
           this(TenSanPham, TenSanPham2, GiaSanPham, 0.0);
    }
    public bt7(String TenSanPham, String TenSanPham2, double GiaSanPham, double GiamGia){
        this.TenSanPham=TenSanPham;
        this.TenSanPham2=TenSanPham2;
        this.GiaSanPham=GiaSanPham;
        this.GiamGia=GiamGia;
    }
    public static void main(String[] args) {
        bt7 sp = new bt7();
        System.out.println("Ten san pham 1: " + sp.TenSanPham);
        System.out.println("Ten san pham 2: " + sp.TenSanPham2);
    }

}
