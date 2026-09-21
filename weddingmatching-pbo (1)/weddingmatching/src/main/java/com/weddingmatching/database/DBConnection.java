package com.weddingmatching.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Class utility untuk membuka koneksi ke database MySQL.
 * Semua DAO (VendorDAO, ChecklistDAO, dst) memanggil DBConnection.getConnection()
 * untuk mendapatkan koneksi yang sama, tanpa perlu tahu detail URL/username/password.
 *
 * Konfigurasi diambil dari src/main/resources/db.properties supaya tidak hardcode
 * di dalam kode Java.
 */
public class DBConnection {

    private static final String CONFIG_FILE = "/db.properties";
    private static String url;
    private static String username;
    private static String password;

    static {
        try (InputStream input = DBConnection.class.getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException("File db.properties tidak ditemukan di classpath (src/main/resources)");
            }
            Properties props = new Properties();
            props.load(input);
            url = props.getProperty("db.url");
            username = props.getProperty("db.username");
            password = props.getProperty("db.password");
        } catch (IOException e) {
            throw new RuntimeException("Gagal membaca db.properties: " + e.getMessage(), e);
        }
    }

    private DBConnection() {
        // utility class, tidak perlu di-instantiate
    }

    /** Membuka koneksi baru ke database. Ingat untuk selalu ditutup (try-with-resources) setelah dipakai. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
