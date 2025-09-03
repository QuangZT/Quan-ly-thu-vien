
package qltv_demo;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author THANH QUANG
 */

public class QuanLyGUI extends javax.swing.JFrame {

    DefaultTableModel model;
    DanhSachSach dss;
    ButtonGroup bg;

    public QuanLyGUI() {
        initComponents();
        myInit();

    }

    void myInit() {
        setTitle("Chương trình quản lý thư viện");
        cbSach.setSelectedItem("Sách Giáo Khoa");
        setLocationRelativeTo(null);
        dss = new DanhSachSach();
        model = (DefaultTableModel) tbSach.getModel();
        tbSach.setModel(model);
        docFile();
        bg = new ButtonGroup();
        bg.add(radioMoi);
        bg.add(radioCu);
    }

    void themVaoTB(Sach s) {
        if (s instanceof SachGiaoKhoa) {
            model.addRow(new Object[]{s.getMa(), s.getNxb(), Sach.chuyenNgay(s.getNgayNhap()), s.getSoLuong(), Sach.dinhDang(s.getDonGia()), SachGiaoKhoa.chuyenTinhTrang(((SachGiaoKhoa) s).isTinhTrang()), " ", Sach.dinhDang(s.getThanhTien())});
        } else {
            SachThamKhao stk = (SachThamKhao) s;
            model.addRow(new Object[]{stk.getMa(), stk.getNxb(), Sach.chuyenNgay(stk.getNgayNhap()), stk.getSoLuong(), Sach.dinhDang(stk.getDonGia()), " ", ((SachThamKhao) stk).getThue(), Sach.dinhDang(s.getThanhTien())});
        }
    }

    void docFile() {
        dss.docFile("data.txt");
        inDS();
        tinhTong();
    }

    void inDS() {
        for (Sach s : dss.arr) {
            themVaoTB(s);
        }
    }

    public boolean checkID(String ma) {
        for (Sach s : dss.arr) {
            if (s.getMa().equalsIgnoreCase(ma)) {
                return true;
            }
        }
        return false;
    }

    void xoaTB() {
        int n = model.getRowCount();
        for (int i = n; i > 0; i--) {
            model.removeRow(i - 1);
        }

    }

    void tinhTong() {
        int n = tbSach.getRowCount();
        double t = 0;
        int d = 0;
        for (int i = 0; i < n; i++) {
            double thanhTien = Double.parseDouble(tbSach.getValueAt(i, 7).toString().replace(",", ""));
            int soLuong = Integer.parseInt(tbSach.getValueAt(i, 3).toString());
            t += thanhTien;
            d += soLuong;
        }
        lbTong.setText("Tổng sách: " + String.valueOf(d));
        lbThanhTien.setText("Thành tiền: " + String.valueOf(Sach.dinhDang(t)));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel5 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btThem = new javax.swing.JButton();
        btghiFile = new javax.swing.JButton();
        btinDS = new javax.swing.JButton();
        btCapNhat = new javax.swing.JButton();
        btXoa = new javax.swing.JButton();
        btTimKiem = new javax.swing.JButton();
        btSapXep = new javax.swing.JButton();
        cbLoai = new javax.swing.JComboBox<>();
        cbLoai1 = new javax.swing.JComboBox<>();
        btDSNXB = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lbSTK = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtNXB = new javax.swing.JTextField();
        txtNgayN = new javax.swing.JTextField();
        txtDonGia = new javax.swing.JTextField();
        txtThue = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtSoluong = new javax.swing.JTextField();
        cbSach = new javax.swing.JComboBox<>();
        radioMoi = new javax.swing.JRadioButton();
        radioCu = new javax.swing.JRadioButton();
        lbSGK = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbSach = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lbTong = new javax.swing.JLabel();
        lbThanhTien = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3), "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 18))); // NOI18N

