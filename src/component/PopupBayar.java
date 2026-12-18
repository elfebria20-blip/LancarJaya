/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package component;

import java.math.BigDecimal;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import config.FormatUang;
import model.modelTransaksi;
import java.util.ArrayList;
import model.modelPengguna;
import java.awt.Image;
import model.MetodePembayaran;
import model.PembayaranTunai;
import model.PembayaranQris;

/**
 *
 * @author macproi52019
 */
public class PopupBayar extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PopupBayar.class.getName());

    private BigDecimal totalBayar = BigDecimal.ZERO;
    private BigDecimal uangDibayar = BigDecimal.ZERO;
    private BigDecimal kembalian = BigDecimal.ZERO;

    private String metodePembayaran = "Tunai";
    private MetodePembayaran pembayaranAktif = new PembayaranTunai();
    private boolean pembayaranBerhasil = false;

    private java.util.List<cardKeranjang> daftarKeranjang;
    private String idPengguna;
    private String noTransaksi;
    private javax.swing.JPanel panelQris;

    private javax.swing.JPanel panelTunai;
    private javax.swing.JPanel panelKonten;
    private java.awt.CardLayout layoutMetode;

    /**
     * Creates new form PopupBayar
     */
    public PopupBayar(java.awt.Frame parent, boolean modal,
            java.util.List<cardKeranjang> keranjang,
            String idPengguna, String noTransaksi) {

        super(parent, modal);
        initComponents();
        buatPanelQris();
        buatPanelMetode();

        this.daftarKeranjang = keranjang;
        this.idPengguna = idPengguna;
        this.noTransaksi = noTransaksi;

        aturPembayaran();
    }

    // Mengatur total belanja yang harus dibayar
    public void setTotalBayar(BigDecimal total) {
        totalBayar = total;

        // Menampilkan total belanja
        jLabel3.setText(FormatUang.formatRupiah(totalBayar));

        // Mengosongkan jumlah pembayaran
        txtNominal.setText("");

        // Mengatur kembalian awal
        kembalian = BigDecimal.ZERO;
        lblKembalian.setText(FormatUang.formatRupiah(kembalian));
    }

