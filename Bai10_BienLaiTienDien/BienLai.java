package Bai10_BienLaiTienDien;
import java.util.Scanner;
public class BienLai {
    private KhachHang khachHang_331;
    private int chiSoCu_331;
    private int chiSoMoi_331;
    private int tienThanhToan_331;
    private static final int DON_GIA_331 = 750;
    public BienLai() {
    }
    public BienLai(KhachHang khachHang_331, int chiSoCu_331, int chiSoMoi_331, int tienThanhToan_331) {
        this.khachHang_331 = khachHang_331;
        this.chiSoCu_331 = chiSoCu_331;
        this.chiSoMoi_331 = chiSoMoi_331;
        this.tienThanhToan_331 = tienThanhToan_331;
    }
    public void Nhap(Scanner sc) {
        khachHang_331 = new KhachHang();
        khachHang_331.nhap(sc);
        System.out.print("Nhap chi so cu: ");
        chiSoCu_331 = sc.nextInt();
        System.out.print("Nhap chi so moi: ");
        chiSoMoi_331 = sc.nextInt();
        sc.nextLine(); 
        tienThanhToan_331 = (chiSoMoi_331 - chiSoCu_331) * DON_GIA_331;
    }
    public void hienThi() {
        khachHang_331.hienThi();
        System.out.println("Chi so cu: " + chiSoCu_331 + "| " + "Chi so moi: " + chiSoMoi_331 + 
        "| " + "Tien dien phai tra: " + tienThanhToan_331 + " VND");
    }
}
