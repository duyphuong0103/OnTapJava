package Bai4_TuyenSinh;

import java.util.Scanner;

public class ThiSinh {
    protected String soBaoDanh_331;
    protected String hoTen_331;
    protected String diaChi_331;
    protected String mucUuTien_331;
    public ThiSinh() {
    }
    public ThiSinh(String soBaoDanh_331, String hoTen_331, String diaChi_331, String mucUuTien_331) {
        this.soBaoDanh_331 = soBaoDanh_331;
        this.hoTen_331 = hoTen_331;
        this.diaChi_331 = diaChi_331;
        this.mucUuTien_331 = mucUuTien_331;
    }
    public String getSoBaoDanh_331() {
        return soBaoDanh_331;
    }
    public void setSoBaoDanh_331(String soBaoDanh_331) {
        this.soBaoDanh_331 = soBaoDanh_331;
    }
    public String getHoTen_331() {
        return hoTen_331;
    }
    public void setHoTen_331(String hoTen_331) {
        this.hoTen_331 = hoTen_331;
    }
    public String getDiaChi_331() {
        return diaChi_331;
    }
    public void setDiaChi_331(String diaChi_331) {
        this.diaChi_331 = diaChi_331;
    }
    public String getMucUuTien_331() {
        return mucUuTien_331;
    }
    public void setMucUuTien_331(String mucUuTien_331) {
        this.mucUuTien_331 = mucUuTien_331;
    }
    public void Nhap(Scanner sc){
        System.out.println("Nhap so bao danh: ");
        soBaoDanh_331 = sc.nextLine();
        System.out.println("Nhap ho ten: ");
        hoTen_331 = sc.nextLine();
        System.out.println("Nhap dia chi: ");
        diaChi_331 = sc.nextLine();
        System.out.println("Nhap muc uu tien: ");
        mucUuTien_331 = sc.nextLine();
    }
    public void Xuat() {
        System.out.print("So bao danh: " + soBaoDanh_331 + "|" + "Ho ten: " + hoTen_331 + "|" + "Dia chi: " + diaChi_331 + 
        "|" + "Muc uu tien: " + mucUuTien_331);
    }
}
