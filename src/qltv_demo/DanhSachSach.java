
package qltv_demo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Date;


public class DanhSachSach {

    ArrayList<Sach> arr = new ArrayList<>();

    void themVaoDS(Sach s) {
        arr.add(s);
    }

    void docFile(String tenFile) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(tenFile));
            String line = "";
            while (true) {
                line = br.readLine();
                if (line == null) {
                    break;
                }
                String[] s = line.split(",");
                String ma = s[0];
                String nxb = s[1];
                Date ngayNhap = Sach.chuyenChuoi(s[2]);
                int soLuong = Integer.parseInt(s[3]);
                double donGia = Double.parseDouble(s[4]);
                if (s[0].contains("SGK")) {
                    boolean tinhTrang = SachGiaoKhoa.checkTinhTrang(s[5]);
                    SachGiaoKhoa sgk = new SachGiaoKhoa(tinhTrang, ma, nxb, ngayNhap, soLuong, donGia);
                    themVaoDS(sgk);
                } else {
                    double thue = Double.parseDouble(s[6]);
                    SachThamKhao stk = new SachThamKhao(thue, ma, nxb, ngayNhap, soLuong, donGia);
                    themVaoDS(stk);
                }
            }
            br.close();
        } catch (Exception e) {
        }
    }

    void ghiFile(String tenFile) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));
            for (Sach s : arr) {
                bw.write(s.toString());
                bw.newLine();

            }
            bw.close();
        } catch (Exception e) {
        }
    }

    ArrayList<Sach> getDSTheoLoai(String loaiSach) {
        ArrayList<Sach> b = new ArrayList<>();
        if (loaiSach.equalsIgnoreCase("Sách Giáo Khoa")) {
            for (Sach s : arr) {
                if (s instanceof SachGiaoKhoa) {
                    b.add(s);
                }
            }
        }
        if (loaiSach.equalsIgnoreCase("Sách Tham Khảo")) {
            for (Sach s : arr) {
                if (s instanceof SachThamKhao) {
                    b.add(s);
                }
            }
        }
        if (loaiSach.equalsIgnoreCase("Tất cả")) {
            for (Sach s : arr) {
                b.add(s);
            }
        }
        return b;
    }

    boolean xoaSach(String maSach) {
        for (Sach s : arr) {
            if (s.getMa().equalsIgnoreCase(maSach)) {
                arr.remove(s);
                return true;
            }
        }
        return false;
    }

    Sach timKiem(String maSach) {
        for (Sach s : arr) {
            if (s.getMa().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    void sapXep(String loai) {
        if (loai.equalsIgnoreCase("Đơn giá")) {
            for (int i = 0; i < arr.size() - 1; i++) {
                for (int j = i + 1; j < arr.size(); j++) {
                    if (arr.get(i).getDonGia() < arr.get(j).getDonGia()) {
                        Sach s =  arr.get(i);
                        arr.set(i, arr.get(j));
                        arr.set(j, s);
                    }
                }

            }
        }
        if (loai.equalsIgnoreCase("Số lượng")) {
            for (int i = 0; i < arr.size() - 1; i++) {
                for (int j = i + 1; j < arr.size(); j++) {
                    if (arr.get(i).getSoLuong() < arr.get(j).getSoLuong()) {
                        Sach s = arr.get(i);
                        arr.set(i, arr.get(j));
                        arr.set(j, s);
                    }
                }
            }
        }
        if (loai.equalsIgnoreCase("Thành tiền")) {
            for (int i = 0; i < arr.size() - 1; i++) {
                for (int j = i + 1; j < arr.size(); j++) {
                    if (arr.get(i).getThanhTien() < arr.get(j).getThanhTien()) {
                        Sach s =  arr.get(i);
                        arr.set(i, arr.get(j));
                        arr.set(j, s);
                    }
                }

            }
        }
    }

    ArrayList<Sach> getDSTheoNXB(String nxb) {
        ArrayList<Sach> b = new ArrayList<>();
        for (Sach s : arr) {
            if (s.getNxb().equalsIgnoreCase(nxb)) {
                b.add(s);
            }
        }
        return b;
    }

}
