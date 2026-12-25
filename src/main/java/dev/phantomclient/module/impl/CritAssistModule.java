package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Legit-style Sprint-Jump Crit Assist: jumps naturally when swinging at a target on ground.
 * Uses normal vanilla jump rather than packet-spoofed mini-crits (which GrimAC/Vulcan instant-ban).
 */
public class CritAssistModule extends Module {
    public CritAssistModule() {
        super("crit_assist", "JumpCrit Assist",
              "Springt beim Angreifen automatisch für echte Critical Hits",
              Category.COMBAT, RiskLevel.RISKY);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null || mc.screen != null) return;
        if (!mc.player.onGround() || mc.player.isInWater()) return;
        if (mc.options.keyAttack.isDown() && mc.hitResult != null && mc.hitResult.getType() == HitResult.Type.ENTITY) {
            EntityHitResult ehr = (EntityHitResult) mc.hitResult;
            if (ehr.getEntity() instanceof LivingEntity) {
                mc.player.jumpFromGround();
            }
        }
    }
}
