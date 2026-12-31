package Chuong2;

public class bt6 {
    public String TenSanPham;
    public double GiaSanPham;
    public double GiamGia;
    public double getThueNhapKhau() {
        return this.GiaSanPham * 0.1;
    }
    public bt6(){
        this.TenSanPham="";
        this.GiaSanPham=0;
        this.GiamGia=0;
        
    }
    public bt6(String TenSanPham, double GiaSanPham, double GiamGia, double ThueNhapKhau){
        this.TenSanPham=TenSanPham;
        this.GiaSanPham=GiaSanPham;
        this.GiamGia=GiamGia;
        
    }
    public static void main(String[] args) {
        bt6 sp1 = new bt6("San pham 1", 10000, 10, 0);
        System.out.println("Ten san pham: " + sp1.TenSanPham);
        System.out.println("Gia san pham: " + sp1.GiaSanPham);
        System.out.println("Giam gia: " + sp1.GiamGia);
        System.out.println("Thue nhap khau: " + sp1.getThueNhapKhau());
    }
}