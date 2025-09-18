package Bai9_ThuVien;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class TheMuon extends SinhVien {
    private String soPhieu_331;
    private LocalDate ngayMuon_331;
    private LocalDate ngayTra_331;
    private String soHieu_331;
    public TheMuon() {
        super();
    }
    public TheMuon(String hoTen_331, String mSV_331, 
            LocalDate ngaySinh_331, String lop_331, String soPhieu_331,
            LocalDate ngayMuon_331, LocalDate ngayTra_331, String soHieu_331) {
        super(hoTen_331, mSV_331, ngaySinh_331, lop_331);
        this.soPhieu_331 = soPhieu_331;
        this.ngayMuon_331 = ngayMuon_331;
        this.ngayTra_331 = ngayTra_331;
        this.soHieu_331 = soHieu_331;
    }
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap so phieu: ");
        soPhieu_331 = sc.nextLine();
        System.out.print("Nhap ngay muon (dd-mm-yyyy): ");
        String ngayMuon = sc.nextLine();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        ngayMuon_331 = LocalDate.parse(ngayMuon, fmt);
        System.out.print("Nhap ngay tra (dd-mm-yyyy): ");
        String ngayTra = sc.nextLine();
        ngayTra_331 = LocalDate.parse(ngayTra, fmt);
        System.out.print("Nhap so hieu sach: ");
        soHieu_331 = sc.nextLine();
    }
    public void HienThi() {
        super.HienThi();
        System.out.println("So phieu: " + soPhieu_331 + "|" +
         "Ngay muon: " + ngayMuon_331 + "|" +
         "Ngay tra: " + ngayTra_331 + "|" +
         "So hieu sach: " + soHieu_331 + "|");
    }    
    public boolean isTraCuoiThang() {
        return ngayTra_331.getDayOfMonth() == ngayTra_331.lengthOfMonth();
    }
}
