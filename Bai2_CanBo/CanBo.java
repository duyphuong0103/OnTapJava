package Bai2_CanBo;

import java.util.Scanner;

public class CanBo{
    protected String hoTen_331;
    protected String ngaySinh_331;
    protected String gioiTinh_331;
    protected String diaChi_331;

    public CanBo(){
        hoTen_331 = "";
        ngaySinh_331 = "";
        gioiTinh_331 = "";
        diaChi_331 = "";
    }

    public CanBo(String hoTen_331, String ngaySinh_331, String gioiTinh_331, String diaChi_331) {
        this.hoTen_331 = hoTen_331;
        this.ngaySinh_331 = ngaySinh_331;
        this.gioiTinh_331 = gioiTinh_331;
        this.diaChi_331 = diaChi_331;
    }

    public String getHoTen_331() {
        return hoTen_331;
    }

    public void setHoTen_331(String hoTen_331) {
        this.hoTen_331 = hoTen_331;
    }

    public String getNgaySinh_331() {
        return ngaySinh_331;
    }

    public void setNgaySinh_331(String ngaySinh_331) {
        this.ngaySinh_331 = ngaySinh_331;
    }

    public String getGioiTinh_331() {
        return gioiTinh_331;
    }

    public void setGioiTinh_331(String gioiTinh_331) {
        this.gioiTinh_331 = gioiTinh_331;
    }

    public String getDiaChi_331() {
        return diaChi_331;
    }

    public void setDiaChi_331(String diaChi_331) {
        this.diaChi_331 = diaChi_331;
    }
    
    public void Nhap(Scanner sc){
        System.out.print("Nhap ho ten: ");
        hoTen_331 = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        ngaySinh_331 = sc.nextLine();
        System.out.print("Nhap gioi tinh: ");
        gioiTinh_331 = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        diaChi_331 = sc.nextLine();
    }
    
    @Override
    public String toString() {
        return("Ho ten: " + hoTen_331 + "|" + "Ngay sinh: " + ngaySinh_331 + "|" +
                           "Gioi tinh: " + gioiTinh_331 + "|" +
                           "Dia chi: " + diaChi_331);
    }
}
