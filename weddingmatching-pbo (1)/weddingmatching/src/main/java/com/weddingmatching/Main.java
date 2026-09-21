package com.weddingmatching;

import com.weddingmatching.model.*;
import com.weddingmatching.service.WeddingReportService;

import java.time.LocalDate;

/**
 * Contoh pemakaian class-class PBO di atas.
 * File ini hanya demonstrasi/testing — nanti alur sebenarnya dipanggil dari JavaFX (Hamidah)
 * dan data aslinya diambil/disimpan lewat Database (Ade).
 */
public class Main {
    public static void main(String[] args) {

        // 1. Buat WeddingPlan dengan total budget 50 juta
        WeddingPlan plan = new WeddingPlan(1, "Sarira & Leya", 50_000_000);
        plan.setLocation("Jakarta");
        plan.setConcept("Elegant Garden");
        plan.setWeddingDate(LocalDate.of(2026, 10, 10));
        plan.setGuestCount(500);

        // 2. Tambah vendor yang tersedia
        Vendor venue = new Vendor(1, "Elegant Garden Venue", VendorCategory.VENUE, 10_000_000);
        Vendor catering = new Vendor(2, "Royal Catering", VendorCategory.CATERING, 15_000_000);
        Vendor decoration = new Vendor(3, "Royal Decoration", VendorCategory.DECORATION, 12_000_000);
        Vendor mua = new Vendor(4, "Beauty MUA", VendorCategory.MUA, 5_000_000);
        plan.addAvailableVendor(venue);
        plan.addAvailableVendor(catering);
        plan.addAvailableVendor(decoration);
        plan.addAvailableVendor(mua);

        // 3. User memilih beberapa vendor
        plan.selectVendor(venue);
        plan.selectVendor(catering);

        // 4. Tambah checklist
        plan.addChecklistItem(new ChecklistItem(1, "Finalize catering menu", VendorCategory.CATERING, LocalDate.of(2026, 9, 15)));
        plan.addChecklistItem(new ChecklistItem(2, "Confirm MUA", VendorCategory.MUA, LocalDate.of(2026, 9, 18)));
        plan.addChecklistItem(new ChecklistItem(3, "Send wedding invitations", VendorCategory.INVITATION, LocalDate.of(2026, 9, 25)));
        plan.getChecklist().get(0).markComplete();
        plan.getChecklist().get(1).markComplete();

        // 5. Tambah timeline
        plan.addTimelineEvent(new TimelineEvent(1, "Book Wedding Venue", LocalDate.of(2026, 9, 15), VendorCategory.VENUE));

        // 6. Tambah pengeluaran manual (kategori Others)
        plan.getBudget().addExpense(new ManualExpense(1, "Wedding organizer fee", 8_000_000, VendorCategory.OTHERS, LocalDate.now()));

        // 7. Cetak ringkasan (yang nantinya ditampilkan di Dashboard/Reports)
        WeddingReportService.ReportSummary summary = new WeddingReportService(plan).generateSummary();

        System.out.println("=== Wedding Plan: " + plan.getCoupleNames() + " ===");
        System.out.printf("Total Budget       : Rp%,.0f%n", summary.totalBudget());
        System.out.printf("Total Terpakai     : Rp%,.0f%n", summary.totalUsed());
        System.out.printf("Sisa Budget        : Rp%,.0f%n", summary.remainingBudget());
        System.out.printf("Budget Usage       : %.1f%%%n", summary.budgetUsagePercentage());
        System.out.println("Vendor             : " + summary.vendorSelected() + "/" + summary.vendorTotal());
        System.out.println("Checklist          : " + summary.taskCompleted() + "/" + summary.taskTotal());
        System.out.printf("Overall Progress   : %.1f%%%n", summary.overallProgress());
        System.out.println("Breakdown per kategori: " + plan.getBudget().getBreakdownByCategory());
    }
}
