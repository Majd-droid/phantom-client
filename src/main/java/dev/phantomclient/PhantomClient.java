package dev.phantomclient;

import dev.phantomclient.config.ConfigManager;
import dev.phantomclient.gui.ClickGuiScreen;
import dev.phantomclient.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PhantomClient implements ClientModInitializer {
    public static final String MOD_ID = "phantomclient";
    public static final String NAME = "PhantomClient";
    public static final String VERSION = "1.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final ModuleManager MODULES = new ModuleManager();
    public static final ConfigManager CONFIG = new ConfigManager();

    private boolean rShiftWasDown = false;
    private boolean endKeyWasDown = false;

    @Override
    public void onInitializeClient() {
        MODULES.init();
        CONFIG.load(MODULES);

        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
        LOGGER.info("{} v{} initialized (Right-Shift = Menu, End = Panic Key).", NAME, VERSION);
    }

    private void onClientTick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }

        long ctx = GLFW.glfwGetCurrentContext();
        if (ctx != 0L) {
            // Right Shift: Toggle ClickGUI Menu
            boolean rShiftDown = GLFW.glfwGetKey(ctx, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (rShiftDown && !rShiftWasDown) {
                if (mc.screen instanceof ClickGuiScreen) {
                    mc.setScreen(null);
                    CONFIG.save(MODULES);
                } else if (mc.screen == null) {
                    mc.setScreen(new ClickGuiScreen());
                }
            }
            rShiftWasDown = rShiftDown;

            // End Key: Instant Panic Mode (disables all modules & hides HUD immediately)
            boolean endDown = GLFW.glfwGetKey(ctx, GLFW.GLFW_KEY_END) == GLFW.GLFW_PRESS;
            if (endDown && !endKeyWasDown) {
                MODULES.panicDisableAll(mc);
                if (mc.screen instanceof ClickGuiScreen) {
                    mc.setScreen(null);
                }
                CONFIG.save(MODULES);
                mc.player.displayClientMessage(
                    Component.literal("§7[Phantom] §cPanic Mode aktiviert — alle Module aus."), true
                );
            }
            endKeyWasDown = endDown;
        }

        MODULES.tickAll(mc);
    }
}
