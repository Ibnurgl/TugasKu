package database;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * DTO laporan JasperReports untuk menampilkan daftar tugas terurut dan terkelompok per minggu.
 */
public class TugasReportItem {

    private static final String INVALID_WEEK_KEY = "9999-99-99";
    private static final String INVALID_WEEK_LABEL = "Tanggal Tidak Valid";
    private static final DateTimeFormatter INPUT_FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final String[] BULAN_ID = {
        "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
        "Jul", "Agu", "Sep", "Okt", "Nov", "Des"
    };

    private final String mingguKey;
    private final String mingguLabel;
    private final String namaTugas;
    private final String mataKuliah;
    private final String deadline;

    public TugasReportItem(String mingguKey, String mingguLabel, String namaTugas, String mataKuliah, String deadline) {
        this.mingguKey = mingguKey;
        this.mingguLabel = mingguLabel;
        this.namaTugas = namaTugas;
        this.mataKuliah = mataKuliah;
        this.deadline = deadline;
    }

    public String getMingguKey() {
        return mingguKey;
    }

    public String getMingguLabel() {
        return mingguLabel;
    }

    public String getNamaTugas() {
        return namaTugas;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public String getDeadline() {
        return deadline;
    }

    public static List<TugasReportItem> fromTugasList(List<Tugas> daftarTugas) {
        return fromTugasList(daftarTugas, LocalDate.now());
    }

    static List<TugasReportItem> fromTugasList(List<Tugas> daftarTugas, LocalDate referenceToday) {
        List<ParsedEntry> entries = new ArrayList<>();
        if (daftarTugas != null) {
            for (Tugas tugas : daftarTugas) {
                if (tugas == null) {
                    continue;
                }
                String rawDeadline = tugas.getDeadline() != null ? tugas.getDeadline().trim() : "";
                LocalDate parsedDate = parseDeadline(rawDeadline);
                entries.add(new ParsedEntry(tugas, parsedDate, rawDeadline));
            }
        }

        entries.sort(Comparator
                .comparing((ParsedEntry e) -> e.deadlineDate == null)
                .thenComparing(e -> e.deadlineDate, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(e -> Objects.toString(e.tugas.getNamaTugas(), ""), String.CASE_INSENSITIVE_ORDER));

        LocalDate currentMonday = referenceToday.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate nextMonday = currentMonday.plusWeeks(1);

        List<TugasReportItem> result = new ArrayList<>(entries.size());
        for (ParsedEntry entry : entries) {
            String nama = Objects.toString(entry.tugas.getNamaTugas(), "");
            String matkul = Objects.toString(entry.tugas.getMataKuliah(), "");

            if (entry.deadlineDate == null) {
                String fallbackDeadline = entry.rawDeadline.isEmpty() ? "-" : entry.rawDeadline;
                result.add(new TugasReportItem(
                        INVALID_WEEK_KEY,
                        INVALID_WEEK_LABEL,
                        nama,
                        matkul,
                        fallbackDeadline
                ));
            } else {
                LocalDate monday = entry.deadlineDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                LocalDate sunday = entry.deadlineDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

                String key = monday.format(DateTimeFormatter.ISO_LOCAL_DATE);
                String label = buildWeekLabel(monday, sunday, referenceToday, currentMonday, nextMonday);
                String formattedDeadline = entry.deadlineDate.format(INPUT_FORMATTER);

                result.add(new TugasReportItem(key, label, nama, matkul, formattedDeadline));
            }
        }
        return result;
    }

    private static LocalDate parseDeadline(String rawDeadline) {
        if (rawDeadline == null || rawDeadline.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(rawDeadline, INPUT_FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static String buildWeekLabel(LocalDate monday, LocalDate sunday,
            LocalDate today, LocalDate currentMonday, LocalDate nextMonday) {
        StringBuilder sb = new StringBuilder("Minggu: ");
        sb.append(formatIndonesianShortDate(monday))
                .append(" \u2013 ")
                .append(formatIndonesianShortDate(sunday));

        if (monday.equals(currentMonday)) {
            sb.append(" (Minggu Ini)");
        } else if (monday.equals(nextMonday)) {
            sb.append(" (Minggu Depan)");
        } else if (sunday.isBefore(today)) {
            sb.append(" (Terlewat)");
        }
        return sb.toString();
    }

    private static String formatIndonesianShortDate(LocalDate date) {
        String day = String.format("%02d", date.getDayOfMonth());
        String month = BULAN_ID[date.getMonthValue() - 1];
        return day + " " + month + " " + date.getYear();
    }

    private static final class ParsedEntry {
        final Tugas tugas;
        final LocalDate deadlineDate;
        final String rawDeadline;

        ParsedEntry(Tugas tugas, LocalDate deadlineDate, String rawDeadline) {
            this.tugas = tugas;
            this.deadlineDate = deadlineDate;
            this.rawDeadline = rawDeadline;
        }
    }
}
