package Chuong2;

import java.util.Scanner;

public class bt2 {
String HoTen;
int Cccd;
public bt2(){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Nhap ho ten: ");
    this.HoTen=scanner.nextLine();
    System.out.println("Nhap so CCCD: ");
    this.Cccd=scanner.nextInt();
}
public bt2(String HoTen, int Cccd){
    this.HoTen=HoTen;
    this.Cccd=Cccd;
}
//Hàm hiển thị
void hienthi(){
    System.out.println("Ho ten: "+HoTen);
    System.out.println("Cccd: "+Cccd);
}
public static void main(String[] args) {
    //Tạo đối tượng
    bt2 sv1 = new bt2();
    sv1.hienthi();
}
}

