package Chuong2;
import java.util.Scanner;
public class bt9 {
    

    // Khai bao cac thuoc tinh la private de dong goi du lieu
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Ham tao 1: day du 3 tham so
    public bt9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Ham tao 2: 2 tham so (ngam hieu khong giam gia -> giamGia = 0)
    public bt9(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter va Setter cho tenSp
    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    // Getter va Setter cho donGia
    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    // Getter va Setter cho giamGia
    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Phuong thuc tinh thue nhap khau (10% don gia) - private
    private double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    // Phuong thuc xuat thong tin ra man hinh - public
    public void xuat() {
        System.out.println("\n--- THONG TIN SAN PHAM ---");
        System.out.println("Ten san pham: " + this.getTenSp());
        System.out.println("Don gia: " + this.getDonGia());
        System.out.println("Giam gia: " + this.getGiamGia());
        System.out.println("Thue nhap khau: " + this.getThueNhapKhau());
    }

    // Chuong trinh chay thu: tao 2 san pham va xuat thong tin
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // San pham 1: co giam gia
        System.out.print("Nhap ten san pham 1 (co giam gia): ");
        String ten1 = scanner.nextLine();
        System.out.print("Nhap don gia san pham 1: ");
        double gia1 = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhap muc giam gia san pham 1: ");
        double giam1 = Double.parseDouble(scanner.nextLine());
        bt9 sp1 = new bt9(ten1, gia1, giam1);

        // San pham 2: khong giam gia
        System.out.print("\nNhap ten san pham 2 (khong giam gia): ");
        String ten2 = scanner.nextLine();
        System.out.print("Nhap don gia san pham 2: ");
        double gia2 = Double.parseDouble(scanner.nextLine());
        bt9 sp2 = new bt9(ten2, gia2);

        // Vi du cap nhat don gia san pham 2 qua setter
        sp2.setDonGia(sp2.getDonGia() + 5000);

        // Xuat thong tin 2 san pham
        sp1.xuat();
        sp2.xuat();

        scanner.close();
    }
}


