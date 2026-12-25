package dev.phantomclient.module;

import net.minecraft.client.Minecraft;

public abstract class Module {
    private final String id;
    private final String name;
    private final String description;
    private final Category category;
    private final RiskLevel riskLevel;

    private boolean enabled;
    private int settingValue;
    private final int minSetting;
    private final int maxSetting;
    private final String settingLabel;

    protected Module(String id, String name, String description, Category category, RiskLevel riskLevel) {
        this(id, name, description, category, riskLevel, "", 0, 0, 0);
    }

    protected Module(String id, String name, String description, Category category, RiskLevel riskLevel,
                     String settingLabel, int defaultVal, int minVal, int maxVal) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.riskLevel = riskLevel;
        this.settingLabel = settingLabel;
        this.settingValue = defaultVal;
        this.minSetting = minVal;
        this.maxSetting = maxVal;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public boolean isEnabled() { return enabled; }

    public boolean hasSetting() { return !settingLabel.isEmpty(); }
    public String getSettingLabel() { return settingLabel; }
    public int getSettingValue() { return settingValue; }

    public void cycleSetting() {
        if (!hasSetting()) return;
        settingValue++;
        if (settingValue > maxSetting) {
            settingValue = minSetting;
        }
    }

    public void setSettingValue(int val) {
        if (!hasSetting()) return;
        this.settingValue = Math.max(minSetting, Math.min(maxSetting, val));
    }

    public void setEnabled(boolean state, Minecraft mc) {
        if (this.enabled == state) return;
        this.enabled = state;
        if (mc != null && mc.player != null) {
            if (state) onEnable(mc);
            else onDisable(mc);
        }
    }

    public void toggle(Minecraft mc) {
        setEnabled(!this.enabled, mc);
    }

    public void onEnable(Minecraft mc) {}
    public void onDisable(Minecraft mc) {}
    public void onTick(Minecraft mc) {}
}
