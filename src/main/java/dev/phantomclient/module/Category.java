package dev.phantomclient.module;

public enum Category {
    RENDER("Render", 0xFF00E5FF),
    MOVEMENT("Movement", 0xFF55FF99),
    COMBAT("Combat", 0xFFFF5577),
    UTILITY("Utility", 0xFFC77DFF);

    public final String label;
    public final int accentColor;

    Category(String label, int accentColor) {
        this.label = label;
        this.accentColor = accentColor;
    }
}
