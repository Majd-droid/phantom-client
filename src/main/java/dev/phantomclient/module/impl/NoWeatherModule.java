package dev.phantomclient.module.impl;

import dev.phantomclient.module.Category;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.RiskLevel;
import net.minecraft.client.Minecraft;

/**
 * Clears rain & thunder visuals locally on the client only.
 */
public class NoWeatherModule extends Module {
    public NoWeatherModule() {
        super("no_weather", "NoWeather",
              "Blendet Regen & Gewitter nur auf deinem Bildschirm aus",
              Category.RENDER, RiskLevel.SAFE);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.level != null) {
            mc.level.setRainLevel(0.0f);
            mc.level.setThunderLevel(0.0f);
        }
    }
}
