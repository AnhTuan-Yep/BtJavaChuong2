package Chuong2;

public class bt13 {
 private String maNhanVien;
 private String hoTen;
 private double luongCoBan;
 private int soNgayCong;
public String getMaNhanVien() {
    return maNhanVien;
}
public void setMaNhanVien(String maNhanVien) {
    this.maNhanVien = maNhanVien;
}
public String getHoTen() {
    return hoTen;
}
public void setHoTen(String hoTen) {
    this.hoTen = hoTen;
}
public double getLuongCoBan() {
    return luongCoBan;
}
public void setLuongCoBan(double luongCoBan) {
    if(luongCoBan < 0){
        System.out.println("Luong co ban phai lon hon 0");
    } else {
        this.luongCoBan = luongCoBan;
    }
}
public int getSoNgayCong() {
    return soNgayCong;
}
public void setSoNgayCong(int soNgayCong) {
    if(soNgayCong < 0 || soNgayCong >= 31){
        System.out.println("So ngay cong phai lon hon 0 va nho hon 31");
    } else {
        this.soNgayCong = soNgayCong;
    }
}
public double tinhLuong(){
    return this.luongCoBan * this.soNgayCong / 26;
}
public static void main(String[] args) {
    bt13 nv = new bt13();
    nv.setMaNhanVien("NV001");
    nv.setHoTen("Nguyen Van A");
    nv.setLuongCoBan(5000000);
    nv.setSoNgayCong(20);
    System.out.println("Ma nhan vien: " + nv.getMaNhanVien());
    System.out.println("Ho ten: " + nv.getHoTen());
    System.out.println("Luong co ban: " + nv.getLuongCoBan());
    System.out.println("So ngay cong: " + nv.getSoNgayCong());
    System.out.println("Luong thuc linh: " + nv.tinhLuong());
}
}
