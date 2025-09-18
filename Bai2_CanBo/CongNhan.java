package Bai2_CanBo;

import java.util.Scanner;

public class CongNhan extends CanBo{
    private String bac_331;
    public CongNhan(){
        super();
        bac_331 = "";
    }
    public CongNhan(String hoTen_331, String ngaySinh_331, String gioiTinh_331, String diaChi_331, String bac_331) {
        super(hoTen_331, ngaySinh_331, gioiTinh_331, diaChi_331);
        this.bac_331 = bac_331;
    }
    public String getBac_331() {
        return bac_331;
    }
    public void setBac_331(String bac_331) {
        this.bac_331 = bac_331;
    }
    public void Nhap(Scanner sc){
        super.Nhap(sc);
        System.out.print("Nhap bac: ");
        bac_331 = sc.nextLine();
    }
    @Override
    public String toString() {
        return (super.toString() + "|" + "Bac: " + bac_331);
    }
}
