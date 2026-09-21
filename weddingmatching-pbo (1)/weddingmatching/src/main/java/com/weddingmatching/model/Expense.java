package com.weddingmatching.model;

/**
 * Abstraksi untuk setiap jenis pengeluaran dalam Budget.
 * Diimplementasikan oleh VendorExpense (biaya dari vendor terpilih)
 * dan ManualExpense (pengeluaran yang diinput manual oleh user, kategori "Others").
 *
 * Dengan interface ini, class Budget tidak perlu tahu asal pengeluarannya dari mana
 * (polymorphism) — cukup panggil getAmount(), getCategory(), getDescription().
 */
public interface Expense {
    double getAmount();
    VendorCategory getCategory();
    String getDescription();
}
