package com.weddingmatching.model;

/**
 * Akun pengguna aplikasi Wedding Matching.
 * Password sengaja disimpan sebagai hash (bukan plain text) — proses hashing
 * dan penyimpanan ke database menjadi bagian modul Database (Ade).
 */
public class User {

    private final int id;
    private String username;
    private String passwordHash;
    private String fullName;
    private String email;

    public User(int id, String username, String passwordHash, String fullName, String email) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username tidak boleh kosong");
        }
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.email = email;
    }

    public boolean checkPassword(String hashToCompare) {
        return passwordHash != null && passwordHash.equals(hashToCompare);
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
