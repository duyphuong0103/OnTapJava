package Bai7_HocSinh;
import java.util.ArrayList;
import java.util.Scanner;
public class HSHocSinh extends HocSinh {
    private static Scanner sc = new Scanner(System.in);
    private ArrayList<HocSinh> dsHS;
    public HSHocSinh() {
        dsHS = new ArrayList<>();
    }
    public void Nhap() {
        System.out.print("Nhap so hoc sinh: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin hoc sinh thu " + (i + 1) + ":");
            HocSinh hs = new HocSinh();
            hs.Nhap(sc);
            dsHS.add(hs);
        }
    }
    public void HienThiDanhSachLopA1() {
        System.out.println("Danh sach hoc sinh lop 10A1:");
        for (HocSinh hs : dsHS) {
            if (hs.getLop().equalsIgnoreCase("10A1"))
                hs.hienThi();
        }
    }
    public void HienThiHSDK() {
        System.out.println("Danh sach hoc sinh que Thai Nguyen va sinh nam 1985:");
        for (HocSinh hs : dsHS) {
            if (hs.getQueQuan().equalsIgnoreCase("Thai Nguyen")&& hs.getNamSinh() == 1985)
                hs.hienThi();
        }
    }
    public static void main(String[] args) {
        HSHocSinh qlHS = new HSHocSinh();
        qlHS.Nhap();
        System.out.println("----------------");
        qlHS.HienThiDanhSachLopA1();
        System.out.println("----------------");
        qlHS.HienThiHSDK();
    }
}
