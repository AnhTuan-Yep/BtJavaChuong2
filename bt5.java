package Chuong2;

public class bt5 {
int ChieuDai;
int ChieuRong;
public bt5(){
    this.ChieuDai=0;
    this.ChieuRong=0;
}
public void HCN(int dai, int rong){
    this.ChieuDai=dai;
    this.ChieuRong=rong;
}
void nhap(){
    System.out.println("Chieu dai: "+ChieuDai);
    System.out.println("Chieu rong: "+ChieuRong);
}
int tinhDienTich(){
    return ChieuDai*ChieuRong;
}
void isSquare(){
    if(ChieuDai==ChieuRong){
        System.out.println("Ban vua nhap hinh vuong");
    }else{
        System.out.println("Ban vua nhap hinh chu nhat ");
    }
}
public static void main(String[] args) {
    //tao doi tuong
    bt5 v1 = new bt5();
    v1.HCN(5, 10);
    v1.nhap();
    System.out.println("Dien tich: "+v1.tinhDienTich());
    v1.isSquare();
}
}