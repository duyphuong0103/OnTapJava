package Bai9_ThuVien;
import java.util.ArrayList;
public class QLThuVien extends TheMuon {
    private ArrayList<TheMuon> dsTheMuon_331;
    private static java.util.Scanner sc = new java.util.Scanner(System.in);
    public QLThuVien() {
        dsTheMuon_331 = new ArrayList<>();
    }
    public void NhapDS() {
        System.out.print("Nhap so luong the muon: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin the muon thu " + (i + 1) + ":");
            TheMuon tm = new TheMuon();
            tm.Nhap(sc);
            dsTheMuon_331.add(tm);
        }
    }
    public void HienThiDSTraCuoiThang() {
        System.out.println("Thong tin sinh vien tra sach cuoi thang:");
        for (TheMuon tm : dsTheMuon_331) {
            if (tm.isTraCuoiThang()) {
                tm.HienThi();
                System.out.println("----------------");
            }
        }
    }
    public static void main(String[] args) {
        QLThuVien qlTV = new QLThuVien();
        qlTV.NhapDS();
        System.out.println("----------------");
        qlTV.HienThiDSTraCuoiThang();
        sc.close();
    }
}
