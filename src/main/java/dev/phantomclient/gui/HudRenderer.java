package dev.phantomclient.gui;

import dev.phantomclient.PhantomClient;
import dev.phantomclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HudRenderer {
    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        if (!PhantomClient.MODULES.hud.isEnabled()) return;

        // Top-Left Watermark + Coords
        String brand = "§b§lPHANTOM §7v" + PhantomClient.VERSION;
        String coords = String.format("§7XYZ: §f%d %d %d  §7FPS: §f%d",
            (int) mc.player.getX(), (int) mc.player.getY(), (int) mc.player.getZ(), mc.getFps());

        int bw = Math.max(mc.font.width(brand), mc.font.width(coords)) + 12;
        g.fill(6, 6, 6 + bw, 32, 0xAA10131E);
        g.fill(6, 6, 8, 32, 0xFF00E5FF);
        g.drawString(mc.font, brand, 12, 10, 0xFFFFFFFF, true);
        g.drawString(mc.font, coords, 12, 21, 0xFFFFFFFF, true);

        // Top-Right Active Modules ArrayList (sorted longest first)
        List<Module> active = new ArrayList<>();
        for (Module m : PhantomClient.MODULES.getAll()) {
            if (m.isEnabled() && m != PhantomClient.MODULES.hud) {
                active.add(m);
            }
        }
        active.sort(Comparator.comparingInt((Module m) -> mc.font.width(m.getName())).reversed());

        int screenW = mc.getWindow().getGuiScaledWidth();
        int y = 6;
        for (Module m : active) {
            String text = m.getName() + (m.hasSetting() ? " §7" + m.getSettingValue() : "");
            int tw = mc.font.width(text);
            int x = screenW - tw - 12;
            g.fill(x - 4, y, screenW - 4, y + 12, 0xAA10131E);
            g.fill(screenW - 6, y, screenW - 4, y + 12, m.getCategory().accentColor);
            g.drawString(mc.font, text, x, y + 2, 0xFFFFFFFF, true);
            y += 13;
        }
    }
}
