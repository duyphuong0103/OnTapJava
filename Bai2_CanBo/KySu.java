package Bai2_CanBo;

public class KySu extends CanBo{
    private String nganhDaoTao_331;
    public KySu(){
        super();
        nganhDaoTao_331 = "";
    }
    public KySu(String hoTen_331, String ngaySinh_331, String gioiTinh_331, String diaChi_331, String nganhDaoTao_331) {
        super(hoTen_331, ngaySinh_331, gioiTinh_331, diaChi_331);
        this.nganhDaoTao_331 = nganhDaoTao_331;
    }
    public String getNganhDaoTao_331() {
        return nganhDaoTao_331;
    }
    public void setNganhDaoTao_331(String nganhDaoTao_331) {
        this.nganhDaoTao_331 = nganhDaoTao_331;
    }
    public void Nhap(java.util.Scanner sc){
        super.Nhap(sc);
        System.out.print("Nhap nganh dao tao: ");
        nganhDaoTao_331 = sc.nextLine();
    }
    @Override
    public String toString() {
        return (super.toString() + "|" + "Nganh dao tao: " + nganhDaoTao_331);
    }
}
