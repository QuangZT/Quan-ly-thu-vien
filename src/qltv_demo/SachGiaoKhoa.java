
package qltv_demo;

import java.util.Date;


public class SachGiaoKhoa extends Sach{
    boolean tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(boolean tinhTrang, String ma, String nxb, Date ngayNhap, int soLuong, double donGia) {
        super(ma, nxb, ngayNhap, soLuong, donGia);
        this.tinhTrang = tinhTrang;
    }

    public boolean isTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(boolean tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    
    @Override
    public double getThanhTien() {
        if(chuyenTinhTrang(tinhTrang).equalsIgnoreCase("Mới")){
            return soLuong*donGia;
        }else{
            return soLuong*donGia*0.5;
        }
    }
    static String chuyenTinhTrang(boolean tinhTrang) {
        if (tinhTrang) {
            return "Mới";
        }
        return "Cũ";

    }

    static boolean checkTinhTrang(String tinhTrang) {
        if (tinhTrang.equalsIgnoreCase("Mới")) {
            return true;
        }
        return false;
    }
      @Override
    public String toString() {
        return super.toString()+"\t"+chuyenTinhTrang(tinhTrang);
    }

}
