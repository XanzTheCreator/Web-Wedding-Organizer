package com.weddingmatching.model;

import java.time.LocalDate;

/**
 * Satu tugas dalam Checklist persiapan pernikahan.
 * Contoh: "Finalize catering menu" • Catering • Due 15 September 2026.
 */
public class ChecklistItem {

    private final int id;
    private String title;
    private VendorCategory category;
    private LocalDate dueDate;
    private TaskStatus status;

    public ChecklistItem(int id, String title, VendorCategory category, LocalDate dueDate) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Judul tugas tidak boleh kosong");
        }
        this.id = id;
        this.title = title;
        this.category = category;
        this.dueDate = dueDate;
        this.status = TaskStatus.PENDING;
    }

    // --- Logic utama ---

    public void markComplete() {
        this.status = TaskStatus.COMPLETED;
    }

    public void markPending() {
        this.status = TaskStatus.PENDING;
    }

    public boolean isCompleted() {
        return status == TaskStatus.COMPLETED;
    }

    // --- Getter & Setter ---

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public VendorCategory getCategory() {
        return category;
    }

    public void setCategory(VendorCategory category) {
        this.category = category;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }
}
