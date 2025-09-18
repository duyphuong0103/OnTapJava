package Bai1_PhanSo;

import java.util.Scanner;

public class PhanSo {
    private int tuSo_331;
    private int mauSo_331;

    public PhanSo(){
        tuSo_331 = 0;
        mauSo_331 = 1;
    }

    public PhanSo(int tuSo_331, int mauSo_331) {
        this.tuSo_331 = tuSo_331;
        this.mauSo_331 = mauSo_331;
    }

    public int getTuSo() {
        return tuSo_331;
    }

    public void setTuSo(int tuSo_331) {
        this.tuSo_331 = tuSo_331;
    }

    public int getMauSo() {
        return mauSo_331;
    }

    public void setMauSo_331(int mauSo_331) {
        this.mauSo_331 = mauSo_331;
    }   

    public void NhapPS(Scanner sc) {
        System.out.print("Nhap tu so: ");
        tuSo_331 = sc.nextInt();
        do {
            System.out.print("Nhap mau so: ");
            mauSo_331 = sc.nextInt();
            if (mauSo_331 == 0) {
                System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
            }
        } while (mauSo_331 == 0);
    }

    public void HienThiPS() {
        if (tuSo_331 * mauSo_331 < 0) {
            System.out.println("-" + Math.abs(tuSo_331) + "/" + Math.abs(mauSo_331));
        } else {
            System.out.println(Math.abs(tuSo_331) + "/" + Math.abs(mauSo_331));
        }
    }

    public int UCLN(int a, int b) {
        int r = a % b;
		while (r != 0) {
			a = b;
			b = r;
			r = a % b;
		}
		return b;
    }

    public boolean CheckToiGian(){
        return UCLN(Math.abs(tuSo_331), Math.abs(mauSo_331)) == 1;
    }

    public PhanSo RutGonPS(){
        int ucln = UCLN(Math.abs(tuSo_331), Math.abs(mauSo_331));
        return new PhanSo(tuSo_331 / ucln, mauSo_331 / ucln);
    }

    public PhanSo CongPS(PhanSo ps2){
        int a, b;
        a = tuSo_331 * ps2.mauSo_331 + ps2.tuSo_331 * mauSo_331;
        b = mauSo_331 * ps2.mauSo_331;
        return new PhanSo(a, b).RutGonPS();
    }

    public PhanSo TruPS(PhanSo ps2){
        int a, b;
        a = tuSo_331 * ps2.mauSo_331 - ps2.tuSo_331 * mauSo_331;
        b = mauSo_331 * ps2.mauSo_331;
        return new PhanSo(a, b).RutGonPS();
    }

    public PhanSo NhanPS(PhanSo ps2){
        int a, b;
        a = tuSo_331 * ps2.tuSo_331;
        b = mauSo_331 * ps2.mauSo_331;
        return new PhanSo(a, b).RutGonPS();
    }

    public PhanSo ChiaPS(PhanSo ps2){
        int a, b;
        a = tuSo_331 * ps2.mauSo_331;
        b = mauSo_331 * ps2.tuSo_331;
        return new PhanSo(a, b).RutGonPS();
    }
     
}
