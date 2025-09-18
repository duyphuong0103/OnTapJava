package Bai3_TaiLieu;

import java.util.Scanner;

public class TaiLieu {
    protected String maTaiLieu_331;
    protected String tenNXB_331;
    protected int soBanPhatHanh_331;
    public TaiLieu(){
        maTaiLieu_331 = "";
        tenNXB_331 = "";
        soBanPhatHanh_331 = 0;
    }
    public TaiLieu(String maTaiLieu_331, String tenNXB_331, int soBanPhatHanh_331) {
        this.maTaiLieu_331 = maTaiLieu_331;
        this.tenNXB_331 = tenNXB_331;
        this.soBanPhatHanh_331 = soBanPhatHanh_331;
    }

    public String getMaTaiLieu_331() {
        return maTaiLieu_331;
    }

    public void setMaTaiLieu_331(String maTaiLieu_331) {
        this.maTaiLieu_331 = maTaiLieu_331;
    }

    public String getTenNXB_331() {
        return tenNXB_331;
    }

    public void setTenNXB_331(String tenNXB_331) {
        this.tenNXB_331 = tenNXB_331;
    }

    public int getSoBanPhatHanh_331() {
        return soBanPhatHanh_331;
    }

    public void setSoBanPhatHanh_331(int soBanPhatHanh_331) {
        this.soBanPhatHanh_331 = soBanPhatHanh_331;
    }
    
    public void Nhap(Scanner sc){
        System.out.println("Nhap ma tai lieu: ");
        maTaiLieu_331 = sc.nextLine();
        System.out.println("Nhap ten NXB: ");
        tenNXB_331 = sc.nextLine();
        System.out.println("Nhap so ban phat hanh: ");
        soBanPhatHanh_331 = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public String toString() {
        return "Ma tai lieu: " + maTaiLieu_331 + "|" + "Ten NXB: " + tenNXB_331 + "|" + "So ban phat hanh: " + soBanPhatHanh_331;
    }
    
}
