/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.modelDataBarang;


/**
 *
 * @author macproi52019
 */
public class panelDataBarang extends javax.swing.JPanel {

    
    private final modelDataBarang barangModel = new modelDataBarang();
    private TableRowSorter<DefaultTableModel> sorter;
    private boolean modeEdit = false;
    private java.util.List<model.modelDataBarang> daftarBarang = new java.util.ArrayList<>();
    /**
     * Creates new form PanelTransaksi
     */
    public panelDataBarang() {
        initComponents();
        initCustom();
        loadTable();
        bersihkanForm();
    }
    
    private void isiFormDariBarisTerpilih() {
        int viewRow = tblBarang.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int modelRow = tblBarang.convertRowIndexToModel(viewRow);
        DefaultTableModel model = (DefaultTableModel) tblBarang.getModel();
        String kode = model.getValueAt(modelRow, 0).toString();

        modelDataBarang terpilih = null;
        for (modelDataBarang b : daftarBarang) {
            if (kode.equals(b.getKodeBarang())) {
                terpilih = b;
                break;
            }
        }

        modeEdit = true;
        if (terpilih != null) {
            tKodeBarang.setText(terpilih.getKodeBarang());
            tKodeBarang.setEditable(false);
            tNamaBarang.setText(terpilih.getNamaBarang());
            cKategoriBarang.setSelectedItem(terpilih.getNamaKategori());
            cSatuanBarang.setSelectedItem(terpilih.getSatuan());
            tHargaBeli.setText(String.valueOf(terpilih.getHargaBeli()));
            tHargaJual.setText(String.valueOf(terpilih.getHargaJual()));
            tStokAwal.setText(String.valueOf(terpilih.getStok()));
            tStokMinimum.setText(String.valueOf(terpilih.getStokMinimum()));
            btnStatusBarang.setSelected(terpilih.getStok() > 0);
        } else {
            tKodeBarang.setText(kode);
            tKodeBarang.setEditable(false);
            tNamaBarang.setText(model.getValueAt(modelRow, 1).toString());
            cKategoriBarang.setSelectedItem(model.getValueAt(modelRow, 2).toString());
            cSatuanBarang.setSelectedItem(model.getValueAt(modelRow, 3).toString());
            tHargaJual.setText(model.getValueAt(modelRow, 4).toString());
            tStokAwal.setText(model.getValueAt(modelRow, 5).toString());
            String status = model.getValueAt(modelRow, 6).toString();
            btnStatusBarang.setSelected("Tersedia".equalsIgnoreCase(status));
        }
    }

