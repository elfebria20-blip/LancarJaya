/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import model.modelPengguna;
import model.session;

/**
 *
 * @author macproi52019
 */
public class FrameMain extends javax.swing.JFrame {

    private modelPengguna penggunaLogin;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameMain.class.getName());

    /**
     * Creates new form FrameMain
     */
    public FrameMain() {
        this(null);
    }

    public FrameMain(modelPengguna pengguna) {
        initComponents();

        this.penggunaLogin = pengguna;

        aturTampilanModern();
        aturHakAkses();
        tampilkanTanggalJam();

        if (penggunaLogin != null) {
            lblMasukSebagai.setText(
                    "Masuk sebagai : " + penggunaLogin.getPeran()
            );
        }

        if (session.isKasir()) {
            setMenuAktif(btnTransaksi);
            tampilkanPanel(new panelTransaksi(penggunaLogin.getId_pengguna()));
        } else {
            setMenuAktif(btnTransaksi);

            if (penggunaLogin != null) {
                tampilkanPanel(new panelTransaksi(
                        penggunaLogin.getId_pengguna()
                ));
            } else {
                tampilkanPanel(new panelKategori());
            }
        }
        setLocationRelativeTo(null);
    }

    private void tampilkanPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void aturHakAkses() {

        boolean pemilik = session.isPemilik();

        btnDataBarang.setVisible(pemilik);
        btnKategori.setVisible(pemilik);
        btnBarangMasuk.setVisible(pemilik);
        btnPengguna.setVisible(pemilik);
        btnLaporan.setVisible(pemilik);
    }

    private void tampilkanTanggalJam() {
        Timer timer = new Timer(1000, e -> {
            SimpleDateFormat format
                    = new SimpleDateFormat("EEEE, dd MMMM yyyy | HH.mm.ss");

            lblTanggalJam.setText(format.format(new Date()));
        });

        timer.start();
    }

    private final Color WARNA_UTAMA = new Color(0, 143, 131);
    private final Color WARNA_AKTIF = new Color(230, 244, 241);
    private final Color WARNA_HOVER = new Color(245, 248, 250);
    private final Color WARNA_TEKS = new Color(100, 116, 139);

    private JButton menuAktif;

    private void aturTampilanModern() {

        Color putih = Color.WHITE;
        Color background = new Color(245, 247, 250);

        // Background utama
        getContentPane().setBackground(background);
        contentPanel.setBackground(background);

        // Header
        headerPanel.setBackground(putih);
        jPanel1.setBackground(putih);
        jPanel2.setBackground(putih);

        // Sidebar
        sidebarPanel.setBackground(putih);
        jPanel4.setBackground(putih);
        jPanel3.setBackground(putih);

        // Identitas toko
        lblToko.setForeground(WARNA_UTAMA);
        txtToko.setForeground(WARNA_TEKS);

        // Informasi pengguna dan tanggal
        lblMasukSebagai.setForeground(WARNA_TEKS);
        lblTanggalJam.setForeground(WARNA_TEKS);

        // Pengaturan tombol menu
        aturTombolMenu(btnTransaksi);
        aturTombolMenu(btnCariBarang);
        aturTombolMenu(btnDataBarang);
        aturTombolMenu(btnKategori);
        aturTombolMenu(btnBarangMasuk);
        aturTombolMenu(btnPengguna);
        aturTombolMenu(btnLaporan);

        // Tombol logout
        btnLogout.setBackground(putih);
        btnLogout.setForeground(WARNA_TEKS);
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setContentAreaFilled(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void setMenuAktif(JButton tombol) {

    JButton[] daftarMenu = {
        btnTransaksi,
        btnCariBarang,
        btnDataBarang,
        btnKategori,
        btnBarangMasuk,
        btnPengguna,
        btnLaporan
    };

    // Semua menu kembali ke kondisi normal
    for (JButton menu : daftarMenu) {
        menu.setForeground(WARNA_TEKS);
        menu.setBackground(Color.WHITE);

        menu.setFont(new java.awt.Font(
                "Plus Jakarta Sans",
                java.awt.Font.PLAIN,
                14
        ));
    }

    // Menu yang sedang dipilih
    menuAktif = tombol;

    tombol.setBackground(new Color(185, 238, 238));
    tombol.setForeground(WARNA_UTAMA);

    tombol.setFont(new java.awt.Font(
            "Plus Jakarta Sans",
            java.awt.Font.BOLD,
            14
    ));
}

    private void aturTombolMenu(JButton tombol) {

    tombol.setFont(new java.awt.Font(
            "Plus Jakarta Sans",
            java.awt.Font.PLAIN,
            14
    ));

    tombol.setForeground(WARNA_TEKS);
    tombol.setBackground(Color.WHITE);

    tombol.setBorder(
            BorderFactory.createEmptyBorder(10, 23, 10, 10)
    );

    tombol.setBorderPainted(false);
    tombol.setFocusPainted(false);

    // Supaya warna background tombol bisa terlihat
    tombol.setContentAreaFilled(true);
    tombol.setOpaque(true);

    tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
    tombol.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    tombol.setIconTextGap(14);
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        containerTxtHeader = new javax.swing.JPanel();
        lblToko = new javax.swing.JLabel();
        txtToko = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblTanggalJam = new javax.swing.JLabel();
        lblMasukSebagai = new javax.swing.JLabel();
        sidebarPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        btnLogout = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        btnTransaksi = new javax.swing.JButton();
        btnCariBarang = new javax.swing.JButton();
        btnDataBarang = new javax.swing.JButton();
        btnKategori = new javax.swing.JButton();
        btnBarangMasuk = new javax.swing.JButton();
        btnPengguna = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        contentPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        headerPanel.setBackground(new java.awt.Color(255, 255, 255));
        headerPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        headerPanel.setMinimumSize(new java.awt.Dimension(1280, 81));
        headerPanel.setPreferredSize(new java.awt.Dimension(1280, 80));
        headerPanel.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(204, 204, 204)));
        jPanel1.setMinimumSize(new java.awt.Dimension(205, 80));
        jPanel1.setPreferredSize(new java.awt.Dimension(205, 80));

        containerTxtHeader.setBackground(new java.awt.Color(255, 255, 255));
        containerTxtHeader.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        containerTxtHeader.setMinimumSize(new java.awt.Dimension(134, 45));
        containerTxtHeader.setPreferredSize(new java.awt.Dimension(134, 45));
        containerTxtHeader.setLayout(new java.awt.BorderLayout());

        lblToko.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        lblToko.setForeground(new java.awt.Color(0, 102, 102));
        lblToko.setText("LANCAR JAYA");
        lblToko.setMaximumSize(new java.awt.Dimension(134, 26));
        lblToko.setMinimumSize(new java.awt.Dimension(134, 26));
        lblToko.setPreferredSize(new java.awt.Dimension(134, 26));
        containerTxtHeader.add(lblToko, java.awt.BorderLayout.CENTER);

        txtToko.setText("Toko Sembako");
        txtToko.setAlignmentY(0.0F);
        txtToko.setMaximumSize(new java.awt.Dimension(83, 19));
        txtToko.setMinimumSize(new java.awt.Dimension(83, 19));
        txtToko.setPreferredSize(new java.awt.Dimension(83, 19));
        containerTxtHeader.add(txtToko, java.awt.BorderLayout.PAGE_END);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(containerTxtHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(13, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(containerTxtHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        headerPanel.add(jPanel1, java.awt.BorderLayout.LINE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setMinimumSize(new java.awt.Dimension(1075, 79));

        lblTanggalJam.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        lblTanggalJam.setForeground(new java.awt.Color(72, 86, 106));
        lblTanggalJam.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTanggalJam.setText("Kamis, 22 Oktober 2026 | 10.15");
        lblTanggalJam.setMaximumSize(new java.awt.Dimension(210, 21));
        lblTanggalJam.setMinimumSize(new java.awt.Dimension(210, 21));
        lblTanggalJam.setPreferredSize(new java.awt.Dimension(1001, 24));

        lblMasukSebagai.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        lblMasukSebagai.setText("Masuk sebagai : Pemilik");
        lblMasukSebagai.setMaximumSize(new java.awt.Dimension(188, 20));
        lblMasukSebagai.setMinimumSize(new java.awt.Dimension(188, 20));
        lblMasukSebagai.setPreferredSize(new java.awt.Dimension(188, 20));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblMasukSebagai, javax.swing.GroupLayout.PREFERRED_SIZE, 465, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 57, Short.MAX_VALUE)
                .addComponent(lblTanggalJam, javax.swing.GroupLayout.PREFERRED_SIZE, 513, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMasukSebagai, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTanggalJam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        headerPanel.add(jPanel2, java.awt.BorderLayout.CENTER);

        getContentPane().add(headerPanel, java.awt.BorderLayout.PAGE_START);

        sidebarPanel.setBackground(new java.awt.Color(255, 255, 255));
        sidebarPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(204, 204, 204)));
        sidebarPanel.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        sidebarPanel.setMinimumSize(new java.awt.Dimension(205, 640));
        sidebarPanel.setPreferredSize(new java.awt.Dimension(205, 640));
        sidebarPanel.setLayout(new java.awt.BorderLayout());

        jPanel3.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(204, 204, 204)));
        jPanel3.setMinimumSize(new java.awt.Dimension(190, 57));
        jPanel3.setPreferredSize(new java.awt.Dimension(190, 57));
        jPanel3.setLayout(new java.awt.BorderLayout());

        btnLogout.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(100, 116, 139));
        btnLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-logout-20.png"))); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 23, 1, 1));
        btnLogout.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLogout.setIconTextGap(14);
        btnLogout.setMaximumSize(new java.awt.Dimension(111, 22));
        btnLogout.setMinimumSize(new java.awt.Dimension(111, 22));
        btnLogout.setPreferredSize(new java.awt.Dimension(111, 22));
        btnLogout.addActionListener(this::btnLogoutActionPerformed);
        jPanel3.add(btnLogout, java.awt.BorderLayout.CENTER);

        sidebarPanel.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setRequestFocusEnabled(false);

        btnTransaksi.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnTransaksi.setForeground(new java.awt.Color(100, 116, 139));
        btnTransaksi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-transaction-approved-20.png"))); // NOI18N
        btnTransaksi.setText("Transaksi");
        btnTransaksi.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnTransaksi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTransaksi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnTransaksi.setIconTextGap(14);
        btnTransaksi.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnTransaksi.setMaximumSize(new java.awt.Dimension(190, 57));
        btnTransaksi.setMinimumSize(new java.awt.Dimension(190, 57));
        btnTransaksi.setPreferredSize(new java.awt.Dimension(190, 57));
        btnTransaksi.addActionListener(this::btnTransaksiActionPerformed);

        btnCariBarang.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnCariBarang.setForeground(new java.awt.Color(100, 116, 139));
        btnCariBarang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-search-20.png"))); // NOI18N
        btnCariBarang.setText("Cari Barang");
        btnCariBarang.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnCariBarang.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCariBarang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCariBarang.setIconTextGap(14);
        btnCariBarang.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnCariBarang.setMaximumSize(new java.awt.Dimension(190, 57));
        btnCariBarang.setMinimumSize(new java.awt.Dimension(190, 57));
        btnCariBarang.setPreferredSize(new java.awt.Dimension(190, 57));
        btnCariBarang.addActionListener(this::btnCariBarangActionPerformed);

        btnDataBarang.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnDataBarang.setForeground(new java.awt.Color(100, 116, 139));
        btnDataBarang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-product-20.png"))); // NOI18N
        btnDataBarang.setText("Data Barang");
        btnDataBarang.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnDataBarang.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDataBarang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDataBarang.setIconTextGap(14);
        btnDataBarang.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnDataBarang.setMaximumSize(new java.awt.Dimension(190, 57));
        btnDataBarang.setMinimumSize(new java.awt.Dimension(190, 57));
        btnDataBarang.setPreferredSize(new java.awt.Dimension(190, 57));
        btnDataBarang.addActionListener(this::btnDataBarangActionPerformed);

        btnKategori.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnKategori.setForeground(new java.awt.Color(100, 116, 139));
        btnKategori.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-labels-20.png"))); // NOI18N
        btnKategori.setText("Kategori");
        btnKategori.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnKategori.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnKategori.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnKategori.setIconTextGap(14);
        btnKategori.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnKategori.setMaximumSize(new java.awt.Dimension(190, 57));
        btnKategori.setMinimumSize(new java.awt.Dimension(190, 57));
        btnKategori.setPreferredSize(new java.awt.Dimension(190, 57));
        btnKategori.addActionListener(this::btnKategoriActionPerformed);

        btnBarangMasuk.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnBarangMasuk.setForeground(new java.awt.Color(100, 116, 139));
        btnBarangMasuk.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-truck-20.png"))); // NOI18N
        btnBarangMasuk.setText("Barang Masuk");
        btnBarangMasuk.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnBarangMasuk.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBarangMasuk.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnBarangMasuk.setIconTextGap(14);
        btnBarangMasuk.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnBarangMasuk.setMaximumSize(new java.awt.Dimension(190, 57));
        btnBarangMasuk.setMinimumSize(new java.awt.Dimension(190, 57));
        btnBarangMasuk.setPreferredSize(new java.awt.Dimension(190, 57));
        btnBarangMasuk.addActionListener(this::btnBarangMasukActionPerformed);

        btnPengguna.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnPengguna.setForeground(new java.awt.Color(100, 116, 139));
        btnPengguna.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-user-20.png"))); // NOI18N
        btnPengguna.setText("Pengguna");
        btnPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnPengguna.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPengguna.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPengguna.setIconTextGap(14);
        btnPengguna.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnPengguna.setMaximumSize(new java.awt.Dimension(190, 57));
        btnPengguna.setMinimumSize(new java.awt.Dimension(190, 57));
        btnPengguna.setPreferredSize(new java.awt.Dimension(190, 57));
        btnPengguna.addActionListener(this::btnPenggunaActionPerformed);

        btnLaporan.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnLaporan.setForeground(new java.awt.Color(100, 116, 139));
        btnLaporan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-report-20.png"))); // NOI18N
        btnLaporan.setText("Laporan");
        btnLaporan.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 23, 0, 4));
        btnLaporan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLaporan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLaporan.setIconTextGap(14);
        btnLaporan.setMargin(new java.awt.Insets(2, 90, 3, 14));
        btnLaporan.setMaximumSize(new java.awt.Dimension(190, 57));
        btnLaporan.setMinimumSize(new java.awt.Dimension(190, 57));
        btnLaporan.setPreferredSize(new java.awt.Dimension(190, 57));
        btnLaporan.addActionListener(this::btnLaporanActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnCariBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
            .addComponent(btnDataBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
            .addComponent(btnKategori, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
            .addComponent(btnBarangMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
            .addComponent(btnPengguna, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
            .addComponent(btnLaporan, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(btnTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnDataBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnBarangMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(69, Short.MAX_VALUE))
        );

        sidebarPanel.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(sidebarPanel, java.awt.BorderLayout.LINE_START);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(contentPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransaksiActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnTransaksi);

        if (penggunaLogin == null) {
            JOptionPane.showMessageDialog(this,
                    "Silakan login terlebih dahulu.");
            return;
        }

        tampilkanPanel(new panelTransaksi(penggunaLogin.getId_pengguna()));

    }//GEN-LAST:event_btnTransaksiActionPerformed

    private void btnCariBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariBarangActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnCariBarang);
        tampilkanPanel(new panelCariBarang());
    }//GEN-LAST:event_btnCariBarangActionPerformed

    private void btnDataBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataBarangActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnDataBarang);

        if (penggunaLogin == null) {
            JOptionPane.showMessageDialog(this,
                    "Silakan login terlebih dahulu!");
            return;
        }

        tampilkanPanel(new panelDataBarang(
                penggunaLogin.getId_pengguna()
        ));
    }//GEN-LAST:event_btnDataBarangActionPerformed

    private void btnKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKategoriActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnKategori);
        tampilkanPanel(new panelKategori());
    }//GEN-LAST:event_btnKategoriActionPerformed

    private void btnBarangMasukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBarangMasukActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnBarangMasuk);

        if (penggunaLogin == null) {
            JOptionPane.showMessageDialog(this, "Silakan login terlebih dahulu.");
            return;
        }

        tampilkanPanel(new panelBarangMasuk(penggunaLogin.getId_pengguna()));
    }//GEN-LAST:event_btnBarangMasukActionPerformed

    private void btnPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenggunaActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnPengguna);
        tampilkanPanel(new panelPengguna());
    }//GEN-LAST:event_btnPenggunaActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnLaporan);
        tampilkanPanel(new panelLaporan());
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        setMenuAktif(btnLogout);
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin logout?",
                "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            new FrameLogin().setVisible(true);
            this.dispose();
        }

    }//GEN-LAST:event_btnLogoutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        // Mengatur tampilan menggunakan FlatLaf
        try {
            javax.swing.UIManager.setLookAndFeel(
                    new com.formdev.flatlaf.FlatLightLaf()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Menjalankan aplikasi
        java.awt.EventQueue.invokeLater(() -> {
            new FrameMain().setVisible(true);
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBarangMasuk;
    private javax.swing.JButton btnCariBarang;
    private javax.swing.JButton btnDataBarang;
    private javax.swing.JButton btnKategori;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPengguna;
    private javax.swing.JButton btnTransaksi;
    private javax.swing.JPanel containerTxtHeader;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel lblMasukSebagai;
    private javax.swing.JLabel lblTanggalJam;
    private javax.swing.JLabel lblToko;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JLabel txtToko;
    // End of variables declaration//GEN-END:variables
}
