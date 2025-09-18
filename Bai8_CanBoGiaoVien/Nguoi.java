package Bai8_CanBoGiaoVien;

import java.util.Scanner;

public class Nguoi {
    protected String hoTen_331;
    protected String ngaySinh_331;
    protected String queQuan_331;
    public Nguoi() {
    }
    public Nguoi(String hoTen_331, String ngaySinh_331, String queQuan_331) {
        this.hoTen_331 = hoTen_331;
        this.ngaySinh_331 = ngaySinh_331;
        this.queQuan_331 = queQuan_331;
    }
    public void Nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen_331 = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        ngaySinh_331 = sc.nextLine();
        System.out.print("Nhap que quan: ");
        queQuan_331 = sc.nextLine();
    }   
    public void HienThi() {
        System.out.print("Ho ten: " + hoTen_331 + "|" +
         "Ngay sinh: " + ngaySinh_331+"|" +
         "Que quan: " + queQuan_331 + "|");
    }
}
