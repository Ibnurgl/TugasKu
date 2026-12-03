package tampilan;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;
import database.TugasController;
import database.TugasReportItem;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;
import tampilan.komponen.ModernDatePicker;

public class FormTugas extends javax.swing.JFrame {

    private static final String FONT_FAMILY = "Segoe UI";

    private static final Color COLOR_HEADER_BG = new Color(0x1E293B);
    private static final Color COLOR_HEADER_SUB = new Color(0x94A3B8);
    private static final Color COLOR_APP_BG = new Color(0xF1F5F9);
    private static final Color COLOR_CARD_BG = Color.WHITE;
    private static final Color COLOR_CARD_BORDER = new Color(0xE2E8F0);
    private static final Color COLOR_TEXT_PRIMARY = new Color(0x0F172A);
    private static final Color COLOR_TEXT_MUTED = new Color(0x64748B);

    private static final Color COLOR_PRIMARY_BG = new Color(0x2563EB);
    private static final Color COLOR_SECONDARY_BG = new Color(0xDBEAFE);
    private static final Color COLOR_SECONDARY_FG = new Color(0x1D4ED8);
    private static final Color COLOR_NEUTRAL_BG = new Color(0xE2E8F0);
    private static final Color COLOR_NEUTRAL_FG = new Color(0x334155);
    private static final Color COLOR_DANGER_BG = new Color(0xDC2626);
    private static final Color COLOR_PRINT_BG = new Color(0x334155);
    private static final Color COLOR_ALT_ROW = new Color(0xF8FAFC);

    private final database.TugasController controller;
    private ModernDatePicker dateDeadline;
    private JTextField txtCari;
    private TableRowSorter<DefaultTableModel> rowSorter;

