package com.weddingmatching.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Class inti aplikasi: merepresentasikan satu rencana pernikahan milik seorang User.
 * Menggabungkan data Wedding Plan, daftar Vendor, Checklist, Timeline, dan Budget
 * sesuai desain halaman Dashboard / Wedding Plan.
 */
public class WeddingPlan {

    private final int id;
    private String coupleNames;
    private String location;
    private String concept;
    private LocalDate weddingDate;
    private int guestCount;

    private final List<Vendor> availableVendors = new ArrayList<>();
    private final List<ChecklistItem> checklist = new ArrayList<>();
    private final List<TimelineEvent> timeline = new ArrayList<>();
    private final Budget budget;

    public WeddingPlan(int id, String coupleNames, double totalBudget) {
        this.id = id;
        this.coupleNames = coupleNames;
        this.budget = new Budget(totalBudget);
    }

    // ---------- Vendor ----------

    public void addAvailableVendor(Vendor vendor) {
        availableVendors.add(vendor);
    }

    /** Memilih vendor: menandai selected + otomatis menambah pengeluaran ke Budget. */
    public void selectVendor(Vendor vendor) {
        vendor.select();
        budget.addExpense(new VendorExpense(vendor));
    }

    /** Membatalkan pilihan vendor + menghapus pengeluarannya dari Budget. */
    public void deselectVendor(Vendor vendor) {
        vendor.deselect();
        budget.getExpenses().stream()
                .filter(e -> e instanceof VendorExpense ve && ve.getVendor().equals(vendor))
                .findFirst()
                .ifPresent(budget::removeExpense);
    }

    public List<Vendor> getAvailableVendors() {
        return new ArrayList<>(availableVendors);
    }

    public List<Vendor> getSelectedVendors() {
        List<Vendor> selected = new ArrayList<>();
        for (Vendor v : availableVendors) {
            if (v.isSelected()) selected.add(v);
        }
        return selected;
    }

    /** Progress pemilihan vendor, contoh: 8/10 pada Dashboard. */
    public double getVendorProgress() {
        if (availableVendors.isEmpty()) return 0;
        return (double) getSelectedVendors().size() / availableVendors.size() * 100.0;
    }

    // ---------- Checklist ----------

    public void addChecklistItem(ChecklistItem item) {
        checklist.add(item);
    }

    public List<ChecklistItem> getChecklist() {
        return new ArrayList<>(checklist);
    }

    public long getCompletedTaskCount() {
        return checklist.stream().filter(ChecklistItem::isCompleted).count();
    }

    /** Progress checklist, contoh: 18/25 -> 72%. */
    public double getChecklistProgress() {
        if (checklist.isEmpty()) return 0;
        return (double) getCompletedTaskCount() / checklist.size() * 100.0;
    }

    // ---------- Timeline ----------

    public void addTimelineEvent(TimelineEvent event) {
        timeline.add(event);
    }

    public List<TimelineEvent> getTimeline() {
        return new ArrayList<>(timeline);
    }

    // ---------- Budget ----------

    public Budget getBudget() {
        return budget;
    }

    /**
     * Progress keseluruhan persiapan (rata-rata vendor & checklist progress),
     * sesuai "Overall Preparation: 72%" pada halaman Reports.
     */
    public double getOverallProgress() {
        return (getVendorProgress() + getChecklistProgress()) / 2.0;
    }

    // ---------- Getter & Setter data dasar ----------

    public int getId() {
        return id;
    }

    public String getCoupleNames() {
        return coupleNames;
    }

    public void setCoupleNames(String coupleNames) {
        this.coupleNames = coupleNames;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getConcept() {
        return concept;
    }

    public void setConcept(String concept) {
        this.concept = concept;
    }

    public LocalDate getWeddingDate() {
        return weddingDate;
    }

    public void setWeddingDate(LocalDate weddingDate) {
        this.weddingDate = weddingDate;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        if (guestCount < 0) {
            throw new IllegalArgumentException("Jumlah tamu tidak boleh negatif");
        }
        this.guestCount = guestCount;
    }
}
