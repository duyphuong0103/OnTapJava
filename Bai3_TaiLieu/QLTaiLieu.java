package Bai3_TaiLieu;

import java.util.ArrayList;
import java.util.Scanner;

public class QLTaiLieu {
    private ArrayList<TaiLieu> dsTaiLieu_331;
    private static Scanner sc = new java.util.Scanner(System.in);

    public QLTaiLieu(){
        dsTaiLieu_331 = new ArrayList<>();
    }

    public void ThemTaiLieu(){
        System.out.println("Nhap thong tin tai lieu moi:");
        int loaiTaiLieu;
        while (true) {
            System.out.println("Chon loai tai lieu can them:");
            System.out.println("1. Sach");
            System.out.println("2. Tap chi");
            System.out.println("3. Bao");
            System.out.print("Nhap lua chon: ");
            loaiTaiLieu = sc.nextInt();
            sc.nextLine();
            TaiLieu tl;
            switch (loaiTaiLieu) {
                case 1:
                    tl = new Sach();
                    break;
                case 2:
                    tl = new TapChi();
                    break;
                case 3:
                    tl = new Bao();
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
                    continue; 
            }
            tl.Nhap(sc);              
            dsTaiLieu_331.add(tl);    
            break;                    
        }
    }

    public void HienThiThongTin(){
        System.out.println("Danh sach tai lieu:");
        for(TaiLieu tl : dsTaiLieu_331){
            System.out.println(tl);
        }
    }

    public void TimKiemTheoLoai(){
        System.out.println("Chon loai tai lieu can tim kiem:");
        System.out.println("1. Sach");
        System.out.println("2. Tap chi");
        System.out.println("3. Bao");
        System.out.print("Nhap lua chon: ");
        int loaiTaiLieu = sc.nextInt();
        sc.nextLine();
        boolean tim = false;
        for(TaiLieu tl : dsTaiLieu_331){
            switch (loaiTaiLieu) {
                case 1:
                    if(tl instanceof Sach){
                        System.out.println(tl);
                        tim = true;
                    }
                    break;
                case 2:
                    if(tl instanceof TapChi){
                        System.out.println(tl);
                        tim = true;
                    }
                    break;
                case 3:
                    if(tl instanceof Bao){
                        System.out.println(tl);
                        tim = true;
                    }
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
                    return; 
            }
        }
        if(!tim){
            System.out.println("Khong tim thay tai lieu nao thuoc loai da chon.");
        }
    }

    public void TimKiemTheoMa(){
        System.out.print("Nhap ma tai lieu can tim: ");
        String maTaiLieuTim = sc.nextLine().trim();
        boolean tim = false;
        for(TaiLieu tl : dsTaiLieu_331){
            if(tl.getMaTaiLieu_331().equalsIgnoreCase(maTaiLieuTim)){
                System.out.println("Thong tin tai lieu tim duoc:");
                System.out.println(tl);
                tim = true;
                break; 
            }
        }
        if(!tim){
            System.out.println("Khong tim thay tai lieu co ma " + maTaiLieuTim);
        }
    }
    public static void main(String[] args) {
        QLTaiLieu qltl = new QLTaiLieu();
        int choice;
        do{
            System.out.println("-----MENU-----");
            System.out.println("1. Nhap thong tin tai lieu");
            System.out.println("2. Hien thi thong tin tai lieu");
            System.out.println("3. Tim kiem tai lieu theo loai");
            System.out.println("4. Tim kiem theo ma tai lieu");
            System.out.println("5. Thoat");
            System.out.print("Nhap lua chon: ");
            choice= sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    qltl.ThemTaiLieu();
                    break;
                case 2:
                    qltl.HienThiThongTin();
                    break;
                case 3:
                    qltl.TimKiemTheoLoai();
                    break;
                case 4:
                    qltl.TimKiemTheoMa();
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
            }
        }while (choice != 5); {
            
        }
    }
}
