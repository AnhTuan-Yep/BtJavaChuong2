package Chuong2;

public class bt3 {
int x;
int y;
public bt3(){
    this.x=0;
    this.y=0;
}
public void khoi_gan(int a, int b){
    this.x=a;
    this.y=b;
}
public void tinhtong(int a, int b){
    int tong=a+b;
    System.out.println("Tong cua "+a+" va "+b+" la: "+tong);
}
public static void main(String[] args) {
    //tao doi tuong
    bt3 v1 = new bt3();
    v1.khoi_gan(5, 10);
    v1.tinhtong(v1.x, v1.y);
}
}
