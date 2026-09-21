package com.weddingmatching.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Mengelola anggaran pernikahan: total budget, daftar pengeluaran (baik dari vendor
 * maupun manual), sisa budget, dan breakdown per kategori.
 * Sesuai halaman "Budget": Total Budget, Total Terpakai, Sisa Budget, Budget Breakdown.
 */
public class Budget {

    private double totalBudget;
    private final List<Expense> expenses = new ArrayList<>();

    public Budget(double totalBudget) {
        if (totalBudget < 0) {
            throw new IllegalArgumentException("Total budget tidak boleh negatif");
        }
        this.totalBudget = totalBudget;
    }

    // --- Logic utama ---

    public void addExpense(Expense expense) {
        if (expense == null) {
            throw new IllegalArgumentException("Expense tidak boleh null");
        }
        expenses.add(expense);
    }

    public void removeExpense(Expense expense) {
        expenses.remove(expense);
    }

    /** Total seluruh pengeluaran yang sudah tercatat ("TOTAL TERPAKAI"). */
    public double getTotalUsed() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    /** Sisa budget yang belum terpakai ("SISA BUDGET"). */
    public double getRemaining() {
        return totalBudget - getTotalUsed();
    }

    /** Persentase budget yang sudah terpakai, dibulatkan (contoh: 50 untuk "50% digunakan"). */
    public double getUsagePercentage() {
        if (totalBudget == 0) return 0;
        return (getTotalUsed() / totalBudget) * 100.0;
    }

    /** Breakdown total pengeluaran per kategori, untuk chart "Budget Breakdown". */
    public Map<VendorCategory, Double> getBreakdownByCategory() {
        Map<VendorCategory, Double> breakdown = new EnumMap<>(VendorCategory.class);
        for (Expense e : expenses) {
            breakdown.merge(e.getCategory(), e.getAmount(), Double::sum);
        }
        return breakdown;
    }

    public List<Expense> getExpenses() {
        return new ArrayList<>(expenses);
    }

    // --- Getter & Setter ---

    public double getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(double totalBudget) {
        if (totalBudget < 0) {
            throw new IllegalArgumentException("Total budget tidak boleh negatif");
        }
        this.totalBudget = totalBudget;
    }
}
