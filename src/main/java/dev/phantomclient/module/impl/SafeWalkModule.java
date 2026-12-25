package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

/**
 * Automatically presses vanilla Shift when standing at a block edge (Eagle / SafeBridge).
 */
public class SafeWalkModule extends Module {
    private boolean forcedSneak = false;

    public SafeWalkModule() {
        super("safe_walk", "SafeWalk",
              "Automatisches Sneaken an Blockkanten beim Bridgen",
              Category.MOVEMENT, RiskLevel.GHOST);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null || mc.level == null || mc.screen != null) return;

        if (mc.player.onGround()) {
            BlockPos below = BlockPos.containing(mc.player.getX(), mc.player.getY() - 0.5, mc.player.getZ());
            boolean atEdge = mc.level.getBlockState(below).isAir();
            if (atEdge) {
                mc.options.keyShift.setDown(true);
                forcedSneak = true;
                return;
            }
        }

        if (forcedSneak) {
            mc.options.keyShift.setDown(false);
            forcedSneak = false;
        }
    }

    @Override
    public void onDisable(Minecraft mc) {
        if (forcedSneak && mc != null) {
            mc.options.keyShift.setDown(false);
            forcedSneak = false;
        }
    }
}