    private void initCustom() {
        DefaultTableModel model = (DefaultTableModel) tblBarang.getModel();
        sorter = new TableRowSorter<>(model);
        tblBarang.setRowSorter(sorter);

        tblBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                isiFormDariBarisTerpilih();
            }
        });
    }
    
    private void bersihkanForm() {
        modeEdit = false;
        tKodeBarang.setText(barangModel.generateKodeBarang());
        tKodeBarang.setEditable(false); // opsional: cegah diubah manual saat tambah baru
        tNamaBarang.setText("");
        if (cKategoriBarang.getItemCount() > 0) {
            cKategoriBarang.setSelectedIndex(0);
        }
        if (cSatuanBarang.getItemCount() > 0) {
            cSatuanBarang.setSelectedIndex(0);
        }
        tHargaBeli.setText("");
        tHargaJual.setText("");
        tStokAwal.setText("");
        tStokMinimum.setText("");
        btnBatalBarang.setSelected(false);
        tblBarang.clearSelection();
    }
    
    private double parseAngkaDouble(String teks) {
        String bersih = teks.replaceAll("[^0-9.]", "").trim();
        return bersih.isEmpty() ? 0 : Double.parseDouble(bersih);
    }

    private int parseAngkaInt(String teks) {
        String bersih = teks.replaceAll("[^0-9]", "").trim();
        return bersih.isEmpty() ? 0 : Integer.parseInt(bersih);
    }
    
    private String getKodeKategoriDariNama(String namaKategori) {
    if (namaKategori == null) {
        return "";
    }
    switch (namaKategori) {
        case "Beras":
            return "KTG01";
        case "Minyak":
            return "KTG02";
        case "Gula":
            return "KTG03";
        case "Telur":
            return "KTG04";
        case "Tepung":
            return "KTG05";
        case "Bumbu Dapur":
            return "KTG06";
        case "toping seblakk":
            return "KTG07";
        default:
            return namaKategori;
    }
}
    
    private void loadTable() {
        DefaultTableModel tabel = new DefaultTableModel();
        tabel.addColumn("Kode");
        tabel.addColumn("Nama");
        tabel.addColumn("Kategori");
        tabel.addColumn("Satuan");
        tabel.addColumn("Harga");
        tabel.addColumn("Stok");
        tabel.addColumn("Status");

        daftarBarang = barangModel.getAllBarang();
        for (modelDataBarang b : daftarBarang) {
            String statusText = b.getStok() > 0 ? "Tersedia" : "Habis";
            Object[] baris = {
                b.getKodeBarang(),
                b.getNamaBarang(),
                b.getNamaKategori(),
                b.getSatuan(),
                b.getHargaJual(),
                b.getStok(),
                statusText
            };
            tabel.addRow(baris);
        }

        tblBarang.setModel(tabel);
        sorter = new TableRowSorter<>(tabel);
        tblBarang.setRowSorter(sorter);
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
        tCariBarang = new javax.swing.JTextField();
        panelIsiBarang = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        tDataBarang = new javax.swing.JScrollPane();
        tblBarang = new javax.swing.JTable();
        containerKeranjang = new javax.swing.JPanel();
        keranjangIsi = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblTambahBarang = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        btnSimpanBarang = new javax.swing.JButton();
        btnBatalBarang = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        tKodeBarang = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        tNamaBarang = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        cKategoriBarang = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        cSatuanBarang = new javax.swing.JComboBox<>();
        jPanel11 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        tHargaBeli = new javax.swing.JTextField();
        lblRupiahBarang = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        tHargaJual = new javax.swing.JTextField();
        lblRupiahBarang1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        tStokAwal = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        tStokMinimum = new javax.swing.JTextField();
        jPanel17 = new javax.swing.JPanel();
        lblStatusBarang = new javax.swing.JLabel();
        btnStatusBarang = new javax.swing.JToggleButton();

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
        lblJudulDaftar.setText("Data Barang");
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

        tCariBarang.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        tCariBarang.setToolTipText("");
        tCariBarang.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0)));
        tCariBarang.setMinimumSize(new java.awt.Dimension(480, 36));
        tCariBarang.setOpaque(true);
        tCariBarang.setPreferredSize(new java.awt.Dimension(480, 36));
        tCariBarang.addActionListener(this::tCariBarangActionPerformed);
        tCariBarang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tCariBarangKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout panelPencarianLayout = new javax.swing.GroupLayout(panelPencarian);
        panelPencarian.setLayout(panelPencarianLayout);
        panelPencarianLayout.setHorizontalGroup(
            panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPencarianLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 539, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        panelPencarianLayout.setVerticalGroup(
            panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPencarianLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        headerPanel.add(panelPencarian, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 571, 90));

        containerDaftarBarang.add(headerPanel, java.awt.BorderLayout.PAGE_START);

        panelIsiBarang.setBackground(new java.awt.Color(255, 255, 255));
        panelIsiBarang.setMinimumSize(new java.awt.Dimension(37, 40));
        panelIsiBarang.setPreferredSize(new java.awt.Dimension(37, 40));
        panelIsiBarang.setLayout(new java.awt.BorderLayout());

        jPanel2.setLayout(new java.awt.BorderLayout());

        tDataBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tDataBarangMouseClicked(evt);
            }
        });

        tblBarang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Kode", "Nama ", "Kategori", "Satuan", "Harga", "Stok", "Status"
            }
        ));
        tDataBarang.setViewportView(tblBarang);

        jPanel2.add(tDataBarang, java.awt.BorderLayout.CENTER);

        panelIsiBarang.add(jPanel2, java.awt.BorderLayout.CENTER);

        containerDaftarBarang.add(panelIsiBarang, java.awt.BorderLayout.CENTER);

        containerKeranjang.setBackground(new java.awt.Color(255, 255, 255));
        containerKeranjang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));
        containerKeranjang.setLayout(new java.awt.CardLayout());

        keranjangIsi.setBackground(new java.awt.Color(255, 255, 255));
        keranjangIsi.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(477, 50));

        lblTambahBarang.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        lblTambahBarang.setText("Tambah Barang");
        lblTambahBarang.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblTambahBarang.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTambahBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(308, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTambahBarang)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        keranjangIsi.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        btnSimpanBarang.setBackground(new java.awt.Color(0, 102, 102));
        btnSimpanBarang.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanBarang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-save-20.png"))); // NOI18N
        btnSimpanBarang.setText("Simpan Perubahan");
        btnSimpanBarang.addActionListener(this::btnSimpanBarangActionPerformed);

        btnBatalBarang.setText("Batal");
        btnBatalBarang.addActionListener(this::btnBatalBarangActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnBatalBarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSimpanBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 436, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(btnSimpanBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBatalBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        keranjangIsi.add(jPanel4, java.awt.BorderLayout.PAGE_END);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setText("Kode Barang");

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        tKodeBarang.setText("BRG005");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tKodeBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tKodeBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jLabel3.setText("Nama Barang");

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        tNamaBarang.setText("Tepung");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tNamaBarang)
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tNamaBarang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        jLabel4.setText("Kategori");

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        cKategoriBarang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Beras", "Minyak", "Gula", "Telur", "Tepung" }));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cKategoriBarang, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cKategoriBarang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE)
        );

        jLabel5.setText("Satuan");

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));

        cSatuanBarang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kg", "L", "Pcs", "Ball", "Pak" }));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cSatuanBarang, 0, 200, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cSatuanBarang, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));

        jLabel6.setText("Harga Beli");

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel12.setLayout(new java.awt.BorderLayout());

        tHargaBeli.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHargaBeli.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 15));
        tHargaBeli.setMargin(new java.awt.Insets(10, 20, 10, 6));
        tHargaBeli.setMinimumSize(new java.awt.Dimension(17, 40));
        tHargaBeli.setOpaque(true);
        tHargaBeli.setPreferredSize(new java.awt.Dimension(17, 40));
        jPanel12.add(tHargaBeli, java.awt.BorderLayout.CENTER);

        lblRupiahBarang.setBackground(new java.awt.Color(255, 255, 255));
        lblRupiahBarang.setText("Rp");
        lblRupiahBarang.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(255, 255, 255)), javax.swing.BorderFactory.createEmptyBorder(1, 12, 1, 12)));
        lblRupiahBarang.setOpaque(true);
        jPanel12.add(lblRupiahBarang, java.awt.BorderLayout.LINE_START);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        jLabel7.setText("Harga Jual");

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel14.setLayout(new java.awt.BorderLayout());

        tHargaJual.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHargaJual.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 15));
        tHargaJual.setMargin(new java.awt.Insets(10, 20, 10, 6));
        tHargaJual.setMinimumSize(new java.awt.Dimension(17, 40));
        tHargaJual.setOpaque(true);
        tHargaJual.setPreferredSize(new java.awt.Dimension(17, 40));
        jPanel14.add(tHargaJual, java.awt.BorderLayout.CENTER);

        lblRupiahBarang1.setBackground(new java.awt.Color(255, 255, 255));
        lblRupiahBarang1.setText("Rp");
        lblRupiahBarang1.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(255, 255, 255)), javax.swing.BorderFactory.createEmptyBorder(1, 12, 1, 12)));
        lblRupiahBarang1.setOpaque(true);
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jLabel8.setText("Stok Awal");

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));

        tStokAwal.setText("20");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tStokAwal, javax.swing.GroupLayout.DEFAULT_SIZE, 209, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tStokAwal, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        jLabel9.setText("Stok Minimum");

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));

        tStokMinimum.setText("10");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tStokMinimum)
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tStokMinimum)
        );

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));

        lblStatusBarang.setText("Status Ketersediaan");

        btnStatusBarang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-toggle-on-30.png"))); // NOI18N
        btnStatusBarang.setBorder(null);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblStatusBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnStatusBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(98, 98, 98))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnStatusBarang)
                    .addComponent(lblStatusBarang)))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        keranjangIsi.add(jPanel6, java.awt.BorderLayout.CENTER);

        containerKeranjang.add(keranjangIsi, "card2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(containerDaftarBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(containerKeranjang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(containerDaftarBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 609, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(containerKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tCariBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tCariBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tCariBarangActionPerformed

    private void btnSimpanBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanBarangActionPerformed
        // TODO add your handling code here:
        String kode = tKodeBarang.getText().trim();
        String nama = tNamaBarang.getText().trim();
        String namaKategori = cKategoriBarang.getSelectedItem() != null
            ? cKategoriBarang.getSelectedItem().toString()
            : "";
        String kodeKategori = getKodeKategoriDariNama(namaKategori);
        String satuan = cSatuanBarang.getSelectedItem() != null
                ? cSatuanBarang.getSelectedItem().toString()
                : "";
        double hargaBeli = parseAngkaDouble(tHargaBeli.getText());
        double hargaJual = parseAngkaDouble(tHargaJual.getText());
        int stok = parseAngkaInt(tStokAwal.getText());
        int stokMin = parseAngkaInt(tStokMinimum.getText());

        modelDataBarang data = new modelDataBarang(
            kode,
            kodeKategori,
            namaKategori,
            nama,
            satuan,
            hargaBeli,
            hargaJual,
            stok,
            stokMin
        );
        boolean berhasil = modeEdit ? barangModel.updateBarang(data) : barangModel.tambahBarang(data);
        if (berhasil) {
            JOptionPane.showMessageDialog(this, modeEdit ? "Data barang berhasil diperbarui." : "Data barang berhasil disimpan.");
            loadTable();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data barang.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSimpanBarangActionPerformed

    private void tCariBarangKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tCariBarangKeyReleased
        // TODO add your handling code here:
        if (sorter == null) {
            return;
        }
        String keyword = tCariBarang.getText().trim();
        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(keyword)));
        }
    }//GEN-LAST:event_tCariBarangKeyReleased

    private void tDataBarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tDataBarangMouseClicked
        // TODO add your handling code here:
        int viewRow = tblBarang.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int modelRow = tblBarang.convertRowIndexToModel(viewRow);
        DefaultTableModel model = (DefaultTableModel) tblBarang.getModel();

        modeEdit = true;
        tKodeBarang.setText(model.getValueAt(modelRow, 0).toString());
        tKodeBarang.setEditable(false);
        tNamaBarang.setText(model.getValueAt(modelRow, 1).toString());
        cKategoriBarang.setSelectedItem(model.getValueAt(modelRow, 2).toString());
        cSatuanBarang.setSelectedItem(model.getValueAt(modelRow, 3).toString());
        tHargaJual.setText(model.getValueAt(modelRow, 4).toString());
        tStokAwal.setText(model.getValueAt(modelRow, 5).toString());

        String status = model.getValueAt(modelRow, 6).toString();
        btnStatusBarang.setSelected("Tersedia".equalsIgnoreCase(status));
    }//GEN-LAST:event_tDataBarangMouseClicked

    private void btnBatalBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalBarangActionPerformed
        // TODO add your handling code here:
        bersihkanForm();
    }//GEN-LAST:event_btnBatalBarangActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatalBarang;
    private javax.swing.JButton btnSimpanBarang;
    private javax.swing.JToggleButton btnStatusBarang;
    private javax.swing.JComboBox<String> cKategoriBarang;
    private javax.swing.JComboBox<String> cSatuanBarang;
    private javax.swing.JPanel containerDaftarBarang;
    private javax.swing.JPanel containerKeranjang;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel keranjangIsi;
    private javax.swing.JLabel lblJudulDaftar;
    private javax.swing.JLabel lblRupiahBarang;
    private javax.swing.JLabel lblRupiahBarang1;
    private javax.swing.JLabel lblStatusBarang;
    private javax.swing.JLabel lblTambahBarang;
    private javax.swing.JPanel panelIsiBarang;
    private javax.swing.JPanel panelPencarian;
    private javax.swing.JTextField tCariBarang;
    private javax.swing.JScrollPane tDataBarang;
    private javax.swing.JTextField tHargaBeli;
    private javax.swing.JTextField tHargaJual;
    private javax.swing.JTextField tKodeBarang;
    private javax.swing.JTextField tNamaBarang;
    private javax.swing.JTextField tStokAwal;
    private javax.swing.JTextField tStokMinimum;
    private javax.swing.JTable tblBarang;
    // End of variables declaration//GEN-END:variables
}
