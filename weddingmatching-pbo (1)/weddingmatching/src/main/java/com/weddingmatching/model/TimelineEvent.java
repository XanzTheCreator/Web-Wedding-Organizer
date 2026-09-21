package com.weddingmatching.model;

import java.time.LocalDate;

/**
 * Satu event pada Timeline persiapan pernikahan.
 * Contoh: "Book Wedding Venue" - 15 September 2026 - Venue.
 */
public class TimelineEvent {

    private final int id;
    private String title;
    private LocalDate eventDate;
    private VendorCategory category;
    private String description;

    public TimelineEvent(int id, String title, LocalDate eventDate, VendorCategory category) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Judul event tidak boleh kosong");
        }
        this.id = id;
        this.title = title;
        this.eventDate = eventDate;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public VendorCategory getCategory() {
        return category;
    }

    public void setCategory(VendorCategory category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
