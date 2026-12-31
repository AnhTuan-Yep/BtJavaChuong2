package Chuong2;
import java.util.Scanner;
public class bt8upgradebt7 {
    public String tenSp;
    public double donGia;
    public double giamGia;

    // Hàm tạo 1:có giảm giá
    public bt8upgradebt7(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Hàm tạo 2: không giảm giá
    public bt8upgradebt7(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Phương thức tính thuế nhập khẩu (10% đơn giá)
    private double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    // Phương thức xuất thông tin ra màn hình - đặt public
    public void xuat() {
        System.out.println("\n--- THoNG TIN SAN PHAM ---");
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + this.getThueNhapKhau());
    }

    // Chương trình tạo 2 sản phẩm: có giảm giá và không giảm giá, sau đó xuất thông tin
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sản phẩm 1: có giảm giá 
        System.out.print("Nhap ten san pham 1 (co giam gia): ");
        String ten1 = scanner.nextLine();
        System.out.print("Nhap don gia san pham 1: ");
        double gia1 = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhap muc giam gia san pham 1: ");
        double giam1 = Double.parseDouble(scanner.nextLine());
        bt8upgradebt7 sp1 = new bt8upgradebt7(ten1, gia1, giam1);

        // Sản phẩm 2: không giảm giá
        System.out.print("\nNhap ten san pham 2 (khong giam gia): ");
        String ten2 = scanner.nextLine();
        System.out.print("Nhap don gia san pham 2: ");
        double gia2 = Double.parseDouble(scanner.nextLine());
        bt8upgradebt7 sp2 = new bt8upgradebt7(ten2, gia2);

        // Xuất thông tin 2 sản phẩm
        sp1.xuat();
        sp2.xuat();
}
}
