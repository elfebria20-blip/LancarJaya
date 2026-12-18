/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileOutputStream;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import model.modelLaporan;

/**
 *
 * @author macproi52019
 */
public class panelLaporan extends javax.swing.JPanel {

    /**
     * Creates new form PanelTransaksi
     */
    public panelLaporan() {
        initComponents();

        // Mengatur tanggal awal ke hari ini
        tPeriode.setDate(new Date());

        // Menampilkan laporan pertama kali
        loadTable();

        // Ketika jenis laporan berubah
        cJenis.addActionListener(e -> loadTable());

        // Ketika tanggal berubah
        tPeriode.addPropertyChangeListener("date", e -> loadTable());
    }

    private void loadTable() {

        Date tanggal = tPeriode.getDate();

        if (tanggal == null) {
            return;
        }

        SimpleDateFormat formatTanggal
                = new SimpleDateFormat("yyyy-MM-dd");

        String tanggalLaporan = formatTanggal.format(tanggal);

        String jenis = cJenis.getSelectedItem().toString();

        String[] kolom;

        switch (jenis) {

            case "Penjualan":
                lblRincian.setText("Rincian Penjualan");

                kolom = new String[]{
                    "Tanggal Transaksi",
                    "No. Transaksi",
                    "Metode Pembayaran",
                    "Total Penjualan"
                };
                break;

            case "Stok":
                lblRincian.setText("Rincian Perubahan Stok");

                kolom = new String[]{
                    "Tanggal Perubahan",
                    "Kode Barang",
                    "Nama Barang",
                    "Jenis Perubahan",
                    "Jumlah",
                    "Stok Sebelum",
                    "Stok Sesudah",
                    "Status"
                };
                break;

            default:
                lblRincian.setText("Rincian Barang Masuk");

                kolom = new String[]{
                    "Tanggal Masuk",
                    "No. Barang Masuk",
                    "Kode Barang",
                    "Nama Barang",
                    "Jumlah",
                    "Satuan",
                    "Harga Beli",
                    "Total Modal",
                    "Pengguna"
                };
                break;
        }

        // Mengambil data dari model
        modelLaporan model = new modelLaporan();

        List<Object[]> data = model.rincian(
                tanggalLaporan, jenis, "Semua"
        );

        Object[] total = model.total(
                tanggalLaporan, jenis, "Semua"
        );

        DefaultTableModel tabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(
                new Locale("id", "ID")
        );

        // Memasukkan data ke tabel
        for (Object[] baris : data) {

            Object[] barisFormat = baris.clone();

            if (jenis.equals("Penjualan")) {

                barisFormat[0]
                        = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss")
                                .format((Date) barisFormat[0]);

                barisFormat[3]
                        = rupiah.format((BigDecimal) barisFormat[3]);

            } else if (jenis.equals("Stok")) {

                barisFormat[0]
                        = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss")
                                .format((Date) barisFormat[0]);

            } else if (jenis.equals("Barang Masuk")) {

                barisFormat[0]
                        = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss")
                                .format((Date) barisFormat[0]);

                barisFormat[6]
                        = rupiah.format((BigDecimal) barisFormat[6]);

                barisFormat[7]
                        = rupiah.format((BigDecimal) barisFormat[7]);
            }

            tabel.addRow(barisFormat);
        }

        tblRincian.setModel(tabel);

        if (jenis.equals("Stok")) {
            aturWarnaStatus();
        }

        BigDecimal pemasukan = total[0] == null
                ? BigDecimal.ZERO : (BigDecimal) total[0];

        BigDecimal pengeluaran = total[1] == null
                ? BigDecimal.ZERO : (BigDecimal) total[1];

        if (jenis.equals("Stok")) {

            panelTotalPemasukan.setVisible(true);
            panelTotalPengeluaran.setVisible(true);

            headerPanel.remove(panelTotalPengeluaran);
            headerPanel.add(panelTotalPengeluaran,
                    new org.netbeans.lib.awtextra.AbsoluteConstraints(
                            370, 50, -1, -1
                    ));

            lblTotalPemasukan.setText("Jumlah Barang Masuk");
            lblTotalPengeluaran.setText("Jumlah Barang Terjual");

            lblPemasukan.setText(
                    pemasukan.stripTrailingZeros().toPlainString()
            );

            lblPengeluaran.setText(
                    pengeluaran.stripTrailingZeros().toPlainString()
            );

        } else if (jenis.equals("Barang Masuk")) {

            panelTotalPemasukan.setVisible(false);
            panelTotalPengeluaran.setVisible(true);

            headerPanel.remove(panelTotalPengeluaran);
            headerPanel.add(panelTotalPengeluaran,
                    new org.netbeans.lib.awtextra.AbsoluteConstraints(
                            10, 50, -1, -1
                    ));

            lblTotalPengeluaran.setText("Total Pengeluaran");
            lblPengeluaran.setText(rupiah.format(pengeluaran));

        } else {

            panelTotalPemasukan.setVisible(true);
            panelTotalPengeluaran.setVisible(false);

            lblTotalPemasukan.setText("Total Pemasukan");
            lblPemasukan.setText(rupiah.format(pemasukan));
        }

        headerPanel.revalidate();
        headerPanel.repaint();

        lblJudulDaftar.setText("Laporan " + jenis);
    }

