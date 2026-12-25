package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;

public class HudModule extends Module {
    public HudModule() {
        super("hud", "Overlay HUD",
              "Zeigt aktive Module, Koordinaten & FPS an",
              Category.RENDER, RiskLevel.SAFE);
    }
}
