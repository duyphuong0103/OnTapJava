package Bai7_HocSinh;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class Nguoi {
    protected String hoTen_331;
    protected LocalDate ngaySinh_331;
    protected String queQuan_331;
    public Nguoi() {
    }
    public Nguoi(String hoTen_331, LocalDate ngaySinh_331, String queQuan_331) {
        this.hoTen_331 = hoTen_331;
        this.ngaySinh_331 = ngaySinh_331;
        this.queQuan_331 = queQuan_331;
    }
    public void Nhap(Scanner sc){
        System.out.print("Nhap ho ten: ");
        hoTen_331 = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd-MM-yyyy): ");
        String ngaySinh = sc.nextLine();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        ngaySinh_331 = LocalDate.parse(ngaySinh, fmt);
        System.out.print("Nhap que quan: ");
        queQuan_331 = sc.nextLine();
    }
    public void hienThi() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.print("Ho ten: " + hoTen_331 +
                " | Ngay sinh: " + ngaySinh_331.format(fmt) +
                " | Que quan: " + queQuan_331 +"| ");
    }
    public int getNamSinh() {
        return ngaySinh_331.getYear();
    }
    public String getQueQuan() {
        return queQuan_331;
    }
}
