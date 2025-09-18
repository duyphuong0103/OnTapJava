package Bai5_KhuPho;

import java.util.ArrayList;
import java.util.Scanner;

public class KhuPho {
private ArrayList<HoDan> dsHoDan;

    public KhuPho() {
        dsHoDan = new ArrayList<>();
    }
    public void Nhap(Scanner sc) {
        System.out.print("Nhap so ho dan trong khu pho: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin ho dan thu " + (i + 1) + ":");
            HoDan hoDan = new HoDan();
            hoDan.Nhap(sc);
            dsHoDan.add(hoDan);
        }
    }
    public void HienThiTho80() {
        System.out.println("-----DANH SACH NGUOI 80 TUOI TRO LEN-----");
        int count = 0;
        for (HoDan ho : dsHoDan) {
            for (Nguoi nguoi : ho.getList()) {
                if (nguoi.getTuoi() >= 80) {
                    System.out.println("Thanh vien cua ho dan: " + ho.getSoNha());
                    nguoi.HienThi();
                    System.out.println("--------------------");
                    count++;
                }
            }
        }
        if (count == 0) {
            System.out.println("Khong co nguoi nao 80 tuoi tro len.");    
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhuPho khuPho = new KhuPho();
        khuPho.Nhap(sc);
        khuPho.HienThiTho80();
    }
}
