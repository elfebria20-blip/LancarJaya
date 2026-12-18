/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import model.modelCariBarang;
import model.modelDataBarang;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import component.cardKeranjang;
import javax.swing.table.DefaultTableCellRenderer;
import java.util.ArrayList;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import config.FormatUang;

/**
 *
 * @author macproi52019
 */
public class panelTransaksi extends javax.swing.JPanel {

    private String idPengguna;

    private String noTransaksi;

    private DefaultTableModel modelBarang;
    private DefaultTableModel modelKeranjang;

    private List<cardKeranjang> daftarKeranjang = new ArrayList<>();

    private NumberFormat formatRupiah
            = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    /**
     * Creates new form PanelTransaksi
     */
    public panelTransaksi(String idPengguna) {
        initComponents();

        this.idPengguna = idPengguna;

        keranjangContent.setLayout(
                new javax.swing.BoxLayout(keranjangContent, javax.swing.BoxLayout.Y_AXIS)
        );

        initTable();
        loadBarang();
        eventPencarian();
        eventPilihBarang();
    }

    private void initTable() {

        // Tabel daftar barang
        modelBarang = new DefaultTableModel(
                new Object[]{"Kode Barang", "Nama Barang", "Kategori", "Stok", "Harga"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int column) {
                return column == 4 ? BigDecimal.class : Object.class;
            }
        };

        tblBarang.setModel(modelBarang);

// Menampilkan harga dalam format Rupiah
        tblBarang.getColumnModel().getColumn(4)
                .setCellRenderer(new DefaultTableCellRenderer() {
                    @Override
                    protected void setValue(Object value) {
                        if (value instanceof BigDecimal) {
                            setText(formatRupiah.format(value));
                        } else {
                            setText("");
                        }
                        setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
                    }
                });

    }

