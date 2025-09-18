package Bai1_PhanSo;

import java.util.Scanner;

public class TestPS {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        PhanSo ps1 = new PhanSo();
        PhanSo ps2 = new PhanSo();
        PhanSo psTong = new PhanSo();
        int choice;
        do {
            System.out.println("------MENU------");
            System.out.println("1. Nhap 2 phan so");
            System.out.println("2. Cong 2 phan so");
            System.out.println("3. Tru 2 phan so");
            System.out.println("4. Nhan 2 phan so");
            System.out.println("5. Chia 2 phan so");
            System.out.println("6. Rut gon phan so");   
            System.out.println("7. Kiem tra toi gian");
            System.out.println("8. Tim UCLN cua 2 so nguyen");
            System.out.println("9. Thoat");
            System.out.println("----------------");
            System.out.print("Nhap lua chon cua ban: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    ps1.NhapPS(sc);
                    ps2.NhapPS(sc);
                    break;
                case 2:
                    psTong= ps1.CongPS(ps2); 
                    System.out.println("Tong 2 phan so la: ");
                    psTong.HienThiPS();
                    break;
                case 3:
                    psTong= ps1.TruPS(ps2); 
                    System.out.println("Hieu 2 phan so la: ");
                    psTong.HienThiPS();
                    break;
                case 4:
                    psTong= ps1.NhanPS(ps2);
                    System.out.println("Tich 2 phan so la: ");
                    psTong.HienThiPS();
                    break;
                case 5:
                    psTong= ps1.ChiaPS(ps2);
                    System.out.println("Thuong 2 phan so la: ");
                    psTong.HienThiPS();
                    break;
                case 6:
                    System.out.println("Phan so rut gon cua phan so 1 la: ");
                    ps1.RutGonPS().HienThiPS();
                    System.out.println("Phan so rut gon cua phan so 2 la: ");
                    ps2.RutGonPS().HienThiPS();
                    break;
                case 7:
                    if(ps1.CheckToiGian()){
                        System.out.println("Phan so 1 da toi gian");
                    } else {
                        System.out.println("Phan so 1 chua toi gian");
                    }
                    if(ps2.CheckToiGian()){
                        System.out.println("Phan so 2 da toi gian");
                    } else {
                        System.out.println("Phan so 2 chua toi gian");
                    }
                    break;
                case 8:
                    System.out.print("Nhap so nguyen thu nhat: ");  
                    int a = sc.nextInt();
                    System.out.print("Nhap so nguyen thu hai: ");
                    int b = sc.nextInt();
                    System.out.println("UCLN cua " + a + " va " + b + " la: " + ps1.UCLN(a, b));
                    break;
                case 9:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long thu lai.");
            }
        } while (choice != 9);
    }
    
}
