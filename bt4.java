package Chuong2;

import java.util.Scanner;

public class bt4 {
String Ten;
int DiemToan;
int DiemHoa;
/**
 * 
 */
public bt4(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhap ho ten: ");
    Ten=sc.nextLine();
    System.out.println("Nhap diem toan: ");
    DiemToan=sc.nextInt();
    System.out.println("Nhap diem hoa: ");
    DiemHoa=sc.nextInt();
}
public void hienthi(){
    System.out.println("Ho ten: "+Ten);
    System.out.println("Diem Toan: "+DiemToan);
    System.out.println("Diem Hoa: "+DiemHoa);
}
public void tinhdiemTB(){
    float DiemTB=(DiemToan+DiemHoa)/2;
    System.out.println("Diem trung binh: "+DiemTB);
}
public static void main(String[] args) {
    //Tạo đối tượng
    bt4 sv1 = new bt4();
    sv1.hienthi();
    sv1.tinhdiemTB();
}
}

