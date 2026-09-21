package com.weddingmatching.model;

import java.time.LocalDate;

/**
 * Pengeluaran yang diinput manual oleh user lewat tombol "+ Tambah Pengeluaran"
 * pada halaman Budget, biasanya masuk kategori "Others".
 */
public class ManualExpense implements Expense {

    private final int id;
    private String description;
    private double amount;
    private VendorCategory category;
    private LocalDate date;

    public ManualExpense(int id, String description, double amount, VendorCategory category, LocalDate date) {
        if (amount < 0) {
            throw new IllegalArgumentException("Jumlah pengeluaran tidak boleh negatif");
        }
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public VendorCategory getCategory() {
        return category;
    }

    @Override
    public String getDescription() {
        return description;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Jumlah pengeluaran tidak boleh negatif");
        }
        this.amount = amount;
    }

    public void setCategory(VendorCategory category) {
        this.category = category;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
