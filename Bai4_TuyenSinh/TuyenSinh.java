package Bai4_TuyenSinh;

import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    private ArrayList<ThiSinh> dsThiSinh_331;
    private static Scanner sc = new Scanner(System.in);
    public TuyenSinh() {
        dsThiSinh_331 = new ArrayList<>();
    }
    public void NhapThiSinh(Scanner sc){
        ThiSinh tsinh = null;
        int choice;
        System.out.println("Nhap so luong thi sinh: ");
        int n= sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n; i++) {
            System.out.println("Lua chon khoi (1.KhoiA; 2.KhoiB; 3.KhoiC): ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    tsinh = new KhoiA("Toan", "Ly", "Hoa");
                    break;
                case 2:
                    tsinh = new KhoiB("Toan", "Hoa", "Sinh");
                    break;
                case 3:
                    tsinh = new KhoiC("Van", "Su", "Dia");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
            tsinh.Nhap(sc);
            dsThiSinh_331.add(tsinh);
        }
    }

    public void hienThiDanhSach() {
		int n = dsThiSinh_331.size();
		for (int i = 0; i < n; i++) {
			System.out.println("Thi sinh thu " + (i + 1) + " la:");
			dsThiSinh_331.get(i).Xuat();
		}
	}

	// tim kiem thi sinh theo so bao danh
	public void timKiemThiSinh(String soBaoDanh) {
        boolean found = false;
		for (ThiSinh ts : dsThiSinh_331) {
            if (ts.getSoBaoDanh_331().equals(soBaoDanh)) {
				ts.Xuat();
                found = true;
                break;
            }
		}
        if (!found) {
                System.out.println("Khong tim thay thi sinh voi so bao danh: " + soBaoDanh);
		}
	}
    
    public static void main(String[] args) {
        TuyenSinh tuyenSinh = new TuyenSinh();
        int chon;
        do{
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhập thí sinh");
            System.out.println("2. Hiển thị danh sách thí sinh");
            System.out.println("3. Tìm kiếm theo SBD");
            System.out.println("0. Thoát");
            System.out.print("Lua chon cua ban: ");
            chon = sc.nextInt();
            sc.nextLine();
            switch(chon){
                case 1:
                    tuyenSinh.NhapThiSinh(sc);
                    break;
                case 2:
                    tuyenSinh.hienThiDanhSach();
                    break;
                case 3:
                    System.out.print("Nhap so bao danh can tim: ");
                    String soBaoDanh = sc.nextLine();
                    tuyenSinh.timKiemThiSinh(soBaoDanh);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        }while(chon !=0);
    }
}
