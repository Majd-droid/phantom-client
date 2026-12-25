package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Ghost TriggerBot: ONLY attacks when your real crosshair is directly on a LivingEntity
 * AND your 1.9+ attack cooldown is charged (>= 94%), with randomized human reaction jitter.
 * Never alters reach or rotation packets.
 */
public class TriggerBotModule extends Module {
    private int waitTicks = 0;

    public TriggerBotModule() {
        super("trigger_bot", "TriggerBot",
              "Schlägt bei vollem Cooldown, wenn Fadenkreuz auf Ziel liegt (Rechtsklick: Max-Jitter)",
              Category.COMBAT, RiskLevel.GHOST, "Jitter", 2, 0, 5);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null || mc.gameMode == null || mc.screen != null) return;
        if (mc.player.isUsingItem()) return;

        if (waitTicks > 0) {
            waitTicks--;
            return;
        }

        HitResult hit = mc.hitResult;
        if (hit == null || hit.getType() != HitResult.Type.ENTITY) return;

        Entity target = ((EntityHitResult) hit).getEntity();
        if (!(target instanceof LivingEntity living) || !living.isAlive() || target == mc.player) return;

        // Wait until attack bar is properly charged so attacks look natural and deal full damage
        if (mc.player.getAttackStrengthScale(0.0f) >= 0.94f) {
            mc.gameMode.attack(mc.player, living);
            mc.player.swing(InteractionHand.MAIN_HAND);
            int maxJitter = getSettingValue();
            waitTicks = maxJitter > 0 ? ThreadLocalRandom.current().nextInt(1, maxJitter + 2) : 0;
        }
    }
}
