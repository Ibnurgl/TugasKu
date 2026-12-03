package tampilan.komponen;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

/**
 * Komponen input tanggal modern dengan popup kalender interaktif berbasis java.time.
 */
public class ModernDatePicker extends JPanel {

    public static final String DATE_PATTERN = "dd-MM-yyyy";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(DATE_PATTERN);
    private static final DateTimeFormatter[] ACCEPTED_FORMATTERS = {
        DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT),
        DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT),
        DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)
    };

    private static final String FONT_FAMILY = "Segoe UI";
    private static final String[] MONTH_NAMES = {
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    };
    private static final String[] DAY_HEADERS = {"Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab"};

    private static final Color COLOR_PRIMARY = new Color(0x2563EB);
    private static final Color COLOR_TODAY_BG = new Color(0xEFF6FF);
    private static final Color COLOR_HOVER_BG = new Color(0xF1F5F9);
    private static final Color COLOR_TODAY_HOVER_BG = new Color(0xDBEAFE);
    private static final Color COLOR_TEXT_PRIMARY = new Color(0x0F172A);
    private static final Color COLOR_TEXT_MUTED = new Color(0x64748B);
    private static final Color COLOR_TEXT_OUTSIDE = new Color(0x94A3B8);
    private static final Color COLOR_BORDER = new Color(0xCBD5E1);
    private static final Color COLOR_DIVIDER = new Color(0xE2E8F0);
    private static final Color COLOR_ICON = new Color(0x475569);

    private final JTextField txtDate;
    private final JButton btnCalendar;
    private final JPopupMenu popupMenu;
    private final JComboBox<String> cbMonth;
    private final JSpinner spYear;
    private final JPanel gridPanel;

    private LocalDate selectedDate;
    private YearMonth displayedMonth;
    private boolean updatingHeader;
    private long lastPopupDismissedAt;

    public ModernDatePicker() {
        this(LocalDate.now());
    }

    public ModernDatePicker(LocalDate initialDate) {
        this.selectedDate = initialDate != null ? initialDate : LocalDate.now();
        this.displayedMonth = YearMonth.from(this.selectedDate);

        setOpaque(false);
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(0, 34));

        txtDate = new JTextField();
        txtDate.setEditable(false);
        txtDate.setBackground(Color.WHITE);
        txtDate.setForeground(COLOR_TEXT_PRIMARY);
        txtDate.setFont(new Font(FONT_FAMILY, Font.PLAIN, 13));
        txtDate.setPreferredSize(new Dimension(0, 34));
        txtDate.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        txtDate.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, DATE_PATTERN);

        btnCalendar = new JButton(new CalendarIcon(COLOR_ICON));
        btnCalendar.setFocusable(false);
        btnCalendar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnCalendar.setToolTipText("Pilih tanggal");
        btnCalendar.setPreferredSize(new Dimension(28, 28));
        btnCalendar.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_TOOLBAR_BUTTON);
        txtDate.putClientProperty(FlatClientProperties.TEXT_FIELD_TRAILING_COMPONENT, btnCalendar);

        add(txtDate, BorderLayout.CENTER);

        popupMenu = new JPopupMenu();
        popupMenu.setBackground(Color.WHITE);
        popupMenu.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        popupMenu.putClientProperty(FlatClientProperties.POPUP_BORDER_CORNER_RADIUS, 10);

        JPanel popupContent = new JPanel();
        popupContent.setOpaque(false);
        popupContent.setLayout(new BoxLayout(popupContent, BoxLayout.Y_AXIS));

        // Header navigasi bulan & tahun
        JPanel headerPanel = new JPanel(new BorderLayout(6, 0));
        headerPanel.setOpaque(false);

        JButton btnPrevMonth = createNavButton(new ChevronIcon(true, COLOR_ICON), "Bulan sebelumnya");
        JButton btnNextMonth = createNavButton(new ChevronIcon(false, COLOR_ICON), "Bulan berikutnya");

        JPanel monthYearPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        monthYearPanel.setOpaque(false);

        cbMonth = new JComboBox<>(MONTH_NAMES);
        cbMonth.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
        cbMonth.setPreferredSize(new Dimension(105, 28));

        spYear = new JSpinner(new SpinnerNumberModel(displayedMonth.getYear(), 1900, 2100, 1));
        spYear.setEditor(new JSpinner.NumberEditor(spYear, "#"));
        spYear.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
        spYear.setPreferredSize(new Dimension(70, 28));

        monthYearPanel.add(cbMonth);
        monthYearPanel.add(spYear);

        headerPanel.add(btnPrevMonth, BorderLayout.WEST);
        headerPanel.add(monthYearPanel, BorderLayout.CENTER);
        headerPanel.add(btnNextMonth, BorderLayout.EAST);

        // Grid 7 kolom hari dan tanggal (1 header + 6 baris tanggal)
        gridPanel = new JPanel(new GridLayout(7, 7, 4, 4));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(new EmptyBorder(10, 0, 8, 0));

        // Footer tombol "Hari Ini"
        JSeparator separator = new JSeparator();
        separator.setForeground(COLOR_DIVIDER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
        footerPanel.setOpaque(false);
        JButton btnToday = new JButton("Hari Ini");
        btnToday.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
        btnToday.setBackground(COLOR_TODAY_BG);
        btnToday.setForeground(COLOR_PRIMARY);
        btnToday.setFocusPainted(false);
        btnToday.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnToday.setPreferredSize(new Dimension(110, 28));
        btnToday.putClientProperty(FlatClientProperties.STYLE, "arc: 8; borderWidth: 0; hoverBackground: #DBEAFE;");
        footerPanel.add(btnToday);

        popupContent.add(headerPanel);
        popupContent.add(gridPanel);
        popupContent.add(separator);
        popupContent.add(footerPanel);
        popupMenu.add(popupContent);

        // Listener interaksi
        popupMenu.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                lastPopupDismissedAt = System.currentTimeMillis();
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                lastPopupDismissedAt = System.currentTimeMillis();
            }
        });

        btnCalendar.addActionListener(e -> togglePopup());
        txtDate.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    togglePopup();
                }
            }
        });

        btnPrevMonth.addActionListener(e -> {
            displayedMonth = displayedMonth.minusMonths(1);
            syncHeaderFromDisplayedMonth();
            refreshCalendarGrid();
        });

        btnNextMonth.addActionListener(e -> {
            displayedMonth = displayedMonth.plusMonths(1);
            syncHeaderFromDisplayedMonth();
            refreshCalendarGrid();
        });

        cbMonth.addActionListener(e -> {
            if (!updatingHeader) {
                int month = cbMonth.getSelectedIndex() + 1;
                displayedMonth = YearMonth.of(displayedMonth.getYear(), month);
                refreshCalendarGrid();
            }
        });

        spYear.addChangeListener(e -> {
            if (!updatingHeader) {
                int year = ((Number) spYear.getValue()).intValue();
                displayedMonth = YearMonth.of(year, displayedMonth.getMonthValue());
                refreshCalendarGrid();
            }
        });

        btnToday.addActionListener(e -> {
            selectDateAndClose(LocalDate.now());
        });

        updateFieldText();
        syncHeaderFromDisplayedMonth();
        refreshCalendarGrid();
    }

    public LocalDate getDate() {
        return selectedDate;
    }

    public String getFormattedDate() {
        return selectedDate.format(FORMATTER);
    }

    public void setDate(LocalDate date) {
        this.selectedDate = date != null ? date : LocalDate.now();
        this.displayedMonth = YearMonth.from(this.selectedDate);
        updateFieldText();
        syncHeaderFromDisplayedMonth();
        refreshCalendarGrid();
    }

    public void setDateFromString(String dateStr) {
        setDate(parseDateOrDefault(dateStr));
    }

    public void resetToToday() {
        setDate(LocalDate.now());
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        txtDate.setEnabled(enabled);
        btnCalendar.setEnabled(enabled);
    }

    private LocalDate parseDateOrDefault(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return LocalDate.now();
        }
        String trimmed = dateStr.trim();
        for (DateTimeFormatter formatter : ACCEPTED_FORMATTERS) {
            try {
                return LocalDate.parse(trimmed, formatter);
            } catch (DateTimeParseException ignored) {
                // Coba format alternatif atau fallback ke hari ini untuk data lama non-tanggal
            }
        }
        return LocalDate.now();
    }

    private void togglePopup() {
        if (!isEnabled()) {
            return;
        }
        if (popupMenu.isVisible()) {
            popupMenu.setVisible(false);
            return;
        }
        // Cegah popup langsung terbuka kembali saat user mengklik field/tombol untuk menutupnya
        if (System.currentTimeMillis() - lastPopupDismissedAt < 180) {
            return;
        }
        displayedMonth = YearMonth.from(selectedDate);
        syncHeaderFromDisplayedMonth();
        refreshCalendarGrid();
        popupMenu.show(this, 0, getHeight() + 4);
    }

    private void selectDateAndClose(LocalDate date) {
        setDate(date);
        popupMenu.setVisible(false);
    }

    private void updateFieldText() {
        txtDate.setText(selectedDate.format(FORMATTER));
    }

    private void syncHeaderFromDisplayedMonth() {
        updatingHeader = true;
        try {
            cbMonth.setSelectedIndex(displayedMonth.getMonthValue() - 1);
            spYear.setValue(displayedMonth.getYear());
        } finally {
            updatingHeader = false;
        }
    }

    private void refreshCalendarGrid() {
        gridPanel.removeAll();

        for (int i = 0; i < DAY_HEADERS.length; i++) {
            JLabel lblDay = new JLabel(DAY_HEADERS[i], SwingConstants.CENTER);
            lblDay.setFont(new Font(FONT_FAMILY, Font.BOLD, 11));
            lblDay.setForeground(i == 0 ? new Color(0xDC2626) : COLOR_TEXT_MUTED);
            lblDay.setPreferredSize(new Dimension(34, 24));
            gridPanel.add(lblDay);
        }

        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = displayedMonth.atDay(1);
        int startOffset = firstDayOfMonth.getDayOfWeek().getValue() % 7; // Minggu = 0 .. Sabtu = 6
        LocalDate gridStart = firstDayOfMonth.minusDays(startOffset);

        for (int i = 0; i < 42; i++) {
            LocalDate cellDate = gridStart.plusDays(i);
            boolean inCurrentMonth = YearMonth.from(cellDate).equals(displayedMonth);
            boolean isSelected = cellDate.equals(selectedDate);
            boolean isToday = cellDate.equals(today);

            gridPanel.add(createDayButton(cellDate, inCurrentMonth, isSelected, isToday));
        }

        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private JButton createDayButton(final LocalDate cellDate, boolean inCurrentMonth,
            final boolean isSelected, final boolean isToday) {
        JButton btn = new JButton(String.valueOf(cellDate.getDayOfMonth()));
        btn.setPreferredSize(new Dimension(34, 30));
        btn.setMargin(new Insets(0, 0, 0, 0));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        final Color normalBg;
        final Color hoverBg;
        if (isSelected) {
            normalBg = COLOR_PRIMARY;
            hoverBg = COLOR_PRIMARY;
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
            btn.setBorder(BorderFactory.createEmptyBorder());
        } else if (isToday) {
            normalBg = COLOR_TODAY_BG;
            hoverBg = COLOR_TODAY_HOVER_BG;
            btn.setForeground(COLOR_PRIMARY);
            btn.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
            btn.setBorder(new LineBorder(COLOR_PRIMARY, 1, true));
        } else {
            normalBg = Color.WHITE;
            hoverBg = COLOR_HOVER_BG;
            btn.setForeground(inCurrentMonth ? COLOR_TEXT_PRIMARY : COLOR_TEXT_OUTSIDE);
            btn.setFont(new Font(FONT_FAMILY, Font.PLAIN, 12));
            btn.setBorder(BorderFactory.createEmptyBorder());
        }

        btn.setBackground(normalBg);
        btn.putClientProperty(FlatClientProperties.STYLE, "arc: 8;");

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!isSelected) {
                    btn.setBackground(hoverBg);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(normalBg);
            }
        });

        btn.addActionListener(e -> selectDateAndClose(cellDate));
        return btn;
    }

    private JButton createNavButton(Icon icon, String tooltip) {
        JButton button = new JButton(icon);
        button.setToolTipText(tooltip);
        button.setPreferredSize(new Dimension(28, 28));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_TOOLBAR_BUTTON);
        return button;
    }

    private static final class CalendarIcon implements Icon {
        private final Color color;

        CalendarIcon(Color color) {
            this.color = color;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                // Bingkai kalender
                g2.drawRoundRect(x + 2, y + 3, 12, 11, 3, 3);
                // Garis header
                g2.drawLine(x + 2, y + 7, x + 14, y + 7);
                // Pengait atas
                g2.drawLine(x + 5, y + 1, x + 5, y + 4);
                g2.drawLine(x + 11, y + 1, x + 11, y + 4);
                // Titik grid tanggal
                g2.fillRect(x + 4, y + 9, 2, 2);
                g2.fillRect(x + 7, y + 9, 2, 2);
                g2.fillRect(x + 10, y + 9, 2, 2);
                g2.fillRect(x + 4, y + 12, 2, 1);
                g2.fillRect(x + 7, y + 12, 2, 1);
            } finally {
                g2.dispose();
            }
        }

        @Override
        public int getIconWidth() {
            return 16;
        }

        @Override
        public int getIconHeight() {
            return 16;
        }
    }

    private static final class ChevronIcon implements Icon {
        private final boolean left;
        private final Color color;

        ChevronIcon(boolean left, Color color) {
            this.left = left;
            this.color = color;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                if (left) {
                    g2.drawLine(x + 8, y + 3, x + 4, y + 7);
                    g2.drawLine(x + 4, y + 7, x + 8, y + 11);
                } else {
                    g2.drawLine(x + 5, y + 3, x + 9, y + 7);
                    g2.drawLine(x + 9, y + 7, x + 5, y + 11);
                }
            } finally {
                g2.dispose();
            }
        }

        @Override
        public int getIconWidth() {
            return 14;
        }

        @Override
        public int getIconHeight() {
            return 14;
        }
    }
}
