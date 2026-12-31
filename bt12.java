package Chuong2;

public class bt12 {
double chieuDai;
double chieuRong;
public bt12(){
    this.chieuDai=1;
    this.chieuRong=1;}
public bt12(double chieuDai, double chieuRong){
    this.chieuDai=chieuDai;
    this.chieuRong=chieuRong;
}
public double getChieuDai() {
    return chieuDai;
}
public void setChieuDai(double chieuDai) {
    if(chieuDai < 0){
        System.out.println("Chieu dai phai lon hon 0");
    } else {
        this.chieuDai = chieuDai;
    }
}
public double getChieuRong() {
    return chieuRong;
}
public void setChieuRong(double chieuRong) {
    if(chieuRong < 0){
        System.out.println("Chieu rong phai lon hon 0");
    } else {
        this.chieuRong = chieuRong;
    }
}
public double tinhChuvi(){
    return (this.chieuDai + this.chieuRong) * 2;
}
public double tinhDienTich(){
    return this.chieuDai * this.chieuRong;
}
public void kiemtraHinhVuong(){
    if(this.chieuDai == this.chieuRong){
        System.out.println("Day la hinh vuong");
    } else {
        System.out.println("Day khong phai la hinh vuong");
    }
}
public static void main(String[] args) {
    bt12 hcn = new bt12(5, 5);
    System.out.println("Chu vi hinh chu nhat: " + hcn.tinhChuvi());
    System.out.println("Dien tich hinh chu nhat: " + hcn.tinhDienTich());
    hcn.kiemtraHinhVuong();
}
}
