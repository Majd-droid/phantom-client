package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * Purely client-side Entity ESP via Minecraft's native glowing outline shader.
 * Mode 1 = Players only | Mode 2 = Players + All Living Mobs.
 * Sends ZERO packets to the server.
 */
public class EntityEspModule extends Module {
    public EntityEspModule() {
        super("entity_esp", "Entity ESP",
              "Leuchtende Umrisse durch Wände (Rechtsklick: 1=Spieler, 2=Alle)",
              Category.RENDER, RiskLevel.SAFE, "Modus", 1, 1, 2);
    }

    public boolean shouldHighlight(Entity entity) {
        if (!isEnabled()) return false;
        Minecraft mc = Minecraft.getInstance();
        if (entity == null || entity == mc.player) return false;
        if (getSettingValue() == 1) {
            return entity instanceof Player;
        }
        return entity instanceof LivingEntity;
    }
}
