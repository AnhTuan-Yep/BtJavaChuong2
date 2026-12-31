package Chuong2;

public class vidu {//Baitap2
int x;
int y;
public vidu(){
    this.x=0;
    this.y=0;
}
public void khoi_gan(int a, int b){
    this.x=a;
    this.y=b;
}
public void di_chuyen(int dx, int dy){
    x+=dx;
    y+=dy;
}
void hienthi(){
    System.out.println("Toa do:");
    System.out.println("(x,y)=("+x+","+y+")\n");
}

public static void main(String[] args) {
    //tao doi tuong
    vidu v1 = new vidu();
    v1.hienthi();
    //Khởi gán
    v1.khoi_gan(5, 10);
    v1.hienthi();
    //di chuyển
    v1.di_chuyen(3, 4);
    v1.hienthi();
    System.out.print("\n");
}
}

