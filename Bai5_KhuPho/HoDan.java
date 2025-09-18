package Bai5_KhuPho;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class HoDan extends Nguoi {
	private int soNguoi_331;
	private int soNha_331;
	private ArrayList<Nguoi> list;
	public HoDan() {
		list = new ArrayList<>();
	}
	public HoDan(String hoTen, LocalDate ngaySinh, String ngheNghiep, int soNguoi_331, int soNha_331) {
		super(hoTen, ngaySinh, ngheNghiep);
		this.soNguoi_331 = soNguoi_331;
		this.soNha_331 = soNha_331;
	}
	public void Nhap(Scanner sc) {
		System.out.print("Nhap so nguoi: ");
		soNguoi_331 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap so nha: ");
		soNha_331 = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi_331; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			Nguoi nguoi = new Nguoi();
			nguoi.Nhap(sc);
			list.add(nguoi);
		}
	}
	public void HienThi() {
		System.out.println("So nguoi: " + soNguoi_331);
		System.out.println("So nha: " + soNha_331);
		System.out.println("Thong tin cua tung nguoi trong gia dinh:");
		int i = 1;
		for (Nguoi nguoi : list) {
			System.out.println("Nguoi thu " + (i++) + ":");
			nguoi.HienThi();
			System.out.println("--------------------");
		}
	}
	public ArrayList<Nguoi> getList() {
		return list;
	}
	public int getSoNguoi() {
		return soNguoi_331;
	}
    public int getSoNha() {
        return soNha_331;
    }

}