// Mengambil hasil pembayaran
    public boolean isPembayaranBerhasil() {
        return pembayaranBerhasil;
    }

    public BigDecimal getUangDibayar() {
        return uangDibayar;
    }

    public BigDecimal getKembalian() {
        return kembalian;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    private void hitungKembalian() {
        try {
            String nominal = txtNominal.getText()
                    .replaceAll("[^0-9]", "");

            BigDecimal bayar = nominal.isEmpty()
                    ? BigDecimal.ZERO
                    : new BigDecimal(nominal);

            kembalian = pembayaranAktif.hitungKembalian(totalBayar, bayar);

            lblKembalian.setText(FormatUang.formatRupiah(kembalian));

        } catch (Exception e) {
            kembalian = BigDecimal.ZERO;
            lblKembalian.setText(FormatUang.formatRupiah(kembalian));
        }
    }

    private void aturPembayaran() {

        // Membuat pilihan Tunai dan QRIS hanya bisa dipilih satu
        ButtonGroup grupPembayaran = new ButtonGroup();
        grupPembayaran.add(btnTunai);
        grupPembayaran.add(btnQris);

        btnTunai.setSelected(true);

        // Pilihan pembayaran Tunai
        btnTunai.addActionListener(e -> {
            metodePembayaran = "Tunai";
            pembayaranAktif = new PembayaranTunai();
            tampilkanMetode("TUNAI");
            txtNominal.setEnabled(true);
            txtNominal.setText(totalBayar.setScale(0, java.math.RoundingMode.HALF_UP).toPlainString());
            hitungKembalian();

        });

        // Pilihan pembayaran QRIS
        btnQris.addActionListener(e -> {
            metodePembayaran = "QRIS";
            pembayaranAktif = new PembayaranQris();
            tampilkanMetode("QRIS");
            txtNominal.setText(totalBayar.setScale(0, java.math.RoundingMode.HALF_UP).toPlainString());
            txtNominal.setEnabled(false);
            hitungKembalian();

        });

        // Menghitung kembalian ketika nominal diubah
        txtNominal.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                hitungKembalian();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                hitungKembalian();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                hitungKembalian();
            }
        });
    }

    private void buatPanelQris() {
        panelQris = new javax.swing.JPanel(
                new java.awt.BorderLayout());

        panelQris.setBackground(new java.awt.Color(248, 248, 248));
        panelQris.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        javax.swing.ImageIcon icon = new javax.swing.ImageIcon(
                getClass().getResource("/view/icon/qris-lancar-jaya.png"));

        int lebar = 380;
        int tinggi = (icon.getIconHeight() * lebar)
                / icon.getIconWidth();

        Image gambar = icon.getImage().getScaledInstance(
                lebar, tinggi, Image.SCALE_SMOOTH);

        javax.swing.JLabel lblQris = new javax.swing.JLabel(
                new javax.swing.ImageIcon(gambar));

        lblQris.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.JLabel lblPesan = new javax.swing.JLabel(
                "Scan QRIS GoPay untuk melakukan pembayaran",
                javax.swing.SwingConstants.CENTER);

        lblPesan.setFont(new java.awt.Font(
                "Plus Jakarta Sans", java.awt.Font.PLAIN, 12));

        panelQris.add(lblQris, java.awt.BorderLayout.CENTER);
        panelQris.add(lblPesan, java.awt.BorderLayout.SOUTH);
    }

    private void buatPanelMetode() {
        layoutMetode = new java.awt.CardLayout();

        panelKonten = new javax.swing.JPanel(layoutMetode);
        panelTunai = new javax.swing.JPanel();

        panelTunai.setLayout(new javax.swing.BoxLayout(
                panelTunai, javax.swing.BoxLayout.Y_AXIS));

        panelTunai.setBackground(panelJumlahPembayaran.getBackground());
        lblJumlahPembayaran.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        panelTunai.add(lblJumlahPembayaran);
        panelTunai.add(javax.swing.Box.createVerticalStrut(8));

        panelInput.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        panelTunai.add(panelInput);

        panelTunai.add(javax.swing.Box.createVerticalStrut(8));
        panelKembalian.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        panelTunai.add(panelKembalian);

        panelKonten.add(panelTunai, "TUNAI");
        panelKonten.add(panelQris, "QRIS");

        panelJumlahPembayaran.removeAll();
        panelJumlahPembayaran.setLayout(new java.awt.BorderLayout());
        panelJumlahPembayaran.add(panelKonten, java.awt.BorderLayout.CENTER);

        layoutMetode.show(panelKonten, "TUNAI");

        panelJumlahPembayaran.revalidate();
        panelJumlahPembayaran.repaint();
    }

    private void tampilkanMetode(String metode) {
        layoutMetode.show(panelKonten, metode);

        panelKonten.revalidate();
        panelKonten.repaint();
    }

    private void prosesPembayaran() {

        try {
            if (totalBayar == null || totalBayar.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Total pembayaran tidak valid!");
                return;
            }

            if (metodePembayaran.equals("QRIS")) {

                int konfirmasi = JOptionPane.showConfirmDialog(
                        this,
                        "Apakah pembayaran QRIS sebesar "
                        + FormatUang.formatRupiah(totalBayar)
                        + " sudah diterima dan berhasil diverifikasi?",
                        "Konfirmasi Pembayaran QRIS",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (konfirmasi != JOptionPane.YES_OPTION) {
                    return;
                }

                uangDibayar = totalBayar;
                kembalian = BigDecimal.ZERO;

            } else {

                String nominal = txtNominal.getText().trim()
                        .replaceAll("[^0-9]", "");

                if (nominal.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Masukkan nominal pembayaran!");
                    return;
                }

                uangDibayar = new BigDecimal(nominal);

                if (uangDibayar.compareTo(BigDecimal.ZERO) <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Nominal pembayaran harus lebih dari Rp0!");
                    return;
                }

                if (uangDibayar.compareTo(totalBayar) < 0) {
                    JOptionPane.showMessageDialog(this,
                            "Uang pembayaran masih kurang!");
                    return;
                }

                kembalian = uangDibayar.subtract(totalBayar);
            }

            java.util.List<Object[]> detailKeranjang = new ArrayList<>();

            for (cardKeranjang card : daftarKeranjang) {
                detailKeranjang.add(new Object[]{
                    card.getKodeBarang(),
                    card.getNamaBarang(),
                    card.getJumlah(),
                    card.getHargaBarang(),
                    card.getSubtotal()
                });
            }

            modelTransaksi model = new modelTransaksi();

            boolean berhasil = model.simpanTransaksi(
                    noTransaksi,
                    idPengguna,
                    totalBayar,
                    metodePembayaran,
                    uangDibayar,
                    kembalian,
                    detailKeranjang
            );

            if (!berhasil) {
                JOptionPane.showMessageDialog(this,
                        "Transaksi gagal disimpan ke database!");
                return;
            }

            pembayaranBerhasil = true;

            modelPengguna penggunaModel = new modelPengguna();
            String namaKasir = penggunaModel.getNamaPenggunaById(idPengguna);

            PratinjauStruk preview = new PratinjauStruk(
                    daftarKeranjang,
                    noTransaksi,
                    namaKasir
            );

            preview.setDataPembayaran(
                    totalBayar,
                    metodePembayaran,
                    uangDibayar,
                    kembalian
            );

            preview.setLocationRelativeTo(null);
            preview.setVisible(true);

            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan nominal pembayaran yang valid!");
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

        popupBayar = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        panelHitung = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        btnTunai = new javax.swing.JToggleButton();
        btnQris = new javax.swing.JToggleButton();
        jLabel5 = new javax.swing.JLabel();
        panelJumlahPembayaran = new javax.swing.JPanel();
        panelInput = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtNominal = new javax.swing.JTextField();
        lblJumlahPembayaran = new javax.swing.JLabel();
        panelKembalian = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblKembalian = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnProses = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBounds(new java.awt.Rectangle(0, 0, 450, 575));
        setMinimumSize(new java.awt.Dimension(450, 460));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(448, 420));
        setResizable(false);

        popupBayar.setBackground(new java.awt.Color(255, 255, 255));
        popupBayar.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(244, 242, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));
        jPanel1.setPreferredSize(new java.awt.Dimension(448, 60));

        jLabel1.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 20)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-wallet-20.png"))); // NOI18N
        jLabel1.setText("Pembayaran");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        popupBayar.add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panelHitung.setBackground(new java.awt.Color(244, 242, 255));

        jLabel2.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 18)); // NOI18N
        jLabel2.setText("Total ");

        jLabel3.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(214, 4, 39));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Rp 0");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        btnTunai.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        btnTunai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-cash-20.png"))); // NOI18N
        btnTunai.setText("Tunai");
        btnTunai.setMaximumSize(new java.awt.Dimension(92, 23));
        btnTunai.setMinimumSize(new java.awt.Dimension(92, 23));
        btnTunai.setPreferredSize(new java.awt.Dimension(92, 23));

        btnQris.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        btnQris.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/icon/icons8-qr-code-20.png"))); // NOI18N
        btnQris.setText("QRIS");

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        jLabel5.setText("Metode Pembayaran");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(btnTunai, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQris, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnQris, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 55, Short.MAX_VALUE)
                    .addComponent(btnTunai, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout panelHitungLayout = new javax.swing.GroupLayout(panelHitung);
        panelHitung.setLayout(panelHitungLayout);
        panelHitungLayout.setHorizontalGroup(
            panelHitungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHitungLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        panelHitungLayout.setVerticalGroup(
            panelHitungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHitungLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelHitungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        panelJumlahPembayaran.setBackground(new java.awt.Color(255, 255, 255));

        panelInput.setBackground(new java.awt.Color(255, 255, 255));
        panelInput.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Rp");

        txtNominal.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 19)); // NOI18N
        txtNominal.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtNominal.setText("0");
        txtNominal.setBorder(null);

        javax.swing.GroupLayout panelInputLayout = new javax.swing.GroupLayout(panelInput);
        panelInput.setLayout(panelInputLayout);
        panelInputLayout.setHorizontalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(txtNominal))
        );
        panelInputLayout.setVerticalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txtNominal, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        lblJumlahPembayaran.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        lblJumlahPembayaran.setText("Jumlah Pembayaran");

        panelKembalian.setBackground(new java.awt.Color(244, 242, 255));
        panelKembalian.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        jLabel7.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(93, 63, 61));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Kembalian");

        lblKembalian.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 19)); // NOI18N
        lblKembalian.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblKembalian.setText("0");
        lblKembalian.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 24));

        javax.swing.GroupLayout panelKembalianLayout = new javax.swing.GroupLayout(panelKembalian);
        panelKembalian.setLayout(panelKembalianLayout);
        panelKembalianLayout.setHorizontalGroup(
            panelKembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKembalianLayout.createSequentialGroup()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(lblKembalian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelKembalianLayout.setVerticalGroup(
            panelKembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblKembalian, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelJumlahPembayaranLayout = new javax.swing.GroupLayout(panelJumlahPembayaran);
        panelJumlahPembayaran.setLayout(panelJumlahPembayaranLayout);
        panelJumlahPembayaranLayout.setHorizontalGroup(
            panelJumlahPembayaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelJumlahPembayaranLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJumlahPembayaran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(panelInput, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelKembalian, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        panelJumlahPembayaranLayout.setVerticalGroup(
            panelJumlahPembayaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelJumlahPembayaranLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJumlahPembayaran)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        btnProses.setBackground(new java.awt.Color(0, 102, 102));
        btnProses.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnProses.setForeground(new java.awt.Color(255, 255, 255));
        btnProses.setText("Proses & Cetak Struk");
        btnProses.addActionListener(this::btnProsesActionPerformed);

        btnBatal.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        btnBatal.setText("Batal");
        btnBatal.addActionListener(this::btnBatalActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(btnProses, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBatal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnProses, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                    .addComponent(btnBatal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHitung, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelJumlahPembayaran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(panelHitung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelJumlahPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        popupBayar.add(jPanel2, java.awt.BorderLayout.CENTER);

        getContentPane().add(popupBayar, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnProsesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProsesActionPerformed
        // TODO add your handling code here:
        prosesPembayaran();
    }//GEN-LAST:event_btnProsesActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnBatalActionPerformed

    /**
     * @param args the command line arguments
     */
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                PopupBayar dialog = new PopupBayar(
                        new javax.swing.JFrame(),
                        true,
                        new java.util.ArrayList<cardKeranjang>(),
                        "",
                        "TRX-TEST"
                );
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnProses;
    private javax.swing.JToggleButton btnQris;
    private javax.swing.JToggleButton btnTunai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel lblJumlahPembayaran;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JPanel panelHitung;
    private javax.swing.JPanel panelInput;
    private javax.swing.JPanel panelJumlahPembayaran;
    private javax.swing.JPanel panelKembalian;
    private javax.swing.JPanel popupBayar;
    private javax.swing.JTextField txtNominal;
    // End of variables declaration//GEN-END:variables
}
