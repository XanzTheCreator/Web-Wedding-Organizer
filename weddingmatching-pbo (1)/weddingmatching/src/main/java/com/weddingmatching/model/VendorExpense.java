package com.weddingmatching.model;

import java.util.Objects;

/**
 * Pengeluaran yang berasal dari vendor yang sudah dipilih user.
 * Contoh: "Elegant Garden Venue - Rp10.000.000" pada halaman Budget > Vendor Expenses.
 */
public class VendorExpense implements Expense {

    private final Vendor vendor;

    public VendorExpense(Vendor vendor) {
        this.vendor = Objects.requireNonNull(vendor, "Vendor tidak boleh null");
    }

    @Override
    public double getAmount() {
        return vendor.getPrice();
    }

    @Override
    public VendorCategory getCategory() {
        return vendor.getCategory();
    }

    @Override
    public String getDescription() {
        return vendor.getName();
    }

    public Vendor getVendor() {
        return vendor;
    }
}