    public FormTugas() {
        initComponents();
        setupModernUI();
        org.springframework.context.ApplicationContext ctx =
                new org.springframework.context.annotation.AnnotationConfigApplicationContext(config.AppConfig.class);
        controller = ctx.getBean(database.TugasController.class);
        tampilData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNamaTugas = new javax.swing.JTextField();
        txtDeadline = new javax.swing.JTextField();
        cbMatkul = new javax.swing.JComboBox();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTugas = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        jLabel1.setText("Sistem Manajemen Tugas");
        jLabel1.setPreferredSize(new java.awt.Dimension(125, 14));

        jLabel2.setText("Nama Tugas");

        jLabel3.setText("Mata Kuliah");

        jLabel4.setText("Deadline");

        txtNamaTugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaTugasActionPerformed(evt);
            }
        });

        txtDeadline.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDeadlineActionPerformed(evt);
            }
        });

        cbMatkul.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Pengel. Proyek Perangkat Lunak", "Rekayasa Perangkat Lunak 2", "Forensik Teknologi Informasi", "Sistem Multimedia", "Pemodelan dan Simulasi", "Robotika Cerdas", "Praktikum Robotika Cerdas", "Algoritma Deep Learning", "Teknik Kompilasi", "Bahasa inggris Bisnis 1" }));
        cbMatkul.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbMatkulActionPerformed(evt);
            }
        });

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        tblTugas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nama Tugas", "Mata Kuliah", "Deadline"
            }
        ));
        tblTugas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTugasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTugas);

        jLabel5.setFont(new java.awt.Font("Book Antiqua", 3, 10)); // NOI18N
        jLabel5.setText("TugasKu");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(btnSimpan)
                .addGap(18, 18, 18)
                .addComponent(btnReset)
                .addGap(18, 18, 18)
                .addComponent(btnHapus)
                .addGap(18, 18, 18)
                .addComponent(btnUbah)
                .addGap(18, 18, 18)
                .addComponent(btnCetak)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDeadline)
                    .addComponent(cbMatkul, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNamaTugas, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(128, 128, 128))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNamaTugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbMatkul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDeadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnReset)
                    .addComponent(btnHapus)
                    .addComponent(btnUbah)
                    .addComponent(btnCetak))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbMatkulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbMatkulActionPerformed
    }//GEN-LAST:event_cbMatkulActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        try {
            if (txtNamaTugas.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Nama Tugas tidak boleh kosong!");
                return;
            }
            controller.simpan(
                    txtNamaTugas.getText().trim(),
                    cbMatkul.getSelectedItem().toString(),
                    dateDeadline.getFormattedDate()
            );
            javax.swing.JOptionPane.showMessageDialog(this, "Data Tugas Berhasil Disimpan!");
            resetForm();
            tampilData();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void txtNamaTugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaTugasActionPerformed
    }//GEN-LAST:event_txtNamaTugasActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        try {
            // Hanya tolak jika pengguna belum memilih baris tabel DAN kotak Nama Tugas kosong
            if (tblTugas.getSelectedRow() < 0 && txtNamaTugas.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris di tabel atau ketik Nama Tugas yang ingin dihapus!");
                return;
            }

            int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus tugas ini?", "Konfirmasi",
                    javax.swing.JOptionPane.YES_NO_OPTION);

            if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
                controller.hapus(txtNamaTugas.getText().trim());
                javax.swing.JOptionPane.showMessageDialog(this, "Data Tugas Berhasil Dihapus!");
                resetForm();
                tampilData();
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void txtDeadlineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDeadlineActionPerformed
    }//GEN-LAST:event_txtDeadlineActionPerformed

    private void tblTugasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTugasMouseClicked
        try {
            int viewRow = tblTugas.rowAtPoint(evt.getPoint());
            if (viewRow >= 0) {
                int modelRow = tblTugas.convertRowIndexToModel(viewRow);
                TableModel model = tblTugas.getModel();
                String nama = Objects.toString(model.getValueAt(modelRow, 1), "");
                String matkul = Objects.toString(model.getValueAt(modelRow, 2), "");
                String deadline = Objects.toString(model.getValueAt(modelRow, 3), "");

                txtNamaTugas.setText(nama);
                cbMatkul.setSelectedItem(matkul);
                dateDeadline.setDateFromString(deadline);
            }
        } catch (Exception e) {
            System.out.println("Error klik tabel: " + e.getMessage());
        }
    }//GEN-LAST:event_tblTugasMouseClicked

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        try {
            int viewRow = tblTugas.getSelectedRow();
            if (viewRow < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Klik salah satu baris tugas di tabel terlebih dahulu!");
                return;
            }
            if (txtNamaTugas.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Nama Tugas tidak boleh kosong!");
                return;
            }
            int modelRow = tblTugas.convertRowIndexToModel(viewRow);
            controller.ubah(
                    modelRow,
                    txtNamaTugas.getText().trim(),
                    cbMatkul.getSelectedItem().toString(),
                    dateDeadline.getFormattedDate()
            );
            javax.swing.JOptionPane.showMessageDialog(this, "Data Tugas Berhasil Diubah!");
            resetForm();
            tampilData();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        try (InputStream reportStream = getClass().getResourceAsStream("/LaporanTugas.jrxml")) {
            if (reportStream == null) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "File desain laporan (/LaporanTugas.jrxml) tidak ditemukan!",
                        "Error Laporan",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }

            List<TugasReportItem> reportItems = TugasReportItem.fromTugasList(controller.tampil());
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(reportItems);

            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);
            JasperViewer.viewReport(jasperPrint, false);
        } catch (JRException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Gagal memproses laporan JasperReports: " + e.getMessage(),
                    "Error JasperReports",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Terjadi kesalahan saat mencetak laporan: " + e.getMessage(),
                    "Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void setupModernUI() {
        setTitle("TugasKu - Sistem Manajemen Tugas");
        setMinimumSize(new Dimension(860, 500));
        UIManager.put("Table.alternateRowColor", COLOR_ALT_ROW);
        tblTugas.updateUI();

        // Input deadline berbasis ModernDatePicker dengan popup kalender
        dateDeadline = new ModernDatePicker();

        // Styling komponen input existing
        txtNamaTugas.setFont(new Font(FONT_FAMILY, Font.PLAIN, 13));
        txtNamaTugas.setPreferredSize(new Dimension(0, 34));
        txtNamaTugas.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Masukkan nama tugas...");

        cbMatkul.setFont(new Font(FONT_FAMILY, Font.PLAIN, 13));
        cbMatkul.setPreferredSize(new Dimension(0, 34));

        // Styling tombol sesuai hierarki aksi
        styleButton(btnSimpan, COLOR_PRIMARY_BG, Color.WHITE, true);
        styleButton(btnUbah, COLOR_SECONDARY_BG, COLOR_SECONDARY_FG, true);
        styleButton(btnReset, COLOR_NEUTRAL_BG, COLOR_NEUTRAL_FG, false);
        styleButton(btnHapus, COLOR_DANGER_BG, Color.WHITE, true);
        styleButton(btnCetak, COLOR_PRINT_BG, Color.WHITE, true);

        // Kolom pencarian real-time
        txtCari = new JTextField();
        txtCari.setFont(new Font(FONT_FAMILY, Font.PLAIN, 13));
        txtCari.setPreferredSize(new Dimension(0, 34));
        txtCari.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Cari nama tugas atau mata kuliah...");
        txtCari.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                applyTableFilter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                applyTableFilter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                applyTableFilter();
            }
        });

        // Root layout: Header di atas + 2 kolom di tengah
        JPanel rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(COLOR_APP_BG);
        rootPanel.add(buildHeaderPanel(), BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(COLOR_APP_BG);
        contentPanel.setBorder(new EmptyBorder(16, 16, 16, 16));

        GridBagConstraints gbcLeft = new GridBagConstraints();
        gbcLeft.gridx = 0;
        gbcLeft.gridy = 0;
        gbcLeft.weightx = 0.35;
        gbcLeft.weighty = 1.0;
        gbcLeft.fill = GridBagConstraints.BOTH;
        gbcLeft.insets = new Insets(0, 0, 0, 16);
        contentPanel.add(buildLeftFormPanel(), gbcLeft);

        GridBagConstraints gbcRight = new GridBagConstraints();
        gbcRight.gridx = 1;
        gbcRight.gridy = 0;
        gbcRight.weightx = 0.65;
        gbcRight.weighty = 1.0;
        gbcRight.fill = GridBagConstraints.BOTH;
        contentPanel.add(buildRightTablePanel(), gbcRight);

        rootPanel.add(contentPanel, BorderLayout.CENTER);
        setContentPane(rootPanel);
        setSize(960, 560);
        setLocationRelativeTo(null);
    }

    private JPanel buildHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(COLOR_HEADER_BG);
        headerPanel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel lblTitle = new JLabel("TugasKu — Sistem Manajemen Tugas");
        lblTitle.setFont(new Font(FONT_FAMILY, Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubtitle = new JLabel("Kelola tugas kuliah, tenggat waktu, dan laporan secara terstruktur");
        lblSubtitle.setFont(new Font(FONT_FAMILY, Font.PLAIN, 12));
        lblSubtitle.setForeground(COLOR_HEADER_SUB);
        lblSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(lblTitle);
        headerPanel.add(Box.createVerticalStrut(3));
        headerPanel.add(lblSubtitle);
        return headerPanel;
    }

    private JPanel buildLeftFormPanel() {
        JPanel card = createCardPanel();
        card.setPreferredSize(new Dimension(320, 0));
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JLabel lblSection = new JLabel("Input Data Tugas");
        lblSection.setFont(new Font(FONT_FAMILY, Font.BOLD, 15));
        lblSection.setForeground(COLOR_TEXT_PRIMARY);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(lblSection, gbc);

        JSeparator separator = new JSeparator();
        separator.setForeground(COLOR_CARD_BORDER);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(separator, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 6, 0);
        card.add(createFieldLabel("Nama Tugas"), gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 14, 0);
        card.add(txtNamaTugas, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 6, 0);
        card.add(createFieldLabel("Mata Kuliah"), gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 14, 0);
        card.add(cbMatkul, gbc);

        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 6, 0);
        card.add(createFieldLabel("Deadline"), gbc);

        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(dateDeadline, gbc);

        // Spacer agar grup tombol menempel rapi di bagian bawah kartu
        gbc.gridy = 8;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        card.add(spacer, gbc);

        JPanel formActions = new JPanel(new GridLayout(1, 3, 8, 0));
        formActions.setOpaque(false);
        btnSimpan.setPreferredSize(new Dimension(0, 36));
        btnUbah.setPreferredSize(new Dimension(0, 36));
        btnReset.setPreferredSize(new Dimension(0, 36));
        formActions.add(btnSimpan);
        formActions.add(btnUbah);
        formActions.add(btnReset);

        gbc.gridy = 9;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(12, 0, 0, 0);
        card.add(formActions, gbc);

        return card;
    }

    private JPanel buildRightTablePanel() {
        JPanel card = createCardPanel();
        card.setPreferredSize(new Dimension(580, 0));
        card.setLayout(new BorderLayout(0, 12));

        // Bar atas: kolom pencarian + tombol Cetak di pojok kanan atas
        JPanel topBar = new JPanel(new BorderLayout(10, 0));
        topBar.setOpaque(false);
        topBar.add(txtCari, BorderLayout.CENTER);

        btnCetak.setPreferredSize(new Dimension(100, 34));
        topBar.add(btnCetak, BorderLayout.EAST);
        card.add(topBar, BorderLayout.NORTH);

        // Tabel daftar tugas
        tblTugas.setFont(new Font(FONT_FAMILY, Font.PLAIN, 13));
        tblTugas.setRowHeight(30);
        tblTugas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblTugas.setShowHorizontalLines(true);
        tblTugas.setShowVerticalLines(false);
        tblTugas.setFillsViewportHeight(true);
        tblTugas.putClientProperty(FlatClientProperties.STYLE, "showHorizontalLines: true; showVerticalLines: false;");

        JTableHeader header = tblTugas.getTableHeader();
        header.setFont(new Font(FONT_FAMILY, Font.BOLD, 13));
        header.setPreferredSize(new Dimension(0, 34));
        header.setReorderingAllowed(false);

        jScrollPane1.setBorder(BorderFactory.createLineBorder(COLOR_CARD_BORDER));
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        card.add(jScrollPane1, BorderLayout.CENTER);

        // Bar bawah tabel: petunjuk singkat + tombol Hapus terpisah dari aksi simpan/ubah
        JPanel bottomBar = new JPanel(new BorderLayout(10, 0));
        bottomBar.setOpaque(false);

        JLabel lblHint = new JLabel("Klik baris pada tabel untuk mengubah atau menghapus tugas.");
        lblHint.setFont(new Font(FONT_FAMILY, Font.PLAIN, 12));
        lblHint.setForeground(COLOR_TEXT_MUTED);
        bottomBar.add(lblHint, BorderLayout.WEST);

        JPanel deleteWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        deleteWrap.setOpaque(false);
        btnHapus.setPreferredSize(new Dimension(105, 34));
        deleteWrap.add(btnHapus);
        bottomBar.add(deleteWrap, BorderLayout.EAST);

        card.add(bottomBar, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createCardPanel() {
        JPanel card = new JPanel();
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(COLOR_CARD_BORDER, 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));
        return card;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
        label.setForeground(COLOR_NEUTRAL_FG);
        return label;
    }

    private void styleButton(JButton button, Color bg, Color fg, boolean bold) {
        button.setFont(new Font(FONT_FAMILY, bold ? Font.BOLD : Font.PLAIN, 13));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.STYLE, "arc: 8; borderWidth: 0; focusWidth: 1;");
    }

    private void applyTableFilter() {
        if (rowSorter == null) {
            return;
        }
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            rowSorter.setRowFilter(null);
        } else {
            rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(keyword), 1, 2));
        }
    }

    private void configureTable(DefaultTableModel model) {
        rowSorter = new TableRowSorter<>(model);
        tblTugas.setRowSorter(rowSorter);
        applyTableFilter();

        tblTugas.setRowHeight(30);
        TableColumnModel columns = tblTugas.getColumnModel();
        if (columns.getColumnCount() >= 4) {
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

            columns.getColumn(0).setMinWidth(40);
            columns.getColumn(0).setMaxWidth(45);
            columns.getColumn(0).setPreferredWidth(45);
            columns.getColumn(0).setCellRenderer(centerRenderer);

            columns.getColumn(1).setMinWidth(140);
            columns.getColumn(1).setPreferredWidth(230);

            columns.getColumn(2).setMinWidth(130);
            columns.getColumn(2).setPreferredWidth(200);

            columns.getColumn(3).setMinWidth(95);
            columns.getColumn(3).setMaxWidth(130);
            columns.getColumn(3).setPreferredWidth(110);
            columns.getColumn(3).setCellRenderer(centerRenderer);
        }
    }

    private void resetForm() {
        txtNamaTugas.setText("");
        dateDeadline.resetToToday();
        cbMatkul.setSelectedIndex(0);
        tblTugas.clearSelection();
    }

    public void tampilData() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"No", "Nama Tugas", "Mata Kuliah", "Deadline"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 0 ? Integer.class : String.class;
            }
        };

        try {
            int no = 1;
            for (database.Tugas t : controller.tampil()) {
                model.addRow(new Object[]{
                    no++,
                    t.getNamaTugas(),
                    t.getMataKuliah(),
                    t.getDeadline()
                });
            }
            tblTugas.setModel(model);
            configureTable(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat tabel: " + e.getMessage());
        }
    }

    public static void main(String args[]) {
        try {
            FlatLightLaf.setup();
            UIManager.put("defaultFont", new Font(FONT_FAMILY, Font.PLAIN, 13));
            UIManager.put("Table.alternateRowColor", COLOR_ALT_ROW);
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FormTugas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormTugas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox cbMatkul;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblTugas;
    private javax.swing.JTextField txtDeadline;
    private javax.swing.JTextField txtNamaTugas;
    // End of variables declaration//GEN-END:variables
}