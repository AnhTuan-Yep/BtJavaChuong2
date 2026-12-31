package Chuong2;

import java.util.Scanner;

public class bt11 {
String maSanPham;
String tenSanPham;
double giaSanPham;
int soLuongTonKho;
public bt11(){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Nhap ma san pham: ");
    this.maSanPham=scanner.nextLine();
    System.out.println("Nhap ten san pham: ");
    this.tenSanPham=scanner.nextLine();
    System.out.println("Nhap gia san pham: ");
    this.giaSanPham=scanner.nextDouble();
    System.out.println("Nhap so luong ton kho: ");
    this.soLuongTonKho=scanner.nextInt();
}
public bt11(String maSanPham, String tenSanPham, double giaSanPham, int soLuongTonKho){
    this.maSanPham=maSanPham;
    this.tenSanPham=tenSanPham;
    this.giaSanPham=giaSanPham;
    this.soLuongTonKho=soLuongTonKho;
}
public String getMaSanPham() {
    return maSanPham;
}
public void setMaSanPham(String maSanPham) {
    this.maSanPham = maSanPham;
}
public String getTenSanPham() {
    return tenSanPham;
}
public void setTenSanPham(String tenSanPham) {
    this.tenSanPham = tenSanPham;
}
public double getGiaSanPham() {
    return giaSanPham;
}
public void setGiaSanPham(double giaSanPham) {
    if(giaSanPham < 0){
        System.out.println("Gia san pham phai lon hon 0");
    } else {
        this.giaSanPham = giaSanPham;
    }
}
public int getSoLuongTonKho() {
    return soLuongTonKho;
}
public void setSoLuongTonKho(int soLuongTonKho) {
    if(soLuongTonKho < 0){
        System.out.println("So luong ton kho phai lon hon 0");
    } else {
        this.soLuongTonKho = soLuongTonKho;
    }
}
public double tinhTienKho(){
    return this.giaSanPham * this.soLuongTonKho;
}
public String banhang(){
    if(this.soLuongTonKho > 0){
        this.soLuongTonKho--;
        return  "Da ban duoc n san pham";
    } else {
        return "San pham da het hang";
    }
}
public static void main(String[] args) {
    bt11 sanPham = new bt11();
    System.out.println("Ma san pham: " + sanPham.getMaSanPham());
    System.out.println("Ten san pham: " + sanPham.getTenSanPham());
    System.out.println("Gia san pham: " + sanPham.getGiaSanPham());
    System.out.println("So luong ton kho: " + sanPham.getSoLuongTonKho());
    System.out.println("Tien kho: " + sanPham.tinhTienKho());
    System.out.println(sanPham.banhang());
}
}
