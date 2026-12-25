package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Purely client-side Fullbright using a local Night Vision effect.
 * Sends ZERO packets to the server.
 */
public class FullbrightModule extends Module {
    public FullbrightModule() {
        super("fullbright", "Fullbright",
              "Volle Helligkeit in Höhlen & Nacht (rein lokal)",
              Category.RENDER, RiskLevel.SAFE);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null) return;
        mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false, false));
    }

    @Override
    public void onDisable(Minecraft mc) {
        if (mc.player != null) {
            mc.player.removeEffect(MobEffects.NIGHT_VISION);
        }
    }
}
