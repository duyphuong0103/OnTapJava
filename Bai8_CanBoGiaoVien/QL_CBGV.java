package Bai8_CanBoGiaoVien;
import java.util.ArrayList;
public class QL_CBGV{
    private ArrayList<CBGV> dsCBGV_331;
    private static java.util.Scanner sc = new java.util.Scanner(System.in);
    public QL_CBGV() {
        dsCBGV_331 = new ArrayList<>();
    }
    public void NhapDS(java.util.Scanner sc) {
        System.out.print("Nhap so can bo giao vien: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin can bo giao vien thu " + (i + 1) + ":");
            CBGV cbgv = new CBGV();
            cbgv.Nhap(sc);
            dsCBGV_331.add(cbgv);
        }
    }
    public void TimKiemLuong(float luong) {
        for (CBGV cbgv : dsCBGV_331) {
            if (cbgv.getLuongThucLinh_331()>=luong) 
                cbgv.HienThi();
        }
    }
    public static void main(String[] args) {
        QL_CBGV qlCBGV = new QL_CBGV();
        qlCBGV.NhapDS(sc);
        System.out.println("Danh sach can bo giao vien co luong thuc linh >= 8000000:");
        qlCBGV.TimKiemLuong(8000000);
        sc.close();
    }
}
