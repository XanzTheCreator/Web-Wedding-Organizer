package com.weddingmatching.database;

import com.weddingmatching.model.Vendor;
import com.weddingmatching.model.VendorCategory;

import java.util.List;

/**
 * Jalankan class ini SETELAH TestConnection berhasil.
 * Ini akan: (1) insert satu wedding_plan dummy langsung lewat SQL manual,
 * (2) simpan vendor baru lewat VendorDAO, (3) ambil lagi datanya dari database
 * untuk membuktikan proses simpan & baca berjalan benar.
 */
public class VendorDAOTest {
    public static void main(String[] args) {
        try {
            // Pastikan ada 1 baris di wedding_plans dengan id = 1 untuk dites.
            // Kalau belum ada, jalankan dulu query ini manual di Workbench:
            // INSERT INTO wedding_plans (user_id, couple_names, total_budget) VALUES (1, 'Test Couple', 50000000);
            // (pastikan juga sudah ada 1 baris di tabel users dengan id = 1)

            int weddingPlanId = 1;

            VendorDAO vendorDAO = new VendorDAO();

            // 1. Simpan vendor baru
            Vendor newVendor = new Vendor(0, "Test Venue", VendorCategory.VENUE, 10_000_000);
            newVendor.setDescription("Vendor percobaan dari VendorDAOTest");
            Vendor saved = vendorDAO.save(newVendor, weddingPlanId);
            System.out.println("Berhasil simpan vendor dengan id baru: " + saved.getId());

            // 2. Ambil lagi semua vendor milik wedding plan ini
            List<Vendor> vendors = vendorDAO.findByWeddingPlanId(weddingPlanId);
            System.out.println("Jumlah vendor ditemukan: " + vendors.size());
            for (Vendor v : vendors) {
                System.out.println(" - " + v);
            }

        } catch (Exception e) {
            System.out.println("Terjadi error saat test VendorDAO!");
            e.printStackTrace();
        }
    }
}
