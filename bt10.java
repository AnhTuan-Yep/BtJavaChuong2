package Chuong2;

public class bt10 {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;
    public bt10(){
        this.maSinhVien = "";
        this.hoTen = "";
        this.tuoi = 0;
        this.diemTrungBinh = 0.0;
    }
    public bt10(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh){
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.diemTrungBinh = diemTrungBinh;
    }
    public String getMaSinhVien() {
        return maSinhVien;
    }
    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }
    public String getHoTen(){
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public int getTuoi() {
        return tuoi;
    }
    public void setTuoi(int tuoi) {
        if(tuoi < 18 || tuoi > 100){
            System.out.println("Tuoi phai tu 18 den 100");
        }else{
            this.tuoi = tuoi;
        }
        
    }
    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }
    public void setDiemTrungBinh(double diemTrungBinh) {
        if(diemTrungBinh < 0 || diemTrungBinh > 10){
            System.out.println("Diem trung binh phai tu 0 den 10");
        }else{
            this.diemTrungBinh = diemTrungBinh;
        }
    }
    public String xepLoai(){
        if(diemTrungBinh < 5){
            return "Yeu";
        }else if(diemTrungBinh < 7){
            return "Trung binh";
        }else if(diemTrungBinh < 8){
            return "Kha";
        }else{
            return "Gioi";
        }
    }
    public static void main(String[] args){
        bt10 sinhVien = new bt10("SV001", "Nguyen Van A", 20, 8.5);
        System.out.println("Ma sinh vien: " + sinhVien.getMaSinhVien());
        System.out.println("Ho ten: " + sinhVien.getHoTen());
        System.out.println("Tuoi: " + sinhVien.getTuoi());
        System.out.println("Diem trung binh: " + sinhVien.getDiemTrungBinh());
        System.out.println("Xep loai: " + sinhVien.xepLoai());
    }
}

