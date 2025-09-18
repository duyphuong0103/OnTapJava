package Bai8_CanBoGiaoVien;

import java.util.ArrayList;
import java.util.Scanner;

public class CBGV extends Nguoi {
    protected float luongCung_331;
    protected float luongThuong_331;
    protected float Phat_331;
    protected float luongThucLinh_331;
    protected ArrayList<Nguoi> dsCBGV_331;
    public CBGV() {
        dsCBGV_331 = new ArrayList<>();
    }
    public CBGV(String hoTen_331, String ngaySinh_331, String queQuan_331, float luongCung_331,
            float luongThuong_331, float phat_331) {
        super(hoTen_331, ngaySinh_331, queQuan_331);
        this.luongCung_331 = luongCung_331;
        this.luongThuong_331 = luongThuong_331;
        Phat_331 = phat_331;
        this.luongThucLinh_331 = luongCung_331 + luongThuong_331 - Phat_331;
    }
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap luong cung: ");
        luongCung_331 = sc.nextFloat();
        System.out.print("Nhap luong thuong: ");
        luongThuong_331 = sc.nextFloat();
        System.out.print("Nhap so tien phat: ");
        Phat_331 = sc.nextFloat();
        sc.nextLine();
        luongThucLinh_331 = luongCung_331 + luongThuong_331 - Phat_331;
    }
    public void HienThi() {
        super.HienThi();
        System.out.println("Luong cung: " + luongCung_331 + "|" +
         "Luong thuong: " + luongThuong_331 + "|" +
         "So tien phat: " + Phat_331 + "|" +
         "Luong thuc linh: " + luongThucLinh_331);
    }
    public float getLuongThucLinh_331() {
        return luongThucLinh_331;
    }
}