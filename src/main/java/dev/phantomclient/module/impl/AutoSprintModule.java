package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;

/**
 * Holds vanilla sprint key only when moving forward without blocking/sneaking.
 * Behaves identically to holding Ctrl/Toggle-Sprint.
 */
public class AutoSprintModule extends Module {
    public AutoSprintModule() {
        super("auto_sprint", "AutoSprint",
              "Sprintet automatisch beim Vorwärtslaufen (wie Toggle-Sprint)",
              Category.MOVEMENT, RiskLevel.GHOST);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null || mc.screen != null) return;
        boolean forward = mc.options.keyUp.isDown();
        if (forward && !mc.player.isShiftKeyDown() && !mc.player.horizontalCollision && !mc.player.isUsingItem()) {
            mc.player.setSprinting(true);
        }
    }
}
