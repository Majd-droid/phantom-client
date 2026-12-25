package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;

/**
 * Automatically swaps a Totem of Undying into your offhand when offhand is empty
 * and your health drops below the configured threshold (with human swap delay).
 * NOTE: Inventory swaps while moving/fighting can be flagged by strict anti-cheats!
 */
public class AutoTotemModule extends Module {
    private int cooldownTicks = 0;

    public AutoTotemModule() {
        super("auto_totem", "AutoTotem",
              "Legt Totem automatisch in die Offhand (Rechtsklick: HP-Schwelle)",
              Category.UTILITY, RiskLevel.RISKY, "HP <=", 12, 4, 20);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null || mc.gameMode == null || mc.screen != null) return;
        if (cooldownTicks > 0) {
            cooldownTicks--;
            return;
        }
        if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;
        if (mc.player.getHealth() > getSettingValue()) return;

        // Search player inventory for Totem of Undying
        int foundSlot = -1;
        for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getItem(i).is(Items.TOTEM_OF_UNDYING)) {
                foundSlot = i;
                break;
            }
        }
        if (foundSlot == -1) return;

        // Convert inventory index to container slot ID (hotbar 0-8 -> 36-44, main 9-35 -> 9-35)
        int containerSlot = foundSlot < 9 ? foundSlot + 36 : foundSlot;
        int syncId = mc.player.inventoryMenu.containerId;
        // ClickType.SWAP with button 40 swaps directly with Offhand slot!
        mc.gameMode.handleInventoryMouseClick(syncId, containerSlot, 40, ClickType.SWAP, mc.player);
        cooldownTicks = 8; // Humanized delay between swaps
    }
}
