package Chuong2;

public class SinhVien {
      // Khai báo các thuộc tính của lớp SinhVien
    private String hoTen;
    private double Diem;
    //B2:tao ham khong co tham so
    public SinhVien() {
        hoTen = "";
        Diem = 0.0;
    }
    //Tao ham co tham so
    public SinhVien(String hoTen, double Diem) {
        this.hoTen = hoTen;
        this.Diem = Diem;
    }
    //B3:tao ham get set
    public String getHoTen() {
        return hoTen;
    }

    public double getDiem() {
        return Diem;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setDiem(double Diem) {
        if (Diem < 0 || Diem > 10) {
            System.out.println("Điểm phải nằm trong khoảng từ 0 đến 10.");
        }else {
        this.Diem = Diem;
    }
}
public static void main(String[] args) {
    // Tạo một đối tượng SinhVien
    SinhVien sv = new SinhVien("Nguyen Van A", 8);
    // Hiển thị thông tin sinh viên
    System.out.println("Họ tên: " + sv.getHoTen());
    System.out.println("Điểm: " + sv.getDiem());
}
}


