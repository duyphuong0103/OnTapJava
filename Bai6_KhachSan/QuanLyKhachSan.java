package Bai6_KhachSan;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyKhachSan {
    private static Scanner sc= new Scanner(System.in);
    private ArrayList<KhachSan> dsKhachSan;

    public QuanLyKhachSan() {
        dsKhachSan = new ArrayList<>();
    }

    public void Nhap(){
        System.out.println("Nhap so luong khach hang: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin khach hang thu " + (i + 1) + ":");
            KhachSan ks = new KhachSan();
            ks.Nhap(sc);
            dsKhachSan.add(ks);
            System.out.println("-----------------------");
        }
    }
    public void HienThi() {
        System.out.println("Danh sach khach hang:");
        for (KhachSan ks : dsKhachSan) {
            System.out.println(ks);
        }
        System.out.println("-----------------------");
    }
    public void TinhTienPhong() {
        sc.nextLine();
        System.out.println("Nhap CMND khach hang tra phong:");
        String cmndCanTim = sc.nextLine();
        boolean tim = false;
        for (KhachSan ks : dsKhachSan) {
            if (ks.getKhachHang331().getcmnd().equals(cmndCanTim)) {
                double tienPhong = ks.ThanhTien();
                System.out.println("Tien phong cua khach hang " + ks.getKhachHang331().getTen() + " la: " + tienPhong);
                tim = true;
                break;
            }
        }
        if (!tim) {
            System.out.println("Khong tim thay khach hang voi CMND da nhap.");
        }
    }
    public static void main(String[] args) {
        QuanLyKhachSan qlks = new QuanLyKhachSan();
        int choice;
        do {
            System.out.println("------MENU------");
            System.out.println("1. Nhap thong tin khach");
            System.out.println("2. Hien thi thong tin khach");
            System.out.println("3. Tinh tien phong");
            System.out.println("4. Thoat");
            System.out.println("----------------");
            System.out.print("Nhap lua chon cua ban: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    qlks.Nhap();
                    break;
                case 2:
                    qlks.HienThi();
                    break;
                case 3:
                    qlks.TinhTienPhong();
                    break;
                case 4:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long thu lai.");
            }
        } while (choice != 4);
    }
}
