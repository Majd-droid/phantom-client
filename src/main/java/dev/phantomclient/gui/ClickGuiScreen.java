package dev.phantomclient.gui;

import dev.phantomclient.PhantomClient;
import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/**
 * Sleek dark 4-column ClickGUI opened with Right-Shift.
 * Left-Click: Toggle module | Right-Click: Cycle module setting.
 * Uses direct GLFW mouse edge-detection inside render() for maximum version stability.
 */
public class ClickGuiScreen extends Screen {
    private boolean leftWasDown = true;
    private boolean rightWasDown = true;

    private static final int COL_W = 148;
    private static final int COL_GAP = 12;
    private static final int HEADER_H = 22;
    private static final int ROW_H = 24;

    public ClickGuiScreen() {
        super(Component.literal("PhantomClient"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        Minecraft mc = Minecraft.getInstance();

        // Read mouse button edges directly via GLFW (works identically across MC 26.x)
        long ctx = GLFW.glfwGetCurrentContext();
        boolean leftDown = ctx != 0L && GLFW.glfwGetMouseButton(ctx, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean rightDown = ctx != 0L && GLFW.glfwGetMouseButton(ctx, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        boolean leftClicked = leftDown && !leftWasDown;
        boolean rightClicked = rightDown && !rightWasDown;
        leftWasDown = leftDown;
        rightWasDown = rightDown;

        // Subtle dark vignette backdrop
        g.fill(0, 0, this.width, this.height, 0x88080A12);

        // Top Title Bar
        String title = "PHANTOM CLIENT v" + PhantomClient.VERSION + "  |  [Rechts-Shift] Menü  •  [Ende] Panic-Mode";
        g.drawCenteredString(this.font, title, this.width / 2, 14, 0xFF00E5FF);

        // Risk Legend
        g.drawCenteredString(this.font,
            "§a[SAFE] = 0 Server-Pakete   §e[GHOST] = Stealth-Input   §c[RISKY] = Anti-Cheat-Risiko!",
            this.width / 2, 28, 0xFFCCCCCC);

        Category[] cats = Category.values();
        int totalW = cats.length * COL_W + (cats.length - 1) * COL_GAP;
        int startX = (this.width - totalW) / 2;
        int startY = 48;

        Module hoveredModule = null;

        for (int c = 0; c < cats.length; c++) {
            Category cat = cats[c];
            int cx = startX + c * (COL_W + COL_GAP);
            List<Module> list = PhantomClient.MODULES.getByCategory(cat);
            int panelH = HEADER_H + list.size() * ROW_H + 6;

            // Panel shadow & background
            g.fill(cx - 1, startY - 1, cx + COL_W + 1, startY + panelH + 1, cat.accentColor);
            g.fill(cx, startY, cx + COL_W, startY + panelH, 0xEE121520);

            // Column Header
            g.fill(cx, startY, cx + COL_W, startY + HEADER_H, 0xFF1B2032);
            g.drawString(this.font, cat.label.toUpperCase(), cx + 8, startY + 7, cat.accentColor, true);

            // Module Rows
            int ry = startY + HEADER_H + 3;
            for (Module m : list) {
                boolean hovered = mouseX >= cx + 3 && mouseX <= cx + COL_W - 3 && mouseY >= ry && mouseY <= ry + ROW_H - 2;
                if (hovered) {
                    hoveredModule = m;
                    if (leftClicked) {
                        m.toggle(mc);
                        PhantomClient.CONFIG.save(PhantomClient.MODULES);
                    } else if (rightClicked && m.hasSetting()) {
                        m.cycleSetting();
                        PhantomClient.CONFIG.save(PhantomClient.MODULES);
                    }
                }

                int rowBg = m.isEnabled() ? 0xFF22304A : (hovered ? 0xFF1E2436 : 0xFF161A28);
                g.fill(cx + 3, ry, cx + COL_W - 3, ry + ROW_H - 2, rowBg);

                // Left active bar
                if (m.isEnabled()) {
                    g.fill(cx + 3, ry, cx + 6, ry + ROW_H - 2, cat.accentColor);
                }

                // Module Name + optional Setting Value
                String label = m.getName();
                if (m.hasSetting()) {
                    label += " §7(" + m.getSettingValue() + ")";
                }
                int textCol = m.isEnabled() ? 0xFFFFFFFF : 0xFFB0B8C8;
                g.drawString(this.font, label, cx + 10, ry + 7, textCol, true);

                // Risk Badge on right
                String badge = m.getRiskLevel().tag;
                int bw = this.font.width(badge);
                g.drawString(this.font, badge, cx + COL_W - bw - 7, ry + 7, m.getRiskLevel().color, false);

                ry += ROW_H;
            }
        }

        // Bottom Panic Button
        int btnW = 190;
        int btnH = 22;
        int bx = (this.width - btnW) / 2;
        int by = this.height - 54;
        boolean panicHover = mouseX >= bx && mouseX <= bx + btnW && mouseY >= by && mouseY <= by + btnH;
        g.fill(bx - 1, by - 1, bx + btnW + 1, by + btnH + 1, 0xFFFF4455);
        g.fill(bx, by, bx + btnW, by + btnH, panicHover ? 0xFF661A24 : 0xFF3A1219);
        g.drawCenteredString(this.font, "ALLE MODULE AUS (PANIC)", this.width / 2, by + 7, 0xFFFFCCCC);
        if (panicHover && leftClicked) {
            PhantomClient.MODULES.panicDisableAll(mc);
            PhantomClient.CONFIG.save(PhantomClient.MODULES);
        }

        // Footer Tooltip Bar
        if (hoveredModule != null) {
            String tip = hoveredModule.getDescription() + "  |  " + hoveredModule.getRiskLevel().tooltip;
            g.fill(0, this.height - 24, this.width, this.height, 0xDD0C0E16);
            g.drawCenteredString(this.font, tip, this.width / 2, this.height - 16, 0xFFE0F0FF);
        }
    }
}
