package Bai3_TaiLieu;
public class Bao extends TaiLieu{
    private int ngayPhatHanh_331;
    public Bao(){
        super();
        ngayPhatHanh_331 = 0;
    }
    public Bao(String maTaiLieu_331, String tenNXB_331, int soBanPhatHanh_331, int ngayPhatHanh_331) {
        super(maTaiLieu_331, tenNXB_331, soBanPhatHanh_331);
        this.ngayPhatHanh_331 = ngayPhatHanh_331;
    }
    public int getNgayPhatHanh_331() {
        return ngayPhatHanh_331;
    }
    public void setNgayPhatHanh_331(int ngayPhatHanh_331) {
        this.ngayPhatHanh_331 = ngayPhatHanh_331;
    }
    @Override
    public void Nhap(java.util.Scanner sc){
        super.Nhap(sc);
        System.out.println("Nhap ngay phat hanh: ");
        ngayPhatHanh_331 = sc.nextInt();
        sc.nextLine();    }
    @Override
    public String toString() {
        return (super.toString() + "|" + "Ngay phat hanh: " + ngayPhatHanh_331 );
    }
}
