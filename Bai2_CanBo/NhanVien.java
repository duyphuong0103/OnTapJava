package Bai2_CanBo;

public class NhanVien extends CanBo{
    private String congViec_331;
    public NhanVien(){
        super();
        congViec_331 = "";
    }
    public NhanVien(String hoTen_331, String ngaySinh_331, String gioiTinh_331, String diaChi_331, String congViec_331) {
        super(hoTen_331, ngaySinh_331, gioiTinh_331, diaChi_331);
        this.congViec_331 = congViec_331;
    }
    public String getCongViec_331() {
        return congViec_331;
    }
    public void setCongViec_331(String congViec_331) {
        this.congViec_331 = congViec_331;
    }
    public void Nhap(java.util.Scanner sc){
        super.Nhap(sc);
        System.out.print("Nhap cong viec: ");
        congViec_331 = sc.nextLine();
    }
    @Override
    public String toString() {
        return (super.toString() + "|" + "Cong viec: " + congViec_331);
    }
}
