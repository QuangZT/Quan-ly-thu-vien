
package qltv_demo;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


public abstract class Sach implements IDSach{
    String ma, nxb;
    Date ngayNhap;
    int soLuong;
    double donGia;

    public Sach() {
    }

    public Sach(String ma, String nxb, Date ngayNhap, int soLuong, double donGia) {
        this.ma = ma;
        this.nxb = nxb;
        this.ngayNhap = ngayNhap;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getNxb() {
        return nxb;
    }

    public void setNxb(String nxb) {
        this.nxb = nxb;
    }

    public Date getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(Date ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }
    static Date chuyenChuoi(String str){
        try {
            return new SimpleDateFormat("dd/MM/yyyy").parse(str);
        } catch (Exception e) {
            return null;
        }
    }
    static String chuyenNgay(Date s){
        return new SimpleDateFormat("dd/MM/yyyy").format(s);
    }

    @Override
    public String toString() {
        return ma+"\t"+nxb+"\t"+chuyenNgay(ngayNhap)+"\t"+soLuong+"\t"+donGia;
    }
    static String dinhDang(double d){
        DecimalFormat df = new DecimalFormat("###,###.0");
        return df.format(d);
    }

    
}
