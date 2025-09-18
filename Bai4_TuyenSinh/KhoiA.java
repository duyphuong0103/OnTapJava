package Bai4_TuyenSinh;
public class KhoiA extends ThiSinh {
    private String mon1_331;
    private String mon2_331;
    private String mon3_331;
    public KhoiA() {
        super();
    }
    public KhoiA(String mon1_331, String mon2_331, String mon3_331) {
        this.mon1_331 = mon1_331;
        this.mon2_331 = mon2_331;
        this.mon3_331 = mon3_331;
    }
    public String getMon1_331() {
        return mon1_331;
    }
    public void setMon1_331(String mon1_331) {
        this.mon1_331 = mon1_331;
    }
    public String getMon2_331() {
        return mon2_331;
    }
    public void setMon2_331(String mon2_331) {
        this.mon2_331 = mon2_331;
    }
    public String getMon3_331() {
        return mon3_331;
    }
    public void setMon3_331(String mon3_331) {
        this.mon3_331 = mon3_331;
    }
    public void Xuat() {
        super.Xuat();
        System.out.println("|" + "To hop mon thi: " + mon1_331 + " - " + mon2_331 + " - " + mon3_331);
    }
    
}
