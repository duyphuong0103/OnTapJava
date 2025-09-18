package Bai6_KhachSan;

import java.util.Scanner;

public class KhachSan {
    private Nguoi khachHang331;
    private String loaiPhong331;
    private int soNgayO331;
    private double giaPhong331;

    public KhachSan() {
        khachHang331 = new Nguoi();
    }

    public KhachSan(Nguoi khachHang331, String loaiPhong331, int soNgayO331, double giaPhong331) {
        this.khachHang331 = khachHang331;
        this.loaiPhong331 = loaiPhong331;
        this.soNgayO331 = soNgayO331;
        this.giaPhong331 = giaPhong331;
    }

    public Nguoi getKhachHang331() {
        return khachHang331;
    }

    public void setKhachHang331(Nguoi khachHang331) {
        this.khachHang331 = khachHang331;
    }

    public String getLoaiPhong331() {
        return loaiPhong331;
    }

    public void setLoaiPhong331(String loaiPhong331) {
        this.loaiPhong331 = loaiPhong331;
    }

    public int getSoNgayO331() {
        return soNgayO331;
    }

    public void setSoNgayO331(int soNgayO331) {
        this.soNgayO331 = soNgayO331;
    }

    public double getGiaPhong331() {
        return giaPhong331;
    }

    public void setGiaPhong331(double giaPhong331) {
        this.giaPhong331 = giaPhong331;
    }

    public void Nhap(Scanner sc) {
        khachHang331.Nhap(sc);
        System.out.println("Nhap loai phong: ");
        loaiPhong331 = sc.nextLine();
        System.out.println("Nhap so ngay thue: ");
        soNgayO331 = sc.nextInt();
        sc.nextLine(); 
        System.out.println("Nhap gia phong: ");
        giaPhong331 = sc.nextDouble();
        sc.nextLine(); 
    }

    public double ThanhTien(){
        return soNgayO331 * giaPhong331;
    }

    @Override
    public String toString() {
        return khachHang331.toString()
                + " | Loại phòng: " + loaiPhong331
                + " | Số ngày trọ: " + soNgayO331
                + " | Giá phòng/ngày: " + giaPhong331;
    }
}
