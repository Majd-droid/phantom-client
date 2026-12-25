package dev.phantomclient.module;

public enum RiskLevel {
    SAFE("SAFE", 0xFF44FF88, "Rein clientseitig — 0 Pakete an den Server"),
    GHOST("GHOST", 0xFFFFCC33, "Stealth-Timing — auf strengen AC-Servern vorsichtig nutzen"),
    RISKY("RISKY", 0xFFFF4455, "Hohes Bann-Risiko auf Anti-Cheat-Servern (Grim/Polar/Vulcan)");

    public final String tag;
    public final int color;
    public final String tooltip;

    RiskLevel(String tag, int color, String tooltip) {
        this.tag = tag;
        this.color = color;
        this.tooltip = tooltip;
    }
}
