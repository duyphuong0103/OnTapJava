package Bai5_KhuPho;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Nguoi {
    protected String hoTen_331;
    protected LocalDate ngaySinh_331;  
    protected String ngheNghiep_331;

    public Nguoi() {
    }

    public Nguoi(String hoTen_331, LocalDate ngaySinh_331, String ngheNghiep_331) {
        this.hoTen_331 = hoTen_331;
        this.ngaySinh_331 = ngaySinh_331;
        this.ngheNghiep_331 = ngheNghiep_331;
    }

    public void Nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen_331 = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd-MM-yyyy): ");
        String stringDate = sc.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        ngaySinh_331 = LocalDate.parse(stringDate, formatter);
        System.out.print("Nhap nghe nghiep: ");
        ngheNghiep_331 = sc.nextLine();
    }

    public void HienThi() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Ho ten: " + hoTen_331 
            + " | Ngay sinh: " + ngaySinh_331.format(formatter) 
            + " | Nghe nghiep: " + ngheNghiep_331);
    }

    public LocalDate getNgaySinh() {
        return ngaySinh_331;
    }

    public int getTuoi() {
        if (ngaySinh_331 == null) return -1;
        return Period.between(ngaySinh_331, LocalDate.now()).getYears();
    }
}
