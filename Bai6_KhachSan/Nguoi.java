package Bai6_KhachSan;

import java.util.Scanner;

public class Nguoi {
    private String hoTen331;
    private String ngaySinh331;
    private String cmnd331;

    public Nguoi(){}
    
    public Nguoi(String hoTen331, String ngaySinh331, String cmnd331) {
        this.hoTen331 = hoTen331;
        this.ngaySinh331 = ngaySinh331;
        this.cmnd331 = cmnd331;
    }

    public String getTen() {
        return hoTen331;
    }

    public void setTen(String hoTen331) {
        this.hoTen331 = hoTen331;
    }

    public String getngaySinh331() {
        return ngaySinh331;
    }

    public void setngaySinh331(String ngaySinh331) {
        this.ngaySinh331 = ngaySinh331;
    }

    public String getcmnd() {
        return cmnd331;
    }

    public void setcmnd(String cmnd331) {
        this.cmnd331 = cmnd331;
    }

    public void Nhap(Scanner sc) {
        System.out.println("Nhap ho ten: ");
        hoTen331 = sc.nextLine();
        System.out.println("Nhap ngay sinh: "); 
        ngaySinh331 = sc.nextLine();
        System.out.println("Nhap CMND: ");
        cmnd331 = sc.nextLine();
    }

    @Override
    public String toString() {
        return "Ho ten: " + hoTen331 + " | Ngay sinh: " + ngaySinh331 + " | Cmnd: " + cmnd331;
    }
}