    private void aturWarnaStatus() {
        tblRincian.getColumnModel()
                .getColumn(7)
                .setCellRenderer(new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table, Object value,
                            boolean isSelected, boolean hasFocus,
                            int row, int column) {

                        Component c = super.getTableCellRendererComponent(
                                table, value, isSelected, hasFocus, row, column
                        );

                        if (!isSelected) {
                            if ("Menipis".equals(value)) {
                                c.setForeground(Color.RED);
                            } else if ("Stabil".equals(value)) {
                                c.setForeground(new Color(34, 139, 34));
                            } else {
                                c.setForeground(Color.BLACK);
                            }
                        }

                        return c;
                    }
                });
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
        panelTotalPemasukan = new javax.swing.JPanel();
        lblTotalPemasukan = new javax.swing.JLabel();
        lblPemasukan = new javax.swing.JLabel();
        panelTotalPengeluaran = new javax.swing.JPanel();
        lblTotalPengeluaran = new javax.swing.JLabel();
        lblPengeluaran = new javax.swing.JLabel();
        lblJudulDaftar = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        cJenis = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        tPeriode = new com.toedter.calendar.JDateChooser();
        btnUnduh = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        lblRincian = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRincian = new javax.swing.JTable();

        setBackground(new java.awt.Color(252, 249, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setMinimumSize(new java.awt.Dimension(0, 0));
        setLayout(new java.awt.BorderLayout());

        containerDaftarBarang.setBackground(new java.awt.Color(252, 249, 255));
        containerDaftarBarang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));
        containerDaftarBarang.setMinimumSize(new java.awt.Dimension(0, 0));
        containerDaftarBarang.setPreferredSize(new java.awt.Dimension(339, 99));

        headerPanel.setBackground(new java.awt.Color(252, 249, 255));
        headerPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        headerPanel.setMinimumSize(new java.awt.Dimension(125, 25));
        headerPanel.setOpaque(false);
        headerPanel.setPreferredSize(new java.awt.Dimension(500, 130));
        headerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelTotalPemasukan.setBackground(new java.awt.Color(255, 255, 255));

        lblTotalPemasukan.setText("Total Pemasukan");

        lblPemasukan.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblPemasukan.setText("Rp 0");
        lblPemasukan.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));

        javax.swing.GroupLayout panelTotalPemasukanLayout = new javax.swing.GroupLayout(panelTotalPemasukan);
        panelTotalPemasukan.setLayout(panelTotalPemasukanLayout);
        panelTotalPemasukanLayout.setHorizontalGroup(
            panelTotalPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalPemasukanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelTotalPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        panelTotalPemasukanLayout.setVerticalGroup(
            panelTotalPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalPemasukanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalPemasukan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        headerPanel.add(panelTotalPemasukan, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, -1));

        panelTotalPengeluaran.setBackground(new java.awt.Color(255, 255, 255));

        lblTotalPengeluaran.setText("Total Pengeluaran");

        lblPengeluaran.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblPengeluaran.setText("Rp 0");
        lblPengeluaran.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));

        javax.swing.GroupLayout panelTotalPengeluaranLayout = new javax.swing.GroupLayout(panelTotalPengeluaran);
        panelTotalPengeluaran.setLayout(panelTotalPengeluaranLayout);
        panelTotalPengeluaranLayout.setHorizontalGroup(
            panelTotalPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalPengeluaranLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelTotalPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        panelTotalPengeluaranLayout.setVerticalGroup(
            panelTotalPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalPengeluaranLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalPengeluaran)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        headerPanel.add(panelTotalPengeluaran, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 50, -1, -1));

        lblJudulDaftar.setBackground(new java.awt.Color(252, 249, 255));
        lblJudulDaftar.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        lblJudulDaftar.setForeground(new java.awt.Color(24, 26, 46));
        lblJudulDaftar.setText("Laporan");
        lblJudulDaftar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblJudulDaftar.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 16, 1, 1));
        lblJudulDaftar.setMaximumSize(new java.awt.Dimension(125, 24));
        lblJudulDaftar.setMinimumSize(new java.awt.Dimension(125, 24));
        lblJudulDaftar.setPreferredSize(new java.awt.Dimension(37, 40));
        headerPanel.add(lblJudulDaftar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 310, 32));

        jPanel4.setBackground(new java.awt.Color(252, 249, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setText("Jenis");

        cJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Penjualan", "Stok", "Barang Masuk" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(cJenis, 0, 178, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Periode");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tPeriode, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tPeriode, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnUnduh.setBackground(new java.awt.Color(234, 88, 11));
        btnUnduh.setForeground(new java.awt.Color(255, 255, 255));
        btnUnduh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-download-20.png"))); // NOI18N
        btnUnduh.setText("Unduh Laporan");
        btnUnduh.addActionListener(this::btnUnduhActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnUnduh)
                .addContainerGap(386, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnUnduh, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblRincian.setBackground(new java.awt.Color(255, 255, 255));
        lblRincian.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblRincian.setText("Rincian Penjualan");
        lblRincian.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblRincian, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(lblRincian, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblRincian.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblRincian);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 559, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout containerDaftarBarangLayout = new javax.swing.GroupLayout(containerDaftarBarang);
        containerDaftarBarang.setLayout(containerDaftarBarangLayout);
        containerDaftarBarangLayout.setHorizontalGroup(
            containerDaftarBarangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(containerDaftarBarangLayout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 745, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        containerDaftarBarangLayout.setVerticalGroup(
            containerDaftarBarangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(containerDaftarBarangLayout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        add(containerDaftarBarang, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnUnduhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUnduhActionPerformed
        // TODO add your handling code here:
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan Laporan PDF");
        chooser.setSelectedFile(new File("Laporan_" + cJenis.getSelectedItem() + ".pdf"));

        int pilihan = chooser.showSaveDialog(this);

        if (pilihan == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();

            if (!file.getName().toLowerCase().endsWith(".pdf")) {
                file = new File(file.getAbsolutePath() + ".pdf");
            }

            try {
                com.lowagie.text.Document dokumen
                        = new com.lowagie.text.Document(
                                com.lowagie.text.PageSize.A4.rotate()
                        );

                com.lowagie.text.pdf.PdfWriter.getInstance(
                        dokumen, new FileOutputStream(file)
                );

                dokumen.open();

                // Judul laporan
                com.lowagie.text.Font fontJudul
                        = new com.lowagie.text.Font(
                                com.lowagie.text.Font.HELVETICA,
                                18,
                                com.lowagie.text.Font.BOLD
                        );

                dokumen.add(new com.lowagie.text.Paragraph(
                        "LAPORAN TOKO LANCAR JAYA", fontJudul
                ));

                dokumen.add(new com.lowagie.text.Paragraph(
                        "Jenis Laporan : " + cJenis.getSelectedItem()
                ));

                if (tPeriode.getDate() == null) {
                    JOptionPane.showMessageDialog(this, "Pilih tanggal laporan terlebih dahulu.");
                    return;
                }

                SimpleDateFormat formatPDF = new SimpleDateFormat("dd-MM-yyyy");

                String tanggalLaporan = formatPDF.format(tPeriode.getDate());

                dokumen.add(new com.lowagie.text.Paragraph(
                        "Periode : " + tanggalLaporan
                ));
                dokumen.add(new com.lowagie.text.Paragraph(" "));

                // Mengambil data dari JTable
                TableModel model = tblRincian.getModel();

                com.lowagie.text.pdf.PdfPTable tabel
                        = new com.lowagie.text.pdf.PdfPTable(
                                model.getColumnCount()
                        );

                tabel.setWidthPercentage(100);

                // Header tabel
                for (int i = 0; i < model.getColumnCount(); i++) {
                    com.lowagie.text.pdf.PdfPCell cell
                            = new com.lowagie.text.pdf.PdfPCell(
                                    new com.lowagie.text.Phrase(
                                            model.getColumnName(i)
                                    )
                            );

                    cell.setBackgroundColor(
                            new Color(230, 230, 230)
                    );

                    tabel.addCell(cell);
                }

                // Isi tabel
                for (int baris = 0; baris < model.getRowCount(); baris++) {
                    for (int kolom = 0; kolom < model.getColumnCount(); kolom++) {
                        Object data = model.getValueAt(baris, kolom);

                        tabel.addCell(
                                data == null ? "" : data.toString()
                        );
                    }
                }

                dokumen.add(tabel);

// Ringkasan laporan
                dokumen.add(new com.lowagie.text.Paragraph(" "));

                String jenis = cJenis.getSelectedItem().toString();

                if (jenis.equals("Penjualan")) {

                    dokumen.add(new com.lowagie.text.Paragraph(
                            lblTotalPemasukan.getText() + " : "
                            + lblPemasukan.getText()
                    ));

                } else if (jenis.equals("Stok")) {

                    dokumen.add(new com.lowagie.text.Paragraph(
                            lblTotalPemasukan.getText() + " : "
                            + lblPemasukan.getText()
                    ));

                    dokumen.add(new com.lowagie.text.Paragraph(
                            lblTotalPengeluaran.getText() + " : "
                            + lblPengeluaran.getText()
                    ));

                } else {

                    dokumen.add(new com.lowagie.text.Paragraph(
                            lblTotalPengeluaran.getText() + " : "
                            + lblPengeluaran.getText()
                    ));
                }

                dokumen.close();

                JOptionPane.showMessageDialog(
                        this,
                        "Laporan PDF berhasil disimpan.",
                        "Berhasil",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Gagal membuat PDF: " + e.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        }


    }//GEN-LAST:event_btnUnduhActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnUnduh;
    private javax.swing.JComboBox<String> cJenis;
    private javax.swing.JPanel containerDaftarBarang;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJudulDaftar;
    private javax.swing.JLabel lblPemasukan;
    private javax.swing.JLabel lblPengeluaran;
    private javax.swing.JLabel lblRincian;
    private javax.swing.JLabel lblTotalPemasukan;
    private javax.swing.JLabel lblTotalPengeluaran;
    private javax.swing.JPanel panelTotalPemasukan;
    private javax.swing.JPanel panelTotalPengeluaran;
    private com.toedter.calendar.JDateChooser tPeriode;
    private javax.swing.JTable tblRincian;
    // End of variables declaration//GEN-END:variables
}
