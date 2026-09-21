package com.weddingmatching.model;

import java.util.Objects;

/**
 * Merepresentasikan satu vendor (mis. Elegant Garden Venue, Royal Catering).
 * Sesuai desain halaman "Vendors": punya nama, kategori, harga, dan status dipilih atau tidak.
 */
public class Vendor {

    private final int id;
    private String name;
    private VendorCategory category;
    private double price;
    private String description;
    private String contact;
    private boolean selected;

    public Vendor(int id, String name, VendorCategory category, double price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama vendor tidak boleh kosong");
        }
        if (category == null) {
            throw new IllegalArgumentException("Kategori vendor wajib diisi");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Harga vendor tidak boleh negatif");
        }
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.selected = false;
    }

    // --- Behaviour / logic utama ---

    /** Menandai vendor ini sebagai dipilih user (tombol "Pilih" di UI). */
    public void select() {
        this.selected = true;
    }

    /** Membatalkan pilihan vendor (tombol "Dipilih" ditekan lagi untuk batal). */
    public void deselect() {
        this.selected = false;
    }

    public boolean isSelected() {
        return selected;
    }

    // --- Getter & Setter (encapsulation) ---

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama vendor tidak boleh kosong");
        }
        this.name = name;
    }

    public VendorCategory getCategory() {
        return category;
    }

    public void setCategory(VendorCategory category) {
        this.category = Objects.requireNonNull(category, "Kategori tidak boleh null");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Harga vendor tidak boleh negatif");
        }
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return name + " (" + category.getDisplayName() + ") - Rp" + price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vendor)) return false;
        Vendor vendor = (Vendor) o;
        return id == vendor.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
