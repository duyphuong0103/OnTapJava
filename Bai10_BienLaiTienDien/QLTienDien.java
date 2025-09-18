package Bai10_BienLaiTienDien;
import java.util.ArrayList;
import java.util.Scanner;
public class QLTienDien {
    private ArrayList<BienLai> dsBienLai_331;
    public static Scanner sc = new Scanner(System.in);
    public QLTienDien() {
        dsBienLai_331 = new ArrayList<>();
    }
    public void NhapDS(Scanner sc) {
        System.out.print("Nhap so luong ho su dung dien: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin ho thu " + (i + 1) + ":");
            BienLai bl = new BienLai();
            bl.Nhap(sc);
            dsBienLai_331.add(bl);
        }
    }
    public void HienThiDS() {
        System.out.println("Thong tin bien lai tien dien:");
        for (BienLai bl : dsBienLai_331) {
            bl.hienThi();
            System.out.println("----------------");
        }
    }
    public static void main(String[] args) {
        QLTienDien qlTD = new QLTienDien();
        qlTD.NhapDS(sc);
        System.out.println("----------------");
        qlTD.HienThiDS();
        sc.close();
    }
}
