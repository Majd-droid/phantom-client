package dev.phantomclient.module.impl;

import dev.phantomclient.mixin.MinecraftAccessor;
import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;

/**
 * Reduces client right-click placement delay (default 1 tick to avoid instant-place flags).
 */
public class FastPlaceModule extends Module {
    public FastPlaceModule() {
        super("fast_place", "FastPlace",
              "Schnelleres Block-Platzieren (Rechtsklick: Delay 0-3 Ticks)",
              Category.UTILITY, RiskLevel.GHOST, "Delay", 1, 0, 3);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        MinecraftAccessor accessor = (MinecraftAccessor) mc;
        int targetDelay = getSettingValue();
        if (accessor.phantom$getRightClickDelay() > targetDelay) {
            accessor.phantom$setRightClickDelay(targetDelay);
        }
    }
}
