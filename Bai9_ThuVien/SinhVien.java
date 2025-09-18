package Bai9_ThuVien;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class SinhVien {
    protected String hoTen_331;
    protected String MSV_331;
    protected LocalDate ngaySinh_331;
    protected String lop_331;
    public SinhVien() {
    }
    public SinhVien(String hoTen_331, String mSV_331, LocalDate ngaySinh_331, String lop_331) {
        this.hoTen_331 = hoTen_331;
        MSV_331 = mSV_331;
        this.ngaySinh_331 = ngaySinh_331;
        this.lop_331 = lop_331;
    }
    public void Nhap(java.util.Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen_331 = sc.nextLine();
        System.out.print("Nhap ma sinh vien: ");
        MSV_331 = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd-mm-yyyy): ");
        String ngaySinh = sc.nextLine();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        ngaySinh_331 = LocalDate.parse(ngaySinh, fmt);
        System.out.print("Nhap lop: ");
        lop_331 = sc.nextLine();
    }
    public void HienThi() {
        System.out.println("Ho ten: " + hoTen_331 + "|" +
         "Ma sinh vien: " + MSV_331 + "|" +
         "Ngay sinh: " + ngaySinh_331 + "|" +
         "Lop: " + lop_331 + "|");
    }
}