    private void eventPilihBarang() {

        tblBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                int row = tblBarang.getSelectedRow();

                if (row != -1) {
                    tambahKeranjang();
                }
            }
        });

    }

    private void loadBarang() {
        modelBarang.setRowCount(0);

        List<modelDataBarang> daftar = modelCariBarang.cari("");

        for (modelDataBarang barang : daftar) {
            modelBarang.addRow(new Object[]{
                barang.getKode_barang(),
                barang.getNama_barang(),
                barang.getKategori(),
                barang.getStok(),
                barang.getHarga_jual()
            });
        }
    }

    private void eventPencarian() {

        jTextField1.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                cariBarang();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                cariBarang();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                cariBarang();
            }
        }
        );
    }

    private void cariBarang() {
        modelBarang.setRowCount(0);

        List<modelDataBarang> daftar
                = modelCariBarang.cari(jTextField1.getText().trim());

        for (modelDataBarang barang : daftar) {
            modelBarang.addRow(new Object[]{
                barang.getKode_barang(),
                barang.getNama_barang(),
                barang.getKategori(),
                barang.getStok(),
                barang.getHarga_jual()
            });
        }
    }

    private void tambahKeranjang() {

        int row = tblBarang.getSelectedRow();

        if (row == -1) {
            return;
        }

        String kode = tblBarang.getValueAt(row, 0).toString();
        String nama = tblBarang.getValueAt(row, 1).toString();

        // Membuat nomor transaksi saat barang pertama ditambahkan
        if (noTransaksi == null) {
            noTransaksi = "TRX-"
                    + java.util.UUID.randomUUID()
                            .toString()
                            .substring(0, 8)
                            .toUpperCase();

            lblNoTransaksi.setText(noTransaksi);
        }

        BigDecimal harga = new BigDecimal(
                tblBarang.getValueAt(row, 4).toString()
        );
        int stok = Integer.parseInt(
                tblBarang.getValueAt(row, 3).toString()
        );

        if (stok <= 0) {
            JOptionPane.showMessageDialog(this, "Stok barang habis!");
            return;
        }

        // Membuat card keranjang
        cardKeranjang card = new cardKeranjang();

        card.setDataBarang(kode, nama, harga, stok);

        // Aksi ketika jumlah barang berubah
        card.setAksiJumlah(() -> hitungTotalKeranjang());

        card.setAksiHapus(() -> {
            daftarKeranjang.remove(card);
            keranjangContent.remove(card);
            keranjangContent.revalidate();
            keranjangContent.repaint();

            if (daftarKeranjang.isEmpty()) {
                noTransaksi = null;
                lblNoTransaksi.setText("");
            }

            hitungTotalKeranjang();
        });

        // Memasukkan card ke panel keranjang
        daftarKeranjang.add(card);
        keranjangContent.add(card);

        keranjangContent.revalidate();
        keranjangContent.repaint();

        hitungTotalKeranjang();
    }

    private void hitungTotalKeranjang() {

        BigDecimal total = BigDecimal.ZERO;

        for (cardKeranjang card : daftarKeranjang) {
            total = total.add(card.getSubtotal());
        }

        lblTotal.setText(FormatUang.formatRupiah(total));
    }

    private void hitungSubtotal(int row) {

        try {
            int jumlah = Integer.parseInt(
                    modelKeranjang.getValueAt(row, 2).toString()
            );

            BigDecimal harga = new BigDecimal(
                    modelKeranjang.getValueAt(row, 3).toString()
            );

            if (jumlah <= 0) {
                throw new NumberFormatException();
            }

            BigDecimal subtotal = harga.multiply(
                    BigDecimal.valueOf(jumlah)
            );

            modelKeranjang.setValueAt(subtotal, row, 4);

            hitungTotal();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Jumlah barang tidak valid!");
        }
    }

    private void hitungTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {

            BigDecimal subtotal = new BigDecimal(
                    modelKeranjang.getValueAt(i, 4).toString()
            );

            total = total.add(subtotal);
        }

        lblTotal.setText(formatRupiah.format(total));
    }

    public List<cardKeranjang> getDaftarKeranjang() {
        return daftarKeranjang;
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
        panelPencarian = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        panelIsiBarang = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBarang = new javax.swing.JTable();
        containerKeranjang = new javax.swing.JPanel();
        keranjangIsi = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblNoTransaksi = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnBayar = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        keranjangContent = new javax.swing.JPanel();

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
        headerPanel.setPreferredSize(new java.awt.Dimension(500, 130));
        headerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblJudulDaftar.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        lblJudulDaftar.setForeground(new java.awt.Color(24, 26, 46));
        lblJudulDaftar.setText("Daftar Barang");
        lblJudulDaftar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblJudulDaftar.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 16, 1, 1));
        lblJudulDaftar.setMaximumSize(new java.awt.Dimension(125, 24));
        lblJudulDaftar.setMinimumSize(new java.awt.Dimension(125, 24));
        lblJudulDaftar.setPreferredSize(new java.awt.Dimension(37, 40));
        headerPanel.add(lblJudulDaftar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 571, 40));

        panelPencarian.setBackground(new java.awt.Color(255, 255, 255));
        panelPencarian.setMinimumSize(new java.awt.Dimension(500, 60));
        panelPencarian.setPreferredSize(new java.awt.Dimension(500, 60));

        jLabel1.setText("Cari barang");

        jTextField1.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        jTextField1.setToolTipText("");
        jTextField1.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0)));
        jTextField1.setMinimumSize(new java.awt.Dimension(480, 36));
        jTextField1.setOpaque(true);
        jTextField1.setPreferredSize(new java.awt.Dimension(480, 36));
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        javax.swing.GroupLayout panelPencarianLayout = new javax.swing.GroupLayout(panelPencarian);
        panelPencarian.setLayout(panelPencarianLayout);
        panelPencarianLayout.setHorizontalGroup(
            panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPencarianLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelPencarianLayout.setVerticalGroup(
            panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPencarianLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        headerPanel.add(panelPencarian, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 590, 90));

        containerDaftarBarang.add(headerPanel, java.awt.BorderLayout.PAGE_START);

        panelIsiBarang.setBackground(new java.awt.Color(255, 255, 255));
        panelIsiBarang.setMinimumSize(new java.awt.Dimension(37, 40));
        panelIsiBarang.setPreferredSize(new java.awt.Dimension(37, 40));
        panelIsiBarang.setLayout(new java.awt.BorderLayout());

        jPanel2.setLayout(new java.awt.BorderLayout());

        tblBarang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nama Barang", "Kategori", "Stok", "Harga"
            }
        ));
        jScrollPane1.setViewportView(tblBarang);

        jPanel2.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        panelIsiBarang.add(jPanel2, java.awt.BorderLayout.CENTER);

        containerDaftarBarang.add(panelIsiBarang, java.awt.BorderLayout.CENTER);

        containerKeranjang.setBackground(new java.awt.Color(255, 255, 255));
        containerKeranjang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));
        containerKeranjang.setLayout(new java.awt.CardLayout());

        keranjangIsi.setBackground(new java.awt.Color(255, 255, 255));
        keranjangIsi.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));

        jLabel2.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        jLabel2.setText("Keranjang");
        jLabel2.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        jPanel4.setBackground(new java.awt.Color(0, 102, 102));

        lblNoTransaksi.setForeground(new java.awt.Color(255, 255, 255));
        lblNoTransaksi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNoTransaksi.setMaximumSize(new java.awt.Dimension(2, 14));
        lblNoTransaksi.setMinimumSize(new java.awt.Dimension(2, 14));
        lblNoTransaksi.setPreferredSize(new java.awt.Dimension(2, 14));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblNoTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNoTransaksi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 171, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        keranjangIsi.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(477, 200));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jLabel3.setText("Total Belanja");

        lblTotal.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 16)); // NOI18N
        lblTotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotal.setText("Rp 0");

        btnBayar.setBackground(new java.awt.Color(0, 102, 102));
        btnBayar.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        btnBayar.setForeground(new java.awt.Color(255, 255, 255));
        btnBayar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-payment-20.png"))); // NOI18N
        btnBayar.setText("Bayar");
        btnBayar.addActionListener(this::btnBayarActionPerformed);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBayar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                        .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(113, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblTotal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel5.add(jPanel6, java.awt.BorderLayout.CENTER);

        keranjangIsi.add(jPanel5, java.awt.BorderLayout.PAGE_END);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));

        keranjangContent.setBackground(new java.awt.Color(255, 255, 255));
        keranjangContent.setLayout(new javax.swing.BoxLayout(keranjangContent, javax.swing.BoxLayout.LINE_AXIS));
        jScrollPane2.setViewportView(keranjangContent);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
        );

        keranjangIsi.add(jPanel7, java.awt.BorderLayout.CENTER);

        containerKeranjang.add(keranjangIsi, "card2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(containerDaftarBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 597, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(containerKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(containerKeranjang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 930, Short.MAX_VALUE)
                    .addComponent(containerDaftarBarang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 95, Short.MAX_VALUE))
        );

        containerDaftarBarang.getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void btnBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBayarActionPerformed
        // TODO add your handling code here:
        // Memastikan keranjang tidak kosong
        if (daftarKeranjang.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong!");
            return;
        }

        // Menghitung total belanja
        BigDecimal total = BigDecimal.ZERO;

        for (cardKeranjang card : daftarKeranjang) {
            total = total.add(card.getSubtotal());
        }
        // Membuka dialog pembayaran
        java.awt.Frame parent = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);

        component.PopupBayar popup
                = new component.PopupBayar(
                        parent, true, daftarKeranjang, idPengguna, noTransaksi
                );

        popup.setTotalBayar(total);
        popup.setLocationRelativeTo(null);
        popup.setVisible(true);

        // Memeriksa hasil pembayaran
        if (popup.isPembayaranBerhasil()) {

            JOptionPane.showMessageDialog(this,
                    "Pembayaran berhasil!\n"
                    + "Metode: " + popup.getMetodePembayaran()
                    + "\nTotal: " + FormatUang.formatRupiah(total)
                    + "\nDibayar: " + FormatUang.formatRupiah(popup.getUangDibayar())
                    + "\nKembalian: " + FormatUang.formatRupiah(popup.getKembalian())
            );

            daftarKeranjang.clear();

            keranjangContent.removeAll();
            keranjangContent.revalidate();
            keranjangContent.repaint();

            noTransaksi = null;
            lblNoTransaksi.setText("");

            hitungTotalKeranjang();
        }

    }//GEN-LAST:event_btnBayarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBayar;
    private javax.swing.JPanel containerDaftarBarang;
    private javax.swing.JPanel containerKeranjang;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JPanel keranjangContent;
    private javax.swing.JPanel keranjangIsi;
    private javax.swing.JLabel lblJudulDaftar;
    private javax.swing.JLabel lblNoTransaksi;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel panelIsiBarang;
    private javax.swing.JPanel panelPencarian;
    private javax.swing.JTable tblBarang;
    // End of variables declaration//GEN-END:variables
}
