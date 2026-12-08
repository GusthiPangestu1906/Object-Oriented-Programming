package com.tugas.bandara.main;

import com.tugas.bandara.assets.*;
import com.tugas.bandara.database.KoneksiDB;
import com.tugas.bandara.flights.*;
import com.tugas.bandara.infrastructure.Terminal;
import com.tugas.bandara.infrastructure.Bandara;
import com.tugas.bandara.transaction.Tiket;
import com.tugas.bandara.users.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private NumberFormat kursIndo = NumberFormat.getInstance(new Locale("id", "ID"));

    // --- KOMPONEN UI ---
    private JPanel panelLogin;
    private JPanel panelAdminContainer;
    private JPanel panelPenumpangContainer;
    
    // --- INPUT FIELDS ---
    // Pilot
    private JTextField txtPilotId, txtPilotNama, txtPilotTelp, txtPilotGaji, txtPilotShift, txtPilotLisensi;
    // Pesawat
    private JTextField txtPesawatKode, txtPesawatKapasitas, txtPesawatStatus, txtPesawatExtra, txtUpdateKode;
    // Maskapai
    private JTextField txtMaskapaiKode, txtMaskapaiNama;
    // Terminal
    private JTextField txtTerminalNama, txtTerminalGate;
    // Jadwal
    private JTextField txtJadwalNo, txtJadwalTujuan, txtJadwalHarga, txtJadwalTerminal;
    // Penumpang (User)
    private JTextField txtRegId, txtRegNama, txtRegTelp, txtRegPaspor;
    private JTextField txtBookIdPen, txtBookNoPen, txtBookKode, txtBookKursi;
    private JTextField txtHistoryId;
    
    // --- COMBO BOXES & CHECKBOX ---
    private JCheckBox chkRegKursi;
    private JComboBox<String> comboTipePesawat, comboUpdateStatus, comboJadwalPesawat, comboJadwalJenis, comboJadwalPilot, comboPesawatMaskapai;
    private JComboBox<String> comboTerminalBandara;
    private JLabel lblPesawatExtra;

    // --- TABLES ---
    private JTable tblPenumpang, tblPilot, tblPesawat, tblAdminJadwal, tblJadwal, tblHistory;
    private JTable tblMaskapai, tblTerminal;

    // --- BUTTONS ---
    private JButton btnLoginAdmin, btnLoginPenumpang, btnLogoutAdmin, btnLogoutPenumpang;
    
    // Admin Buttons (HAPUS PENUMPANG PASTI MUNCUL SEKARANG)
    private JButton btnHapusPenumpang, btnRefreshPenumpang;
    private JButton btnSimpanPilot, btnRefreshPilot, btnHapusPilot; 
    private JButton btnSimpanPesawat, btnUpdateStatus, btnRefreshPesawat, btnHapusPesawat;
    private JButton btnSimpanMaskapai, btnRefreshMaskapai, btnHapusMaskapai; 
    private JButton btnSimpanTerminal, btnRefreshTerminal, btnHapusTerminal; 
    private JButton btnSimpanJadwal, btnRefreshAdminJadwal, btnHapusJadwal;
    
    // User Buttons
    private JButton btnRegister, btnBooking, btnCekHistory, btnRefreshJadwal;

    public MainFrame() {
        initComponents();
        setTitle("Stellar Airport System");
        setSize(1200, 800); // Perlebar sedikit agar tombol muat
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void initComponents() {
        mainPanel = new JPanel(new CardLayout());
        cardLayout = (CardLayout) mainPanel.getLayout();

        setupLoginPanel();
        mainPanel.add(panelLogin, "cardLogin");

        setupAdminPanel();
        mainPanel.add(panelAdminContainer, "cardAdmin");

        setupPenumpangPanel(); 
        mainPanel.add(panelPenumpangContainer, "cardPenumpang");

        this.add(mainPanel);
    }

    // --- 1. LOGIN ---
    private void setupLoginPanel() {
        panelLogin = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); gbc.gridx = 0; gbc.gridy = 0;

        JLabel title = new JLabel("SELAMAT DATANG di STELLAR AIRPORT");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        panelLogin.add(title, gbc);
        
        gbc.gridy++;
        JLabel title_1 = new JLabel("Saya ingin tahu siapa Anda.");
        title_1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panelLogin.add(title_1, gbc);
        
        gbc.gridy++;
        btnLoginAdmin = new JButton("Staff Admin Bandara");
        btnLoginAdmin.setPreferredSize(new Dimension(250, 50));
        btnLoginAdmin.addActionListener(e -> {
            loadAllAdminData();
            cardLayout.show(mainPanel, "cardAdmin");
        });
        panelLogin.add(btnLoginAdmin, gbc);

        gbc.gridy++;
        btnLoginPenumpang = new JButton("Calon Penumpang");
        btnLoginPenumpang.setPreferredSize(new Dimension(250, 50));
        btnLoginPenumpang.addActionListener(e -> {
            loadTabelPenerbangan(tblJadwal);
            cardLayout.show(mainPanel, "cardPenumpang");
        });
        panelLogin.add(btnLoginPenumpang, gbc);
    }

    private void loadAllAdminData() {
        loadTabelMaskapai(); loadTabelTerminal();
        loadTabelPenumpang(tblPenumpang); loadTabelPilot();
        loadTabelPesawat(); loadTabelPenerbangan(tblAdminJadwal);
        loadComboPesawat(); loadComboPilot(); loadComboMaskapai(); loadComboBandara();
    }

