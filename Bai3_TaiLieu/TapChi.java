package Bai3_TaiLieu;

public class TapChi extends TaiLieu{
    private int soPhatHanh_331;
    private int thangPhatHanh_331;

    public TapChi(){
        super();
        soPhatHanh_331 = 0;
        thangPhatHanh_331 = 0;
    }

    public TapChi(String maTaiLieu_331, String tenNXB_331, int soBanPhatHanh_331, int soPhatHanh_331, int thangPhatHanh_331) {
        super(maTaiLieu_331, tenNXB_331, soBanPhatHanh_331);
        this.soPhatHanh_331 = soPhatHanh_331;
        this.thangPhatHanh_331 = thangPhatHanh_331;
    }

    public int getSoPhatHanh_331() {
        return soPhatHanh_331;
    }

    public void setSoPhatHanh_331(int soPhatHanh_331) {
        this.soPhatHanh_331 = soPhatHanh_331;
    }

    public int getThangPhatHanh_331() {
        return thangPhatHanh_331;
    }

    public void setThangPhatHanh_331(int thangPhatHanh_331) {
        this.thangPhatHanh_331 = thangPhatHanh_331;
    }
    
    @Override
    public void Nhap(java.util.Scanner sc){
        super.Nhap(sc);
        System.out.println("Nhap so phat hanh: ");
        soPhatHanh_331 = sc.nextInt();
        System.out.println("Nhap thang phat hanh: ");
        thangPhatHanh_331 = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public String toString() {
        return (super.toString() + "|" + "So phat hanh: " + soPhatHanh_331 + "|" + "Thang phat hanh: " + thangPhatHanh_331);
    }
    
}