        btThem.setText("Thêm mới");
        btThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btThemActionPerformed(evt);
            }
        });

        btghiFile.setText("Ghi File");
        btghiFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btghiFileActionPerformed(evt);
            }
        });

        btinDS.setText("In DS");
        btinDS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btinDSActionPerformed(evt);
            }
        });

        btCapNhat.setText("Cập nhật");
        btCapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCapNhatActionPerformed(evt);
            }
        });

        btXoa.setText("Xóa");
        btXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btXoaActionPerformed(evt);
            }
        });

        btTimKiem.setText("Tìm kiếm");
        btTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btTimKiemActionPerformed(evt);
            }
        });

        btSapXep.setText("Sắp xếp");
        btSapXep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btSapXepActionPerformed(evt);
            }
        });

        cbLoai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Sách Giáo Khoa", "Sách Tham Khảo" }));

        cbLoai1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đơn giá", "Số lượng", "Thành tiền" }));

        btDSNXB.setText("In DS theo NXB");
        btDSNXB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btDSNXBActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btTimKiem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btCapNhat, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btThem, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btghiFile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btXoa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(btDSNXB))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btinDS)
                        .addContainerGap())
                    .addComponent(cbLoai, 0, 132, Short.MAX_VALUE)
                    .addComponent(cbLoai1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btSapXep)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btThem)
                    .addComponent(btghiFile)
                    .addComponent(btinDS))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btCapNhat)
                    .addComponent(btXoa)
                    .addComponent(cbLoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btTimKiem)
                    .addComponent(btSapXep, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbLoai1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btDSNXB))
                .addContainerGap())
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 3), "Thông tin ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 18), new java.awt.Color(51, 51, 51))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Mã ID:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Loại sách: ");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Nhà xuất bản:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Ngày nhập:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Đơn giá:");

        lbSTK.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbSTK.setText("Thuế:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Số lượng:");

        cbSach.setMaximumRowCount(3);
        cbSach.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sách Giáo Khoa", "Sách Tham Khảo" }));
        cbSach.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbSachActionPerformed(evt);
            }
        });

        radioMoi.setText("Mới ");

        radioCu.setText("Cũ");

        lbSGK.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbSGK.setText("Tình trạng:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbSTK, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbSGK, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtThue, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(radioMoi)
                                .addGap(18, 18, 18)
                                .addComponent(radioCu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSoluong, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNgayN, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNXB, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbSach, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbSach, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNXB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNgayN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtSoluong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbSTK)
                    .addComponent(txtThue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbSGK)
                    .addComponent(radioMoi)
                    .addComponent(radioCu))
                .addGap(0, 5, Short.MAX_VALUE))
        );

        tbSach.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã sách", "Nhà xb", "Ngày nhập", "Số lượng", "Đơn giá", "Tình trạng", "Thuế", "Thành Tiền"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbSach.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbSachMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbSach);

        jPanel4.setBackground(new java.awt.Color(51, 153, 255));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("QUẢN LÝ THƯ VIỆN");
        jLabel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(386, 386, 386)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(17, 17, 17))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        lbTong.setBackground(new java.awt.Color(255, 255, 255));
        lbTong.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbTong.setText("Tổng:");

        lbThanhTien.setBackground(new java.awt.Color(255, 255, 255));
        lbThanhTien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbThanhTien.setText("Thành tiền:");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(lbTong, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbThanhTien, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbTong)
                .addComponent(lbThanhTien))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 612, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(30, Short.MAX_VALUE))
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btThemActionPerformed
        // TODO add your handling code here:    
        try {
            String ma = txtID.getText();
            if (checkID(ma) || ma.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Mã sách bị trùng");
            } else {
                String nxb = txtNXB.getText();
                Date ngayNhap = Sach.chuyenChuoi(txtNgayN.getText());
                int soLuong = Integer.parseInt(txtSoluong.getText());
                double donGia = Double.parseDouble(txtDonGia.getText());
                if (cbSach.getSelectedItem().equals("Sách Giáo Khoa")) {
                    boolean tinhTrang = (radioMoi.isSelected() ? true : false);
                    SachGiaoKhoa sgk = new SachGiaoKhoa(tinhTrang, ma, nxb, ngayNhap, soLuong, donGia);
                    dss.themVaoDS(sgk);
                    themVaoTB(sgk);
                } else if (cbSach.getSelectedItem().equals("Sách Tham Khảo")) {
                    double thue = Double.parseDouble(txtThue.getText());
                    SachThamKhao stk = new SachThamKhao(thue, ma, nxb, ngayNhap, soLuong, donGia);
                    dss.themVaoDS(stk);
                    themVaoTB(stk);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Bạn chưa nhập đủ dữ liệu!");
        }
        tinhTong();
    }//GEN-LAST:event_btThemActionPerformed

    private void cbSachActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbSachActionPerformed

        if (cbSach.getSelectedItem().equals("Sách Giáo Khoa")) {
            txtID.setText("SGK");
            lbSTK.setVisible(false);
            lbSGK.setVisible(true);
            txtThue.setVisible(false);
            radioMoi.setVisible(true);
            radioCu.setVisible(true);
        } else {
            txtID.setText("STK");
            lbSTK.setVisible(true);
            txtThue.setVisible(true);
            lbSGK.setVisible(false);
            radioMoi.setVisible(false);
            radioCu.setVisible(false);
        }
    }//GEN-LAST:event_cbSachActionPerformed

    private void btghiFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btghiFileActionPerformed

        dss.ghiFile("output.txt");
        File f = new File("output.txt");
        Desktop d = Desktop.getDesktop();
        if (f.exists()) {
            try {
                d.open(f);
            } catch (IOException ex) {
                Logger.getLogger(QuanLyGUI.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_btghiFileActionPerformed

    private void btinDSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btinDSActionPerformed
        String loai = cbLoai.getSelectedItem().toString();
        xoaTB();
        for (Sach s : dss.getDSTheoLoai(loai)) {
            themVaoTB(s);
        }
        JOptionPane.showMessageDialog(null, "Đã in danh sách!");
        tinhTong();
    }//GEN-LAST:event_btinDSActionPerformed

    private void btCapNhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCapNhatActionPerformed
        // TODO add your handling code here:
        int i = tbSach.getSelectedRow();
        if (i < 0) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn một Sách để cập nhật!");
            return;
        }
        Sach s = dss.arr.get(i);
        String maMoi = txtID.getText();
        if (!s.getMa().equals(maMoi) && (checkID(maMoi) || maMoi.isEmpty())) {
            JOptionPane.showMessageDialog(null, "Mã bị trùng hoặc trống!");
            return;
        }
        s.setMa(maMoi);
        try {
            s.setNxb(txtNXB.getText());
            s.setNgayNhap(Sach.chuyenChuoi(txtNgayN.getText()));
            s.setSoLuong(Integer.parseInt(txtSoluong.getText()));
            s.setDonGia(Double.parseDouble(txtDonGia.getText()));
            if (s instanceof SachGiaoKhoa) {
                ((SachGiaoKhoa) s).setTinhTrang(radioMoi.isSelected() ? true : false);
            } else {
                ((SachThamKhao) s).setThue(Double.parseDouble(txtThue.getText()));
            }
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
            xoaTB();
            themVaoTB(s);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Dữ liệu nhập không hợp lệ!");
        }
        tinhTong();
    }//GEN-LAST:event_btCapNhatActionPerformed

    private void tbSachMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbSachMouseClicked
        // TODO add your handling code here:
        int i = tbSach.getSelectedRow();
        if (evt.getClickCount() == 2) {
            if (model.getValueAt(i, 5).toString().equalsIgnoreCase("Mới")) {
                radioMoi.setSelected(true);
            } else {
                radioCu.setSelected(true);
            }
            if (model.getValueAt(i, 0).toString().contains("SGK")) {
                cbSach.setSelectedItem("Sách Giáo Khoa");
            } else {
                cbSach.setSelectedItem("Sách Tham Khảo");
                txtThue.setText(model.getValueAt(i, 6).toString());
            }
            txtID.setText(model.getValueAt(i, 0).toString());
            txtNXB.setText(model.getValueAt(i, 1).toString());
            txtNgayN.setText(model.getValueAt(i, 2).toString());
            txtSoluong.setText(model.getValueAt(i, 3).toString());
            txtDonGia.setText(model.getValueAt(i, 4).toString());

        }
    }//GEN-LAST:event_tbSachMouseClicked

    private void btXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btXoaActionPerformed
        // TODO add your handling code here:
        String maSach = JOptionPane.showInputDialog("Nhập mã Sách cần xóa!");
        if (dss.xoaSach(maSach)) {
            xoaTB();
            inDS();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } else {
            JOptionPane.showMessageDialog(null, "Không tìm thấy Sách");
        }
    }//GEN-LAST:event_btXoaActionPerformed

    private void btTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btTimKiemActionPerformed
        // TODO add your handling code here:
        String maSach = JOptionPane.showInputDialog("Nhập mã Sách cần tìm!");
        Sach s = dss.timKiem(maSach);
        if (s == null) {
            JOptionPane.showMessageDialog(null, "Không tìm thấy sách!");
        } else {
            xoaTB();
            themVaoTB(s);
        }
        tinhTong();
    }//GEN-LAST:event_btTimKiemActionPerformed

    private void btSapXepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSapXepActionPerformed
        // TODO add your handling code here:
        String loai = cbLoai1.getSelectedItem().toString();
        dss.sapXep(loai);
        xoaTB();
        for (Sach s : dss.arr) {
            themVaoTB(s);
        }
        JOptionPane.showMessageDialog(null, "Đã sắp xếp!");
    }//GEN-LAST:event_btSapXepActionPerformed

    private void btDSNXBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btDSNXBActionPerformed
        // TODO add your handling code here:
        String nxb = JOptionPane.showInputDialog("Nhập NXB cần tìm!");
        xoaTB();
        if (dss.getDSTheoNXB(nxb).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Không tìm thấy NXB!");
            return;
        }
        for (Sach s : dss.getDSTheoNXB(nxb)) {
            themVaoTB(s);
        }
        JOptionPane.showMessageDialog(null, "Đã in danh sách!");
    }//GEN-LAST:event_btDSNXBActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(QuanLyGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(QuanLyGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(QuanLyGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(QuanLyGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new QuanLyGUI().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btCapNhat;
    private javax.swing.JButton btDSNXB;
    private javax.swing.JButton btSapXep;
    private javax.swing.JButton btThem;
    private javax.swing.JButton btTimKiem;
    private javax.swing.JButton btXoa;
    private javax.swing.JButton btghiFile;
    private javax.swing.JButton btinDS;
    private javax.swing.JComboBox<String> cbLoai;
    private javax.swing.JComboBox<String> cbLoai1;
    private javax.swing.JComboBox<String> cbSach;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbSGK;
    private javax.swing.JLabel lbSTK;
    private javax.swing.JLabel lbThanhTien;
    private javax.swing.JLabel lbTong;
    private javax.swing.JRadioButton radioCu;
    private javax.swing.JRadioButton radioMoi;
    private javax.swing.JTable tbSach;
    private javax.swing.JTextField txtDonGia;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNXB;
    private javax.swing.JTextField txtNgayN;
    private javax.swing.JTextField txtSoluong;
    private javax.swing.JTextField txtThue;
    // End of variables declaration//GEN-END:variables
}
