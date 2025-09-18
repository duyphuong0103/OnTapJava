package Bai3_TaiLieu;
public class Sach extends TaiLieu{
    private String tenTacGia_331;
    private int soTrang_331;
    public Sach(){
        super();
        tenTacGia_331 = "";
        soTrang_331 = 0;
    }
    public Sach(String maTaiLieu_331, String tenNXB_331, int soBanPhatHanh_331, String tenTacGia_331, int soTrang_331) {
        super(maTaiLieu_331, tenNXB_331, soBanPhatHanh_331);
        this.tenTacGia_331 = tenTacGia_331;
        this.soTrang_331 = soTrang_331;
    }
    public String getTenTacGia_331() {
        return tenTacGia_331;
    }
    public void setTenTacGia_331(String tenTacGia_331) {
        this.tenTacGia_331 = tenTacGia_331;
    }
    public int getSoTrang_331() {
        return soTrang_331;
    }
    public void setSoTrang_331(int soTrang_331) {
        this.soTrang_331 = soTrang_331;
    }
    @Override
    public void Nhap(java.util.Scanner sc){
        super.Nhap(sc);
        System.out.println("Nhap ten tac gia: ");
        tenTacGia_331 = sc.nextLine();
        System.out.println("Nhap so trang: ");
        soTrang_331 = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public String toString() {
        return (super.toString() + "|" + "Ten tac gia: " 
        + tenTacGia_331 + "|" + "So trang: " + soTrang_331);
    }
    
}
