package Bai10_BienLaiTienDien;

import java.util.Scanner;

public class KhachHang {
    private String hoTen_331;
    private String soNha_331;
    private String maCongTo_331;

    public KhachHang() {}

    public KhachHang(String hoTen_331, String soNha_331, String maCongTo_331) {
        this.hoTen_331 = hoTen_331;
        this.soNha_331 = soNha_331;
        this.maCongTo_331 = maCongTo_331;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten chu ho: ");
        hoTen_331 = sc.nextLine();
        System.out.print("Nhap so nha: ");
        soNha_331 = sc.nextLine();
        System.out.print("Nhap ma cong to: ");
        maCongTo_331 = sc.nextLine();
    }

    public void hienThi() {
        System.out.println("Ho ten chu ho: " + hoTen_331 + "| " +
        "So nha: " + soNha_331 + "| " + "Ma cong to: " + maCongTo_331 +"| ");
    }
}
