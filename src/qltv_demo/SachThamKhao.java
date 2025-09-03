
package qltv_demo;

import java.util.Date;


public class SachThamKhao extends Sach{
    double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(double thue, String ma, String nxb, Date ngayNhap, int soLuong, double donGia) {
        super(ma, nxb, ngayNhap, soLuong, donGia);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }
    

    @Override
    public double getThanhTien() {
        return soLuong*donGia;
    }

    @Override
    public String toString() {
        return super.toString()+"\t"+thue;
    }
   
}
