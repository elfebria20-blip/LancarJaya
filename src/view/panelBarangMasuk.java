/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import model.modelBarangMasuk;
import model.modelDataBarang;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.Color;

/**
 *
 * @author macproi52019
 */
public class panelBarangMasuk extends javax.swing.JPanel {

    private modelBarangMasuk modelMasuk = new modelBarangMasuk();
    private modelDataBarang modelBarang = new modelDataBarang();

    private List<modelDataBarang> daftarBarang = new ArrayList<>();

// ID pengguna yang sedang login
    private String idPengguna;

    private String noBarangMasukDipilih;

    /**
     * Creates new form PanelTransaksi
     */
    public panelBarangMasuk(String idPengguna) {
        initComponents();

        tSatuan.setEditable(false);
        tSatuan.setBackground(Color.WHITE);
        tSatuan.setForeground(Color.BLACK);
        tSatuan.setDisabledTextColor(Color.BLACK);
        tSatuan.setOpaque(true);

        tHargaTotal.setEditable(false);
        tHargaTotal.setBackground(Color.WHITE);
        tHargaTotal.setForeground(Color.BLACK);
        tHargaTotal.setDisabledTextColor(Color.BLACK);
        tHargaTotal.setOpaque(true);

        this.idPengguna = idPengguna;

        tTanggal.setDate(new java.util.Date());

        loadBarang();
        loadTable();

        tblRiwayatBarangMasuk.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pilihRiwayatBarangMasuk();
            }
        });

        cBarang.addActionListener(e -> pilihBarang());

        btnBatal.addActionListener(e -> resetForm());
        tJumlah.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                hitungHargaTotal();
            }
        });

        tHargaBeli.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                hitungHargaTotal();
            }
        });

        tHargaTotal.setEditable(false);
    }

    private void loadBarang() {

        daftarBarang = modelBarang.tampilSemua();

        cBarang.removeAllItems();

        for (modelDataBarang barang : daftarBarang) {
            cBarang.addItem(barang.getNama_barang());
        }

        if (!daftarBarang.isEmpty()) {
            pilihBarang();
        }
    }

    private void pilihBarang() {
        String nama = (String) cBarang.getSelectedItem();

        if (nama == null) {
            return;
        }

        for (modelDataBarang barang : daftarBarang) {
            if (barang.getNama_barang().equals(nama)) {

                tSatuan.setText(barang.getSatuan());
                tSatuan.setEditable(false);

                tHargaBeli.setText(
                        barang.getHarga_beli().toPlainString()
                );

                break;
            }
        }
    }

    private void loadTable() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("No. Barang Masuk");
        model.addColumn("Tanggal");
        model.addColumn("Barang");
        model.addColumn("Jumlah");
        model.addColumn("Harga Beli");
        model.addColumn("Satuan");

        List<modelBarangMasuk> daftar = modelMasuk.tampilSemua();

        SimpleDateFormat format
                = new SimpleDateFormat("dd-MM-yyyy");

        for (modelBarangMasuk barang : daftar) {

            String namaBarang = "";

            for (modelDataBarang data : daftarBarang) {
                if (data.getKode_barang().equals(barang.getKode_barang())) {
                    namaBarang = data.getNama_barang();
                    break;
                }
            }

            model.addRow(new Object[]{
                barang.getNo_barang_masuk(),
                format.format(barang.getTanggal_masuk()),
                namaBarang,
                barang.getJumlah(),
                barang.getHarga_beli(),
                barang.getSatuan()
            });
        }

        tblRiwayatBarangMasuk.setModel(model);

        // Sembunyikan kolom nomor barang masuk
        tblRiwayatBarangMasuk.getColumnModel()
                .getColumn(0).setMinWidth(0);

        tblRiwayatBarangMasuk.getColumnModel()
                .getColumn(0).setMaxWidth(0);

        tblRiwayatBarangMasuk.getColumnModel()
                .getColumn(0).setWidth(0);
    }

    private void pilihRiwayatBarangMasuk() {

        int baris = tblRiwayatBarangMasuk.getSelectedRow();

        if (baris == -1) {
            return;
        }

        int barisModel = tblRiwayatBarangMasuk.convertRowIndexToModel(baris);

        noBarangMasukDipilih = tblRiwayatBarangMasuk
                .getModel().getValueAt(barisModel, 0).toString();

        for (modelBarangMasuk barang : modelMasuk.tampilSemua()) {

            if (barang.getNo_barang_masuk().equals(noBarangMasukDipilih)) {

                tTanggal.setDate(barang.getTanggal_masuk());
                cBarang.setSelectedItem(
                        cariNamaBarang(barang.getKode_barang())
                );
                tJumlah.setText(String.valueOf(barang.getJumlah()));
                tHargaBeli.setText(barang.getHarga_beli().toPlainString());
                tSatuan.setText(barang.getSatuan());

                hitungHargaTotal();

                lblCatatBarangMasuk.setText("Ubah Barang Masuk");
                btnSimpan.setText("Simpan Perubahan");

                break;
            }
        }
    }

    private String cariNamaBarang(String kodeBarang) {

        for (modelDataBarang barang : daftarBarang) {

            if (barang.getKode_barang().equals(kodeBarang)) {
                return barang.getNama_barang();
            }
        }

        return null;
    }

    private void simpanBarangMasuk() {

        try {

            if (cBarang.getSelectedItem() == null
                    || tTanggal.getDate() == null
                    || tJumlah.getText().trim().isEmpty()
                    || tHargaBeli.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Semua data harus diisi!"
                );
                return;
            }

            int jumlah = Integer.parseInt(tJumlah.getText().trim());

            BigDecimal harga = new BigDecimal(
                    tHargaBeli.getText().trim()
            );

            if (jumlah <= 0 || harga.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Jumlah dan harga beli harus lebih dari 0!"
                );
                return;
            }

            String nama = cBarang.getSelectedItem().toString();

            modelDataBarang barangDipilih = null;

            for (modelDataBarang barang : daftarBarang) {
                if (barang.getNama_barang().equals(nama)) {
                    barangDipilih = barang;
                    break;
                }
            }

            if (barangDipilih == null) {
                return;
            }

            modelMasuk.setTanggal_masuk(tTanggal.getDate());
            modelMasuk.setKode_barang(barangDipilih.getKode_barang());
            modelMasuk.setUsername(idPengguna);
            modelMasuk.setJumlah(jumlah);
            modelMasuk.setSatuan(barangDipilih.getSatuan());
            modelMasuk.setHarga_beli(harga);

            if (modelMasuk.tambah()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Barang masuk berhasil disimpan!"
                );

                loadBarang();
                loadTable();
                resetForm();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menyimpan barang masuk!"
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Jumlah dan harga beli harus berupa angka!"
            );
        }
    }

    private void ubahBarangMasuk() {
        try {
            if (tTanggal.getDate() == null
                    || cBarang.getSelectedItem() == null
                    || tJumlah.getText().trim().isEmpty()
                    || tHargaBeli.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Lengkapi semua data terlebih dahulu!");
                return;
            }

            int jumlah = Integer.parseInt(tJumlah.getText().trim());
            BigDecimal harga = new BigDecimal(
                    tHargaBeli.getText().trim()
            );

            if (jumlah <= 0 || harga.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Jumlah dan harga beli harus lebih dari 0!");
                return;
            }

            String nama = cBarang.getSelectedItem().toString();
            modelDataBarang barangDipilih = null;

            for (modelDataBarang barang : daftarBarang) {
                if (barang.getNama_barang().equals(nama)) {
                    barangDipilih = barang;
                    break;
                }
            }

            if (barangDipilih == null) {
                JOptionPane.showMessageDialog(this,
                        "Barang tidak ditemukan!");
                return;
            }

            modelMasuk.setNo_barang_masuk(noBarangMasukDipilih);
            modelMasuk.setTanggal_masuk(tTanggal.getDate());
            modelMasuk.setKode_barang(barangDipilih.getKode_barang());
            modelMasuk.setUsername(idPengguna);
            modelMasuk.setJumlah(jumlah);
            modelMasuk.setSatuan(barangDipilih.getSatuan());
            modelMasuk.setHarga_beli(harga);

            if (modelMasuk.ubah()) {
                JOptionPane.showMessageDialog(this,
                        "Data barang masuk berhasil diubah!");

                loadBarang();
                loadTable();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Data barang masuk gagal diubah!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Jumlah dan harga beli harus berupa angka!");
        }
    }

    private void resetForm() {
        noBarangMasukDipilih = null;

        tTanggal.setDate(new java.util.Date());
        tJumlah.setText("");
        tHargaBeli.setText("");
        tSatuan.setText("");
        tHargaTotal.setText("");

        if (cBarang.getItemCount() > 0) {
            cBarang.setSelectedIndex(0);
        }

        lblCatatBarangMasuk.setText("Catat Barang Masuk");
        btnSimpan.setText("Simpan");

        tblRiwayatBarangMasuk.clearSelection();
    }

    private void hitungHargaTotal() {
        try {
            int jumlah = Integer.parseInt(tJumlah.getText().trim());
            BigDecimal harga = new BigDecimal(tHargaBeli.getText().trim());

            BigDecimal total = harga.multiply(BigDecimal.valueOf(jumlah));

            tHargaTotal.setText(total.toPlainString());

        } catch (NumberFormatException e) {
            tHargaTotal.setText("0");
        }
    }

    private void hapusBarangMasuk() {

        int baris = tblRiwayatBarangMasuk.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data barang masuk yang ingin dihapus!"
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data barang masuk ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            int barisModel = tblRiwayatBarangMasuk
                    .convertRowIndexToModel(baris);

            noBarangMasukDipilih = tblRiwayatBarangMasuk
                    .getModel()
                    .getValueAt(barisModel, 0)
                    .toString();

            modelMasuk.setNo_barang_masuk(noBarangMasukDipilih);
            modelMasuk.setUsername(idPengguna);

            if (modelMasuk.hapus()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Data barang masuk berhasil dihapus!"
                );

                loadBarang();
                loadTable();
                resetForm();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menghapus data barang masuk!"
                );
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        containerDaftarBarang = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        lblJudulDaftar = new javax.swing.JLabel();
        panelIsiBarang = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRiwayatBarangMasuk = new javax.swing.JTable();
        containerKeranjang = new javax.swing.JPanel();
        keranjangIsi = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblCatatBarangMasuk = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        tTanggal = new com.toedter.calendar.JDateChooser();
        jLabel4 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        cBarang = new javax.swing.JComboBox<>();
        jPanel11 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        tJumlah = new javax.swing.JTextField();
        jPanel13 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        tHargaBeli = new javax.swing.JTextField();
        lblRupiahBarang1 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        tSatuan = new javax.swing.JTextField();
        jPanel15 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        tHargaTotal = new javax.swing.JTextField();
        lblRupiahBarang2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(252, 249, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setMinimumSize(new java.awt.Dimension(1075, 639));

        containerDaftarBarang.setBackground(new java.awt.Color(255, 255, 255));
        containerDaftarBarang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));
        containerDaftarBarang.setMinimumSize(new java.awt.Dimension(376, 92));
        containerDaftarBarang.setPreferredSize(new java.awt.Dimension(339, 99));
        containerDaftarBarang.setLayout(new java.awt.BorderLayout());

        headerPanel.setBackground(new java.awt.Color(255, 255, 255));
        headerPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        headerPanel.setMinimumSize(new java.awt.Dimension(125, 25));
        headerPanel.setOpaque(false);
        headerPanel.setPreferredSize(new java.awt.Dimension(500, 55));
        headerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblJudulDaftar.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        lblJudulDaftar.setForeground(new java.awt.Color(24, 26, 46));
        lblJudulDaftar.setText("Riwayat Barang Masuk");
        lblJudulDaftar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblJudulDaftar.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 16, 1, 1));
        lblJudulDaftar.setMaximumSize(new java.awt.Dimension(125, 24));
        lblJudulDaftar.setMinimumSize(new java.awt.Dimension(125, 24));
        lblJudulDaftar.setPreferredSize(new java.awt.Dimension(37, 40));
        headerPanel.add(lblJudulDaftar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 571, 40));

        containerDaftarBarang.add(headerPanel, java.awt.BorderLayout.PAGE_START);

        panelIsiBarang.setBackground(new java.awt.Color(255, 255, 255));
        panelIsiBarang.setMinimumSize(new java.awt.Dimension(37, 40));
        panelIsiBarang.setPreferredSize(new java.awt.Dimension(37, 40));
        panelIsiBarang.setLayout(new java.awt.BorderLayout());

        jPanel2.setLayout(new java.awt.BorderLayout());

        tblRiwayatBarangMasuk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Tanggal", "Barang", "Jumlah", "Harga Beli", "Satuan"
            }
        ));
        jScrollPane1.setViewportView(tblRiwayatBarangMasuk);

        jPanel2.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        panelIsiBarang.add(jPanel2, java.awt.BorderLayout.CENTER);

        containerDaftarBarang.add(panelIsiBarang, java.awt.BorderLayout.CENTER);

        containerKeranjang.setBackground(new java.awt.Color(255, 255, 255));
        containerKeranjang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));
        containerKeranjang.setLayout(new java.awt.CardLayout());

        keranjangIsi.setBackground(new java.awt.Color(255, 255, 255));
        keranjangIsi.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(477, 50));

        lblCatatBarangMasuk.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        lblCatatBarangMasuk.setText("Catat Barang Masuk");
        lblCatatBarangMasuk.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblCatatBarangMasuk.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblCatatBarangMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(241, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblCatatBarangMasuk)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        keranjangIsi.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setText("Tanggal");

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tTanggal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tTanggal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        jLabel4.setText("Barang");

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        cBarang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Beras cap lele", "Beras cap ikan mas", "Beras cap tiga raja", "Minyak Kita", "Minyak Fitri", "Minyak Fortuner", "Tepung Tapioka", "Tepung Beras", "Telur Ayam", "Telur bebek", "Gula pasir" }));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cBarang, 0, 433, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cBarang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE)
        );

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));

        jLabel6.setText("Jumlah diterima");

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));

        tJumlah.setText("20");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tJumlah)
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tJumlah, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
            .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        jLabel7.setText("Harga Beli");

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel14.setLayout(new java.awt.BorderLayout());

        tHargaBeli.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        tHargaBeli.setText("62.000");
        tHargaBeli.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        tHargaBeli.setMargin(new java.awt.Insets(10, 20, 10, 6));
        tHargaBeli.setMinimumSize(new java.awt.Dimension(17, 40));
        tHargaBeli.setOpaque(true);
        tHargaBeli.setPreferredSize(new java.awt.Dimension(17, 40));
        jPanel14.add(tHargaBeli, java.awt.BorderLayout.CENTER);

        lblRupiahBarang1.setBackground(new java.awt.Color(255, 255, 255));
        lblRupiahBarang1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRupiahBarang1.setText("Rp");
        lblRupiahBarang1.setOpaque(true);
        lblRupiahBarang1.setPreferredSize(new java.awt.Dimension(20, 25));
        jPanel14.add(lblRupiahBarang1, java.awt.BorderLayout.LINE_START);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));

        btnSimpan.setBackground(new java.awt.Color(0, 102, 102));
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-save-20.png"))); // NOI18N
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-cancel-20.png"))); // NOI18N
        btnBatal.setText("Batal");

        btnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-delete-20.png"))); // NOI18N
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBatal, javax.swing.GroupLayout.DEFAULT_SIZE, 213, Short.MAX_VALUE))
                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBatal, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setText("Satuan");

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tSatuan, javax.swing.GroupLayout.DEFAULT_SIZE, 207, Short.MAX_VALUE)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tSatuan, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setText("Harga Total");

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        tHargaTotal.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        tHargaTotal.setText("62.000");
        tHargaTotal.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        tHargaTotal.setMargin(new java.awt.Insets(10, 20, 10, 6));
        tHargaTotal.setMinimumSize(new java.awt.Dimension(17, 40));
        tHargaTotal.setOpaque(true);
        tHargaTotal.setPreferredSize(new java.awt.Dimension(17, 40));
        tHargaTotal.addActionListener(this::tHargaTotalActionPerformed);

        lblRupiahBarang2.setBackground(new java.awt.Color(255, 255, 255));
        lblRupiahBarang2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRupiahBarang2.setText("Rp");
        lblRupiahBarang2.setOpaque(true);
        lblRupiahBarang2.setPreferredSize(new java.awt.Dimension(20, 25));

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addComponent(lblRupiahBarang2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(tHargaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblRupiahBarang2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(tHargaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 4, Short.MAX_VALUE))
                            .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 225, Short.MAX_VALUE)))
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 348, Short.MAX_VALUE)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        keranjangIsi.add(jPanel6, java.awt.BorderLayout.CENTER);

        containerKeranjang.add(keranjangIsi, "card2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(containerDaftarBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 593, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(containerKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, 465, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(containerKeranjang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(containerDaftarBarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 86, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        if (noBarangMasukDipilih == null) {
            simpanBarangMasuk();
        } else {
            ubahBarangMasuk();
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void tHargaTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHargaTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHargaTotalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        hapusBarangMasuk();
    }//GEN-LAST:event_btnHapusActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cBarang;
    private javax.swing.JPanel containerDaftarBarang;
    private javax.swing.JPanel containerKeranjang;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel keranjangIsi;
    private javax.swing.JLabel lblCatatBarangMasuk;
    private javax.swing.JLabel lblJudulDaftar;
    private javax.swing.JLabel lblRupiahBarang1;
    private javax.swing.JLabel lblRupiahBarang2;
    private javax.swing.JPanel panelIsiBarang;
    private javax.swing.JTextField tHargaBeli;
    private javax.swing.JTextField tHargaTotal;
    private javax.swing.JTextField tJumlah;
    private javax.swing.JTextField tSatuan;
    private com.toedter.calendar.JDateChooser tTanggal;
    private javax.swing.JTable tblRiwayatBarangMasuk;
    // End of variables declaration//GEN-END:variables
}
