package Bai2_CanBo;
import java.util.ArrayList;
import java.util.Scanner;
public class QLCanBo {
    private static Scanner sc = new java.util.Scanner(System.in);
    private ArrayList<CanBo> dsCanBo_331;
    public QLCanBo(){
        dsCanBo_331 = new ArrayList<CanBo>();
    }   
    public void Nhap(){
        System.out.print("Nhap so luong can bo: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            System.out.println("Nhap thong tin can bo thu " + (i+1) + ": ");
            int loaiCanBo;
            while (true) {
                System.out.print("Chon loai can bo (1. Cong Nhan, 2. Ky Su, 3. Nhan Vien): ");
                loaiCanBo = sc.nextInt();
                sc.nextLine();
                CanBo cb;
                switch(loaiCanBo){
                    case 1:
                        cb = new CongNhan();
                        break;
                    case 2:
                        cb = new KySu();
                        break;
                    case 3:
                        cb = new NhanVien();
                        break;
                    default:
                        System.out.println("Lua chon khong hop le. Vui long chon lai!");
                        continue;
                }
                cb.Nhap(sc);
                dsCanBo_331.add(cb);
                break;
            }
        }
    }
    public void TimKiem(){
        System.out.println("Nhap ten can tim: ");
        String tenCanTim = sc.nextLine().trim();
        boolean tim = false;
        for(CanBo cb : dsCanBo_331){
            if(cb.getHoTen_331().contains(tenCanTim)){
                System.out.println("Thong tin tim duoc:");
                System.out.println(cb);
                tim = true;
            }
        }
        if(!tim){
            System.out.println("Khong tim thay can bo co ten " + tenCanTim);
        }
    }
    public void HienThi(){
        System.out.println("Danh sach can bo: ");
        for(CanBo cb : dsCanBo_331){
            System.out.println(cb);
        }
    }
    public static void main(String[] args) {
        QLCanBo qlcb = new QLCanBo();
        int choice;
        do{
            System.out.println("-----MENU-----");
            System.out.println("1. Nhap thong tin can bo");
            System.out.println("2. Tim kiem thong tin can bo theo ten");
            System.out.println("3. Hien thi thong tin can bo");
            System.out.println("4. Thoat");
            System.out.println("--------------");
            System.out.print("Nhap lua chon cua ban: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    qlcb.Nhap();
                    break;
                case 2:
                    qlcb.TimKiem();
                    break;
                case 3:
                    qlcb.HienThi();
                    break;
                case 4:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai!");
            }
        }while(choice != 4);
    }
}
