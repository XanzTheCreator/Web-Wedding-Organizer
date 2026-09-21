package com.weddingmatching.database;

import com.weddingmatching.model.Vendor;
import com.weddingmatching.model.VendorCategory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel "vendors".
 * Tugasnya: menerjemahkan objek Vendor (dari package model) menjadi baris di MySQL, dan sebaliknya.
 * DAO lain (ChecklistDAO, TimelineDAO, ExpenseDAO) mengikuti pola yang persis sama seperti ini:
 * save() untuk insert, findByWeddingPlanId() untuk ambil semua data, update() untuk ubah data.
 */
public class VendorDAO {

    /** Menyimpan vendor baru ke database, lalu mengembalikan Vendor yang sudah punya id asli dari DB. */
    public Vendor save(Vendor vendor, int weddingPlanId) throws SQLException {
        String sql = "INSERT INTO vendors (wedding_plan_id, name, category, price, description, contact, selected) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, weddingPlanId);
            stmt.setString(2, vendor.getName());
            stmt.setString(3, vendor.getCategory().name());
            stmt.setDouble(4, vendor.getPrice());
            stmt.setString(5, vendor.getDescription());
            stmt.setString(6, vendor.getContact());
            stmt.setBoolean(7, vendor.isSelected());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    int newId = keys.getInt(1);
                    Vendor saved = new Vendor(newId, vendor.getName(), vendor.getCategory(), vendor.getPrice());
                    saved.setDescription(vendor.getDescription());
                    saved.setContact(vendor.getContact());
                    if (vendor.isSelected()) saved.select();
                    return saved;
                }
            }
        }
        throw new SQLException("Gagal menyimpan vendor, tidak ada ID yang dihasilkan");
    }

    /** Mengambil semua vendor milik satu wedding plan tertentu. */
    public List<Vendor> findByWeddingPlanId(int weddingPlanId) throws SQLException {
        String sql = "SELECT * FROM vendors WHERE wedding_plan_id = ?";
        List<Vendor> result = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, weddingPlanId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRowToVendor(rs));
                }
            }
        }
        return result;
    }

    /** Update data vendor yang sudah ada (misalnya setelah user pilih/batal pilih vendor). */
    public void update(Vendor vendor) throws SQLException {
        String sql = "UPDATE vendors SET name = ?, category = ?, price = ?, description = ?, "
                + "contact = ?, selected = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vendor.getName());
            stmt.setString(2, vendor.getCategory().name());
            stmt.setDouble(3, vendor.getPrice());
            stmt.setString(4, vendor.getDescription());
            stmt.setString(5, vendor.getContact());
            stmt.setBoolean(6, vendor.isSelected());
            stmt.setInt(7, vendor.getId());
            stmt.executeUpdate();
        }
    }

    /** Menghapus vendor berdasarkan id. */
    public void delete(int vendorId) throws SQLException {
        String sql = "DELETE FROM vendors WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, vendorId);
            stmt.executeUpdate();
        }
    }

    /** Helper: mengubah satu baris ResultSet menjadi objek Vendor. */
    private Vendor mapRowToVendor(ResultSet rs) throws SQLException {
        Vendor vendor = new Vendor(
                rs.getInt("id"),
                rs.getString("name"),
                VendorCategory.valueOf(rs.getString("category")),
                rs.getDouble("price")
        );
        vendor.setDescription(rs.getString("description"));
        vendor.setContact(rs.getString("contact"));
        if (rs.getBoolean("selected")) {
            vendor.select();
        }
        return vendor;
    }
}
