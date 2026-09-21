package com.weddingmatching.model;

/**
 * Kategori vendor yang tersedia dalam aplikasi Wedding Matching.
 * Menggunakan enum agar kategori type-safe (tidak bisa salah ketik seperti String biasa).
 */
public enum VendorCategory {
    VENUE("Venue"),
    CATERING("Catering"),
    DECORATION("Decoration"),
    MUA("MUA"),
    BRIDAL_ATTIRE("Bridal Attire"),
    DOCUMENTATION("Documentation"),
    ENTERTAINMENT("Entertainment"),
    INVITATION("Invitation"),
    OTHERS("Others");

    private final String displayName;

    VendorCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
