package com.weddingmatching.service;

import com.weddingmatching.model.WeddingPlan;

/**
 * Menghasilkan ringkasan data untuk halaman Dashboard dan Reports,
 * berdasarkan satu WeddingPlan. Class ini murni logic (tidak menyentuh UI atau database)
 * sehingga bisa dipakai langsung oleh Hamidah (JavaFX) untuk ditampilkan.
 */
public class WeddingReportService {

    private final WeddingPlan plan;

    public WeddingReportService(WeddingPlan plan) {
        this.plan = plan;
    }

    /** Membuat snapshot ringkasan (immutable) untuk ditampilkan di Dashboard/Reports. */
    public ReportSummary generateSummary() {
        return new ReportSummary(
                plan.getBudget().getTotalBudget(),
                plan.getBudget().getTotalUsed(),
                plan.getBudget().getRemaining(),
                plan.getBudget().getUsagePercentage(),
                plan.getSelectedVendors().size(),
                plan.getAvailableVendors().size(),
                plan.getCompletedTaskCount(),
                plan.getChecklist().size(),
                plan.getOverallProgress()
        );
    }

    /**
     * Data hasil rangkuman (read-only) — cocok langsung dipakai untuk mengisi
     * label/chart di Dashboard maupun Reports tanpa perlu hitung ulang.
     */
    public record ReportSummary(
            double totalBudget,
            double totalUsed,
            double remainingBudget,
            double budgetUsagePercentage,
            int vendorSelected,
            int vendorTotal,
            long taskCompleted,
            int taskTotal,
            double overallProgress
    ) {}
}