// --- 2. ADMIN PANEL ---
    private void setupAdminPanel() {
        panelAdminContainer = new JPanel(new BorderLayout());
        JTabbedPane tabAdmin = new JTabbedPane();
        tabAdmin.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        tabAdmin.addTab("Maskapai", createPanelMaskapai());
        tabAdmin.addTab("Kelola Terminal", createPanelTerminalOnly());

        // Penumpang (Hapus Only)
        JPanel pPenumpang = new JPanel(new BorderLayout());
        tblPenumpang = new JTable(new DefaultTableModel(new Object[]{"ID", "Nama", "Telp", "Paspor"}, 0));
        JScrollPane scrollPen = new JScrollPane(tblPenumpang);
        scrollPen.setBorder(BorderFactory.createTitledBorder("Daftar Penumpang Terdaftar"));
        
        btnHapusPenumpang = new JButton("Hapus Penumpang Terpilih");
        btnHapusPenumpang.setBackground(Color.RED); btnHapusPenumpang.setForeground(Color.WHITE);
        btnHapusPenumpang.addActionListener(e -> actionHapusData(tblPenumpang, "penumpang", "id_penumpang", 0, () -> loadTabelPenumpang(tblPenumpang)));
        
        btnRefreshPenumpang = new JButton("Refresh Data");
        btnRefreshPenumpang.addActionListener(e -> loadTabelPenumpang(tblPenumpang));
        
        JPanel pBawahPen = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pBawahPen.add(btnRefreshPenumpang); 
        pBawahPen.add(btnHapusPenumpang); 
        
        pPenumpang.add(scrollPen, BorderLayout.CENTER); pPenumpang.add(pBawahPen, BorderLayout.SOUTH);
        tabAdmin.addTab("Kelola Penumpang", pPenumpang);

        tabAdmin.addTab("Kelola Pilot", createPanelPilot());
        tabAdmin.addTab("Kelola Pesawat", createPanelPesawat());

        // Jadwal
        JPanel panelKelolaJadwal = new JPanel(new BorderLayout());
        JPanel formJadwal = new JPanel(new GridBagLayout());
        formJadwal.setBorder(BorderFactory.createTitledBorder("Buat Jadwal Penerbangan"));
        GridBagConstraints gbcJ = new GridBagConstraints(); gbcJ.insets = new Insets(5, 5, 5, 5); gbcJ.fill = GridBagConstraints.HORIZONTAL; gbcJ.weightx = 0.5;

        txtJadwalNo = new JTextField(); txtJadwalTujuan = new JTextField(); txtJadwalHarga = new JTextField(); txtJadwalTerminal = new JTextField();
        comboJadwalPesawat = new JComboBox<>(); comboJadwalPilot = new JComboBox<>(); 
        comboJadwalJenis = new JComboBox<>(new String[]{"DOMESTIK", "INTERNASIONAL"});
        btnSimpanJadwal = new JButton("Terbitkan Jadwal"); btnSimpanJadwal.setBackground(new Color(0, 102, 204)); btnSimpanJadwal.setForeground(Color.WHITE);
        btnSimpanJadwal.addActionListener(e -> actionSimpanJadwal(txtJadwalTerminal));

        gbcJ.gridy=0; gbcJ.gridx=0; formJadwal.add(new JLabel("No Penerbangan:"), gbcJ); gbcJ.gridx=1; formJadwal.add(txtJadwalNo, gbcJ);
        gbcJ.gridx=2; formJadwal.add(new JLabel("Jenis:"), gbcJ); gbcJ.gridx=3; formJadwal.add(comboJadwalJenis, gbcJ);
        
        gbcJ.gridy=1; gbcJ.gridx=0; formJadwal.add(new JLabel("Kota Tujuan:"), gbcJ); gbcJ.gridx=1; formJadwal.add(txtJadwalTujuan, gbcJ);
        gbcJ.gridx=2; formJadwal.add(new JLabel("Terminal:"), gbcJ); gbcJ.gridx=3; formJadwal.add(txtJadwalTerminal, gbcJ);
        
        gbcJ.gridy=2; gbcJ.gridx=0; formJadwal.add(new JLabel("Pesawat:"), gbcJ); gbcJ.gridx=1; formJadwal.add(comboJadwalPesawat, gbcJ);
        gbcJ.gridx=2; formJadwal.add(new JLabel("Pilot:"), gbcJ); gbcJ.gridx=3; formJadwal.add(comboJadwalPilot, gbcJ);
        
        gbcJ.gridy=3; gbcJ.gridx=0; formJadwal.add(new JLabel("Harga (Rp):"), gbcJ); gbcJ.gridx=1; formJadwal.add(txtJadwalHarga, gbcJ);
        gbcJ.gridx=3; formJadwal.add(btnSimpanJadwal, gbcJ);

        tblAdminJadwal = new JTable(new DefaultTableModel(new Object[]{"No", "Rute", "Terminal", "Pesawat", "Pilot", "Jenis", "Harga"}, 0));
        btnRefreshAdminJadwal = new JButton("Refresh"); btnRefreshAdminJadwal.addActionListener(e -> {loadTabelPenerbangan(tblAdminJadwal); loadComboPesawat(); loadComboPilot();});
        btnHapusJadwal = new JButton("Hapus Jadwal Terpilih"); btnHapusJadwal.setBackground(Color.RED); btnHapusJadwal.setForeground(Color.WHITE);
        btnHapusJadwal.addActionListener(e -> actionHapusData(tblAdminJadwal, "penerbangan", "nomor_penerbangan", 0, () -> loadTabelPenerbangan(tblAdminJadwal)));
        
        JPanel pBawahJad = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBawahJad.add(btnRefreshAdminJadwal); pBawahJad.add(btnHapusJadwal); 
        panelKelolaJadwal.add(formJadwal, BorderLayout.NORTH); panelKelolaJadwal.add(new JScrollPane(tblAdminJadwal), BorderLayout.CENTER); panelKelolaJadwal.add(pBawahJad, BorderLayout.SOUTH);
        tabAdmin.addTab("Kelola Jadwal", panelKelolaJadwal);

        btnLogoutAdmin = new JButton("Logout"); btnLogoutAdmin.addActionListener(e -> cardLayout.show(mainPanel, "cardLogin"));
        panelAdminContainer.add(tabAdmin, BorderLayout.CENTER); panelAdminContainer.add(btnLogoutAdmin, BorderLayout.SOUTH);
    }

    // --- 3. PENUMPANG PANEL ---
    private void setupPenumpangPanel() {
        panelPenumpangContainer = new JPanel(new BorderLayout());
        setupPenumpangTabs(panelPenumpangContainer);
    }

    private void setupPenumpangTabs(JPanel container) {
        JTabbedPane tabPenumpang = new JTabbedPane();
        tabPenumpang.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Registrasi
        JPanel panelRegister = new JPanel(new GridLayout(6, 2, 5, 5)); 
        panelRegister.setBorder(BorderFactory.createEmptyBorder(20, 150, 20, 150));
        txtRegId = new JTextField(); txtRegNama = new JTextField(); txtRegTelp = new JTextField(); txtRegPaspor = new JTextField(); chkRegKursi = new JCheckBox("Butuh Kursi Roda");
        btnRegister = new JButton("Daftar"); btnRegister.setBackground(new Color(40, 167, 69)); btnRegister.setForeground(Color.WHITE);
        btnRegister.addActionListener(e -> actionSimpanPenumpang(txtRegId, txtRegNama, txtRegTelp, txtRegPaspor, chkRegKursi));
        panelRegister.add(new JLabel("ID:")); panelRegister.add(txtRegId); panelRegister.add(new JLabel("Nama:")); panelRegister.add(txtRegNama);
        panelRegister.add(new JLabel("Telp:")); panelRegister.add(txtRegTelp); panelRegister.add(new JLabel("Paspor:")); panelRegister.add(txtRegPaspor);
        panelRegister.add(chkRegKursi); panelRegister.add(btnRegister);
        tabPenumpang.addTab("Registrasi", panelRegister);

        // Booking
        JPanel panelBooking = new JPanel(new BorderLayout()); 
        JPanel wrapBook = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel formBook = new JPanel(new GridLayout(5, 2, 10, 10)); formBook.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); formBook.setPreferredSize(new Dimension(600, 250));
        txtBookIdPen = new JTextField(); txtBookNoPen = new JTextField(); txtBookKode = new JTextField(); txtBookKursi = new JTextField();
        btnBooking = new JButton("Booking Sekarang"); btnBooking.setBackground(new Color(0, 153, 102)); btnBooking.setForeground(Color.WHITE); btnBooking.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBooking.addActionListener(e -> actionBooking());
        formBook.add(new JLabel("ID Penumpang Anda:")); formBook.add(txtBookIdPen); formBook.add(new JLabel("Nomor Penerbangan:")); formBook.add(txtBookNoPen);
        formBook.add(new JLabel("Kode Booking:")); formBook.add(txtBookKode); formBook.add(new JLabel("Pilih Kursi:")); formBook.add(txtBookKursi);
        formBook.add(new JLabel("")); formBook.add(btnBooking);
        wrapBook.add(formBook); panelBooking.add(wrapBook, BorderLayout.NORTH);
        tabPenumpang.addTab("Buat Booking", panelBooking);

        // History
        JPanel panelHistory = new JPanel(new BorderLayout()); 
        JPanel headHist = new JPanel(); txtHistoryId = new JTextField(15); btnCekHistory = new JButton("Cari Tiket"); btnCekHistory.addActionListener(e -> loadTabelHistory());
        headHist.add(new JLabel("ID Penumpang:")); headHist.add(txtHistoryId); headHist.add(btnCekHistory);
        tblHistory = new JTable(new DefaultTableModel(new Object[]{"Kode", "Penerbangan", "Kursi", "Harga"}, 0));
        panelHistory.add(headHist, BorderLayout.NORTH); panelHistory.add(new JScrollPane(tblHistory), BorderLayout.CENTER);
        tabPenumpang.addTab("History", panelHistory);

        // Lihat Jadwal
        JPanel panelLihatJadwal = new JPanel(new BorderLayout());
        tblJadwal = new JTable(new DefaultTableModel(new Object[]{"No", "Rute", "Terminal", "Pesawat", "Pilot", "Jenis", "Harga"}, 0));
        btnRefreshJadwal = new JButton("Refresh"); btnRefreshJadwal.addActionListener(e -> loadTabelPenerbangan(tblJadwal));
        panelLihatJadwal.add(new JScrollPane(tblJadwal), BorderLayout.CENTER); panelLihatJadwal.add(btnRefreshJadwal, BorderLayout.SOUTH);
        tabPenumpang.addTab("Jadwal Penerbangan", panelLihatJadwal);

        btnLogoutPenumpang = new JButton("Logout"); btnLogoutPenumpang.addActionListener(e -> cardLayout.show(mainPanel, "cardLogin"));
        container.add(tabPenumpang, BorderLayout.CENTER); container.add(btnLogoutPenumpang, BorderLayout.SOUTH);
    }

    // --- PANEL CREATORS (ADMIN) ---
    private JPanel createPanelMaskapai() {
        JPanel p = new JPanel(new BorderLayout()); JPanel f = new JPanel(new GridLayout(3, 2, 10, 10)); f.setBorder(BorderFactory.createTitledBorder("Input Maskapai"));
        txtMaskapaiKode = new JTextField(); txtMaskapaiNama = new JTextField();
        btnSimpanMaskapai = new JButton("Simpan"); btnSimpanMaskapai.addActionListener(e -> actionSimpanMaskapai());
        f.add(new JLabel("Kode (GA):")); f.add(txtMaskapaiKode); f.add(new JLabel("Nama Maskapai:")); f.add(txtMaskapaiNama); f.add(new JLabel("")); f.add(btnSimpanMaskapai);
        tblMaskapai = new JTable(new DefaultTableModel(new Object[]{"Kode", "Nama"}, 0));
        
        btnRefreshMaskapai = new JButton("Refresh"); btnRefreshMaskapai.addActionListener(e -> loadTabelMaskapai());
        btnHapusMaskapai = new JButton("HAPUS MASKAPAI"); btnHapusMaskapai.setBackground(Color.RED); btnHapusMaskapai.setForeground(Color.WHITE);
        btnHapusMaskapai.addActionListener(e -> actionHapusData(tblMaskapai, "maskapai", "kode_maskapai", 0, () -> loadTabelMaskapai()));
        
        JPanel pBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBawah.add(btnRefreshMaskapai); pBawah.add(btnHapusMaskapai);
        p.add(f, BorderLayout.NORTH); p.add(new JScrollPane(tblMaskapai), BorderLayout.CENTER); p.add(pBawah, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createPanelTerminalOnly() {
        JPanel p = new JPanel(new BorderLayout()); 
        JPanel fTerminal = new JPanel(new GridLayout(4, 2, 5, 5)); fTerminal.setBorder(BorderFactory.createTitledBorder("Input Terminal"));
        txtTerminalNama = new JTextField(); txtTerminalGate = new JTextField(); comboTerminalBandara = new JComboBox<>();
        btnSimpanTerminal = new JButton("Simpan Terminal"); btnSimpanTerminal.setBackground(new Color(40, 167, 69)); btnSimpanTerminal.setForeground(Color.WHITE); btnSimpanTerminal.addActionListener(e -> actionSimpanTerminal());
        fTerminal.add(new JLabel("Pilih Bandara Induk:")); fTerminal.add(comboTerminalBandara); fTerminal.add(new JLabel("Nama Terminal (T3):")); fTerminal.add(txtTerminalNama);
        fTerminal.add(new JLabel("Jumlah Gate (20):")); fTerminal.add(txtTerminalGate); fTerminal.add(new JLabel("")); fTerminal.add(btnSimpanTerminal);
        tblTerminal = new JTable(new DefaultTableModel(new Object[]{"Bandara", "Terminal", "Gate", "ID"}, 0)); 
        
        btnRefreshTerminal = new JButton("Refresh"); btnRefreshTerminal.addActionListener(e -> loadTabelTerminal());
        btnHapusTerminal = new JButton("HAPUS TERMINAL"); btnHapusTerminal.setBackground(Color.RED); btnHapusTerminal.setForeground(Color.WHITE);
        btnHapusTerminal.addActionListener(e -> actionHapusData(tblTerminal, "terminal", "id_terminal", 3, () -> loadTabelTerminal())); 
        
        JPanel pBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBawah.add(btnRefreshTerminal); pBawah.add(btnHapusTerminal);
        p.add(fTerminal, BorderLayout.NORTH); p.add(new JScrollPane(tblTerminal), BorderLayout.CENTER); p.add(pBawah, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createPanelPilot() {
        JPanel p = new JPanel(new BorderLayout()); JPanel f = new JPanel(new GridLayout(4, 4, 5, 5)); f.setBorder(BorderFactory.createTitledBorder("Input Pilot"));
        txtPilotId = new JTextField(); txtPilotNama = new JTextField(); txtPilotTelp = new JTextField(); txtPilotGaji = new JTextField(); txtPilotShift = new JTextField(); txtPilotLisensi = new JTextField();
        btnSimpanPilot = new JButton("Simpan"); btnSimpanPilot.addActionListener(e -> actionSimpanPilot());
        f.add(new JLabel("ID:")); f.add(txtPilotId); f.add(new JLabel("Nama:")); f.add(txtPilotNama); f.add(new JLabel("Telp:")); f.add(txtPilotTelp); f.add(new JLabel("Gaji:")); f.add(txtPilotGaji);
        f.add(new JLabel("Shift:")); f.add(txtPilotShift); f.add(new JLabel("Lisensi:")); f.add(txtPilotLisensi); f.add(new JLabel("")); f.add(btnSimpanPilot);
        tblPilot = new JTable(new DefaultTableModel(new Object[]{"ID", "Nama", "Telp", "Gaji", "Shift", "Lisensi"}, 0)); 
        
        btnRefreshPilot = new JButton("Refresh"); btnRefreshPilot.addActionListener(e -> loadTabelPilot());
        btnHapusPilot = new JButton("HAPUS PILOT"); btnHapusPilot.setBackground(Color.RED); btnHapusPilot.setForeground(Color.WHITE);
        btnHapusPilot.addActionListener(e -> actionHapusData(tblPilot, "staff", "id_staff", 0, () -> loadTabelPilot()));
        
        JPanel pBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBawah.add(btnRefreshPilot); pBawah.add(btnHapusPilot);
        p.add(f, BorderLayout.NORTH); p.add(new JScrollPane(tblPilot), BorderLayout.CENTER); p.add(pBawah, BorderLayout.SOUTH); return p;
    }

    private JPanel createPanelPesawat() {
        JPanel p = new JPanel(new BorderLayout()); JPanel wrap = new JPanel(new GridBagLayout()); GridBagConstraints c = new GridBagConstraints(); c.fill=GridBagConstraints.HORIZONTAL; c.weightx=0.5; c.insets=new Insets(5,5,5,5);
        JPanel f = new JPanel(new GridLayout(8, 2, 5, 5)); f.setBorder(BorderFactory.createTitledBorder("Tambah Pesawat"));
        txtPesawatKode = new JTextField(); txtPesawatKapasitas = new JTextField(); txtPesawatStatus = new JTextField(); txtPesawatExtra = new JTextField();
        comboTipePesawat = new JComboBox<>(new String[]{"JET", "PROPELLER"}); comboPesawatMaskapai = new JComboBox<>();
        lblPesawatExtra = new JLabel("Jumlah Mesin:"); comboTipePesawat.addItemListener(e -> lblPesawatExtra.setText(comboTipePesawat.getSelectedItem().equals("JET") ? "Jumlah Mesin:" : "Diameter Baling:"));
        btnSimpanPesawat = new JButton("Simpan"); btnSimpanPesawat.addActionListener(e -> actionSimpanPesawat());
        f.add(new JLabel("Maskapai:")); f.add(comboPesawatMaskapai); f.add(new JLabel("Kode:")); f.add(txtPesawatKode); f.add(new JLabel("Kapasitas:")); f.add(txtPesawatKapasitas);
        f.add(new JLabel("Status:")); f.add(txtPesawatStatus); f.add(new JLabel("Tipe:")); f.add(comboTipePesawat); f.add(lblPesawatExtra); f.add(txtPesawatExtra); f.add(new JLabel("")); f.add(btnSimpanPesawat);
        JPanel u = new JPanel(new GridLayout(4, 2, 5, 5)); u.setBorder(BorderFactory.createTitledBorder("Update Status"));
        txtUpdateKode = new JTextField(); comboUpdateStatus = new JComboBox<>(new String[]{"Ready", "Maintenance"});
        btnUpdateStatus = new JButton("Update"); btnUpdateStatus.addActionListener(e -> actionUpdateStatus());
        u.add(new JLabel("Kode:")); u.add(txtUpdateKode); u.add(new JLabel("Status:")); u.add(comboUpdateStatus); u.add(new JLabel("")); u.add(btnUpdateStatus);
        c.gridx=0; wrap.add(f, c); c.gridx=1; wrap.add(u, c);
        tblPesawat = new JTable(new DefaultTableModel(new Object[]{"Maskapai", "Kode", "Kapasitas", "Status", "Tipe"}, 0)); 
        
        btnRefreshPesawat = new JButton("Refresh"); btnRefreshPesawat.addActionListener(e -> loadTabelPesawat());
        btnHapusPesawat = new JButton("HAPUS PESAWAT"); btnHapusPesawat.setBackground(Color.RED); btnHapusPesawat.setForeground(Color.WHITE);
        btnHapusPesawat.addActionListener(e -> actionHapusData(tblPesawat, "pesawat", "kode_pesawat", 1, () -> loadTabelPesawat()));
        
        JPanel pBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBawah.add(btnRefreshPesawat); pBawah.add(btnHapusPesawat);
        p.add(wrap, BorderLayout.NORTH); p.add(new JScrollPane(tblPesawat), BorderLayout.CENTER); p.add(pBawah, BorderLayout.SOUTH); return p;
    }

    // ACTIONS & HELPERS (GENERIC DELETE ADDED)
    
    private void actionHapusData(JTable table, String dbTable, String dbPK, int colIndex, Runnable reloadAction) {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Pilih baris dulu!"); return; }
        String id = table.getValueAt(row, colIndex).toString();
        if (JOptionPane.showConfirmDialog(this, "Hapus " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection c = KoneksiDB.getConnection(); PreparedStatement s = c.prepareStatement("DELETE FROM " + dbTable + " WHERE " + dbPK + "=?")) {
                if (dbTable.equals("terminal")) s.setInt(1, Integer.parseInt(id)); else s.setString(1, id);
                s.executeUpdate();
                reloadAction.run();
                JOptionPane.showMessageDialog(this, "Terhapus!");
            } catch (SQLException e) { 
                if(e.getSQLState().equals("23503")) JOptionPane.showMessageDialog(this, "Gagal: Data ini dipakai (Foreign Key)!"); 
                else JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); 
            }
        }
    }

    // UPDATE: ACTION BOOKING VALIDATION (CEK KODE BOOKING UNIK)
    private void actionBooking() { 
        try { 
            String id=txtBookIdPen.getText(), no=txtBookNoPen.getText(), kd=txtBookKode.getText(), kursi=txtBookKursi.getText(); 
            if(id.isEmpty() || no.isEmpty() || kd.isEmpty() || kursi.isEmpty()) { JOptionPane.showMessageDialog(this, "Data Tidak Lengkap"); return; }
            
            // VALIDASI KODE BOOKING UNIK
            if(cekIdSudahAda("tiket", "kode_booking", kd)) { JOptionPane.showMessageDialog(this, "Kode Booking sudah ada!\nGunakan kode lain."); return; } 
            
            Penumpang p=getPenumpangById(id); Penerbangan f=getPenerbanganByNomor(no); 
            if(p==null) { JOptionPane.showMessageDialog(this, "ID Penumpang Salah"); return; }
            if(f==null) { JOptionPane.showMessageDialog(this, "Nomor Penerbangan Salah"); return; } 
            
            new Tiket(kd, p, f, kursi).simpanKeDatabase(); 
            JOptionPane.showMessageDialog(this, "Sukses! Rp "+kursIndo.format(f.hitungTotalHarga())); 
            txtBookKode.setText(""); 
        } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } 
    }

    // VALIDASI DUPLIKAT MASKAPAI
    private void actionSimpanMaskapai() { 
        try { 
            String k=txtMaskapaiKode.getText(); 
            if(k.isEmpty()) { JOptionPane.showMessageDialog(this, "Kode Wajib!"); return; }
            
            if (cekIdSudahAda("maskapai", "kode_maskapai", k)) {
                JOptionPane.showMessageDialog(this, "Gagal: Kode Maskapai '" + k + "' sudah digunakan!", "Error Duplikasi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            new Maskapai(k, txtMaskapaiNama.getText()).simpanKeDatabase(); 
            JOptionPane.showMessageDialog(this, "Sukses"); 
            loadTabelMaskapai(); loadComboMaskapai(); 
            txtMaskapaiKode.setText(""); txtMaskapaiNama.setText("");
        } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } 
    }
    
    private void actionSimpanTerminal() { try { String n=txtTerminalNama.getText(); if(n.isEmpty()) { JOptionPane.showMessageDialog(this, "Nama Wajib!"); return; } if (cekIdSudahAda("terminal", "nama_terminal", n)) { JOptionPane.showMessageDialog(this, "Nama Terminal Ada!"); return; } String b = (String)comboTerminalBandara.getSelectedItem(); new Terminal(n, Integer.parseInt(txtTerminalGate.getText()), b.split(" - ")[0]).simpanKeDatabase(); JOptionPane.showMessageDialog(this, "Sukses"); loadTabelTerminal(); txtTerminalNama.setText(""); txtTerminalGate.setText(""); } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } }
    
    private void actionSimpanJadwal(JTextField txtTerm) { 
        try { 
            String no=txtJadwalNo.getText(), kp=(String)comboJadwalPesawat.getSelectedItem(), pil=(String)comboJadwalPilot.getSelectedItem(); 
            if(no.isEmpty()||kp==null||pil==null) {JOptionPane.showMessageDialog(this, "Data Kurang"); return;} 
            
            String asal = "Surabaya (SUB)"; 
            
            String sql = "INSERT INTO penerbangan (nomor_penerbangan, kode_pesawat, kota_asal, kota_tujuan, harga_dasar, jenis_penerbangan, pajak_lokal, pajak_imigrasi, syarat_visa, id_pilot, terminal_gate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"; 
            try(Connection c=KoneksiDB.getConnection(); PreparedStatement s=c.prepareStatement(sql)){ 
                s.setString(1,no); s.setString(2,kp); 
                s.setString(3,asal);
                s.setString(4,txtJadwalTujuan.getText()); 
                double h=Double.parseDouble(txtJadwalHarga.getText()); s.setDouble(5,h); String j=(String)comboJadwalJenis.getSelectedItem(); s.setString(6,j); if(j.equals("DOMESTIK")) { s.setDouble(7,h*0.1); s.setObject(8,null); } else { s.setObject(7,null); s.setDouble(8,h*0.2); } s.setObject(9,null); s.setString(10,pil.split(" - ")[0]); s.setString(11,txtTerm.getText()); s.executeUpdate(); JOptionPane.showMessageDialog(this,"Sukses"); loadTabelPenerbangan(tblAdminJadwal); 
            } 
        } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } 
    }

    private void actionSimpanPenumpang(JTextField id, JTextField nm, JTextField t, JTextField p, JCheckBox c) { try { if(id.getText().isEmpty()) return; if(cekIdSudahAda("penumpang", "id_penumpang", id.getText())) { JOptionPane.showMessageDialog(this, "ID Ada"); return; } new Penumpang(id.getText(), nm.getText(), t.getText(), p.getText(), c.isSelected()).simpanKeDatabase(); JOptionPane.showMessageDialog(this, "Sukses"); if(tblPenumpang!=null) loadTabelPenumpang(tblPenumpang); } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } }
    private void actionSimpanPilot() { try { String id=txtPilotId.getText(); if(id.isEmpty()) return; if(cekIdSudahAda("staff", "id_staff", id)) { JOptionPane.showMessageDialog(this, "ID Ada"); return; } new Pilot(id, txtPilotNama.getText(), txtPilotTelp.getText(), Double.parseDouble(txtPilotGaji.getText()), txtPilotShift.getText(), txtPilotLisensi.getText()).simpanKeDatabase(); JOptionPane.showMessageDialog(this, "Sukses"); loadTabelPilot(); loadComboPilot(); } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } }
    private void actionSimpanPesawat() { try { String k=txtPesawatKode.getText(), m=(String)comboPesawatMaskapai.getSelectedItem(); if(k.isEmpty()||m==null) return; if(cekIdSudahAda("pesawat", "kode_pesawat", k)) { JOptionPane.showMessageDialog(this, "Kode Ada"); return; } int kap=Integer.parseInt(txtPesawatKapasitas.getText()); if(comboTipePesawat.getSelectedItem().equals("JET")) new PesawatJet(k, kap, txtPesawatStatus.getText(), Integer.parseInt(txtPesawatExtra.getText()), m.split(" - ")[0]).simpanKeDatabase(); else new PesawatPropeller(k, kap, txtPesawatStatus.getText(), Double.parseDouble(txtPesawatExtra.getText()), m.split(" - ")[0]).simpanKeDatabase(); JOptionPane.showMessageDialog(this, "Sukses"); loadTabelPesawat(); loadComboPesawat(); } catch(Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); } }
    private void actionHapusPenumpang() { actionHapusData(tblPenumpang, "penumpang", "id_penumpang", 0, () -> loadTabelPenumpang(tblPenumpang)); } // Wrapper
    private void actionUpdateStatus() { try(Connection c=KoneksiDB.getConnection(); PreparedStatement s=c.prepareStatement("UPDATE pesawat SET status=? WHERE kode_pesawat=?")) { s.setString(1,(String)comboUpdateStatus.getSelectedItem()); s.setString(2,txtUpdateKode.getText()); s.executeUpdate(); loadTabelPesawat(); } catch(Exception e){} }

    // --- LOADERS ---
    private void loadTabelMaskapai() { DefaultTableModel m=(DefaultTableModel)tblMaskapai.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT * FROM maskapai")) { while(rs.next()) m.addRow(new Object[]{rs.getString(1),rs.getString(2)}); } catch(Exception e){} }
    private void loadTabelTerminal() { DefaultTableModel m=(DefaultTableModel)tblTerminal.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT * FROM terminal")) { while(rs.next()) m.addRow(new Object[]{rs.getString(2),rs.getString(3),rs.getInt(4), rs.getInt(1)}); } catch(Exception e){} } // ID added at end
    private void loadTabelPenumpang(JTable t) { DefaultTableModel m=(DefaultTableModel)t.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT * FROM penumpang")) { while(rs.next()) m.addRow(new Object[]{rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4)}); } catch(Exception e){} }
    private void loadTabelPilot() { DefaultTableModel m=(DefaultTableModel)tblPilot.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT * FROM pilot p JOIN staff s ON p.id_staff = s.id_staff")) { while(rs.next()) m.addRow(new Object[]{rs.getString("id_staff"),rs.getString("nama_lengkap"),rs.getString("no_telp"),kursIndo.format(rs.getDouble("gaji")),rs.getString("shift"),rs.getString("lisensi_terbang")}); } catch(Exception e){} }
    private void loadTabelPesawat() { DefaultTableModel m=(DefaultTableModel)tblPesawat.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT p.*, m.nama_maskapai FROM pesawat p LEFT JOIN maskapai m ON p.kode_maskapai=m.kode_maskapai")) { while(rs.next()) m.addRow(new Object[]{rs.getString("nama_maskapai"),rs.getString("kode_pesawat"),rs.getInt("kapasitas"),rs.getString("status"),rs.getString("tipe_pesawat")}); } catch(Exception e){} }
    private void loadTabelPenerbangan(JTable t) { DefaultTableModel m=(DefaultTableModel)t.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT pn.*, s.nama_lengkap, p.kode_pesawat FROM penerbangan pn LEFT JOIN staff s ON pn.id_pilot=s.id_staff LEFT JOIN pesawat p ON pn.kode_pesawat=p.kode_pesawat")) { while(rs.next()) { String term = rs.getString("terminal_gate")==null?"-":rs.getString("terminal_gate"); m.addRow(new Object[]{rs.getString("nomor_penerbangan"),rs.getString("kota_asal")+"->"+rs.getString("kota_tujuan"),term,rs.getString("kode_pesawat"),rs.getString("nama_lengkap"),rs.getString("jenis_penerbangan"),kursIndo.format(rs.getDouble("harga_dasar"))}); } } catch(Exception e){} }
    private void loadTabelHistory() { DefaultTableModel m=(DefaultTableModel)tblHistory.getModel(); m.setRowCount(0); try(Connection c=KoneksiDB.getConnection(); PreparedStatement s=c.prepareStatement("SELECT * FROM tiket WHERE id_penumpang=?")) { s.setString(1,txtHistoryId.getText()); ResultSet rs=s.executeQuery(); while(rs.next()) m.addRow(new Object[]{rs.getString("kode_booking"),rs.getString("nomor_penerbangan"),rs.getString("nomor_kursi"),kursIndo.format(rs.getDouble("total_harga"))}); } catch(Exception e){} }
    
    private void loadComboMaskapai() { comboPesawatMaskapai.removeAllItems(); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT * FROM maskapai")) { while(rs.next()) comboPesawatMaskapai.addItem(rs.getString(1)+" - "+rs.getString(2)); } catch(Exception e){} }
    private void loadComboBandara() { comboTerminalBandara.removeAllItems(); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT * FROM bandara")) { while(rs.next()) comboTerminalBandara.addItem(rs.getString(1)+" - "+rs.getString(2)); } catch(Exception e){} }
    private void loadComboPesawat() { comboJadwalPesawat.removeAllItems(); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT kode_pesawat FROM pesawat WHERE status='Ready'")) { while(rs.next()) comboJadwalPesawat.addItem(rs.getString(1)); } catch(Exception e){} }
    private void loadComboPilot() { comboJadwalPilot.removeAllItems(); try(Connection c=KoneksiDB.getConnection(); ResultSet rs=c.createStatement().executeQuery("SELECT p.id_staff, s.nama_lengkap FROM pilot p JOIN staff s ON p.id_staff=s.id_staff")) { while(rs.next()) comboJadwalPilot.addItem(rs.getString(1)+" - "+rs.getString(2)); } catch(Exception e){} }
    
    private boolean cekIdSudahAda(String t, String c, String v) { try(Connection x=KoneksiDB.getConnection(); PreparedStatement s=x.prepareStatement("SELECT 1 FROM "+t+" WHERE "+c+"=?")) { s.setString(1,v); return s.executeQuery().next(); } catch(Exception e) { return false; } }
    private Penumpang getPenumpangById(String id) { try(Connection x=KoneksiDB.getConnection(); PreparedStatement s=x.prepareStatement("SELECT * FROM penumpang WHERE id_penumpang=?")) { s.setString(1,id); ResultSet rs=s.executeQuery(); if(rs.next()) return new Penumpang(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getBoolean(5)); } catch(Exception e){} return null; }
    private Penerbangan getPenerbanganByNomor(String no) { try(Connection x=KoneksiDB.getConnection(); PreparedStatement s=x.prepareStatement("SELECT * FROM penerbangan WHERE nomor_penerbangan=?")) { s.setString(1,no); ResultSet rs=s.executeQuery(); if(rs.next()) { Pesawat p=new PesawatJet(rs.getString("kode_pesawat"),0,"",0,""); if(rs.getString("jenis_penerbangan").equals("DOMESTIK")) return new PenerbanganDomestik(no,rs.getString("kota_asal"),rs.getString("kota_tujuan"),rs.getDouble("harga_dasar"),p); else return new PenerbanganInternasional(no,rs.getString("kota_asal"),rs.getString("kota_tujuan"),rs.getDouble("harga_dasar"),p,rs.getString("syarat_visa")); } } catch(Exception e){} return null; }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true)); }
}