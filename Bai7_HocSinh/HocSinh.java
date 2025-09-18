package Bai7_HocSinh;
import java.time.LocalDate;
import java.util.Scanner;
public class HocSinh extends Nguoi {
    private String lop_331;
    private String khoaHoc_331;
    private String kyHoc_331;
    public HocSinh() {
    }
    public HocSinh(String hoTen_331, LocalDate ngaySinh_331, String queQuan_331,String lop, String khoaHoc, String kyHoc) {
        super(hoTen_331, ngaySinh_331, queQuan_331);
        this.lop_331 = lop;
        this.khoaHoc_331 = khoaHoc;
        this.kyHoc_331 = kyHoc;
    }
    public void Nhap(Scanner sc){
        super.Nhap(sc);
        System.out.print("Nhap lop: ");
        lop_331 = sc.nextLine();
        System.out.print("Nhap khoa hoc: ");
        khoaHoc_331 = sc.nextLine();
        System.out.print("Nhap ky hoc: ");
        kyHoc_331 = sc.nextLine();
    }
    public void hienThi() {
        super.hienThi();
        System.out.println("Lop: " + lop_331 +
                " | Khoa hoc: " + khoaHoc_331 +
                " | Ky hoc: " + kyHoc_331);
    }
    public String getLop() {
        return lop_331;
    }
}
