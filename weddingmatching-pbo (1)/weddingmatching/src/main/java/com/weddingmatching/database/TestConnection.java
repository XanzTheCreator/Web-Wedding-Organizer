package com.weddingmatching.database;

import java.sql.Connection;

/**
 * Jalankan class ini PALING PERTAMA sebelum coding DAO lainnya.
 * Kalau ini berhasil print "BERHASIL", berarti koneksi ke MySQL sudah benar
 * dan Anda bisa lanjut ke VendorDAOTest.
 */
public class  TestConnection {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("BERHASIL konek ke database: " + conn.getCatalog());
        } catch (Exception e) {
            System.out.println("GAGAL konek ke database!");
            e.printStackTrace();
        }
    }
}
