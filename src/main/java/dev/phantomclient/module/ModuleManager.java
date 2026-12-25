package dev.phantomclient.module;

import dev.phantomclient.module.impl.*;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public FullbrightModule fullbright;
    public EntityEspModule entityEsp;
    public NoWeatherModule noWeather;
    public HudModule hud;
    public AutoSprintModule autoSprint;
    public SafeWalkModule safeWalk;
    public FastPlaceModule fastPlace;
    public TriggerBotModule triggerBot;
    public AutoTotemModule autoTotem;
    public CritAssistModule critAssist;

    public void init() {
        modules.clear();
        // RENDER (Pure client-side visuals)
        fullbright = register(new FullbrightModule());
        entityEsp  = register(new EntityEspModule());
        noWeather  = register(new NoWeatherModule());
        hud        = register(new HudModule());

        // MOVEMENT (Legit-input helpers)
        autoSprint = register(new AutoSprintModule());
        safeWalk   = register(new SafeWalkModule());

        // COMBAT (Ghost / Risky)
        triggerBot = register(new TriggerBotModule());
        critAssist = register(new CritAssistModule());

        // UTILITY
        fastPlace  = register(new FastPlaceModule());
        autoTotem  = register(new AutoTotemModule());

        // Enable HUD by default so user immediately sees mod loaded
        hud.setEnabled(true, null);
    }

    private <T extends Module> T register(T module) {
        modules.add(module);
        return module;
    }

    public List<Module> getAll() {
        return modules;
    }

    public List<Module> getByCategory(Category category) {
        List<Module> out = new ArrayList<>();
        for (Module m : modules) {
            if (m.getCategory() == category) out.add(m);
        }
        return out;
    }

    public Module getById(String id) {
        for (Module m : modules) {
            if (m.getId().equals(id)) return m;
        }
        return null;
    }

    public void tickAll(Minecraft mc) {
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onTick(mc);
            }
        }
    }

    public void panicDisableAll(Minecraft mc) {
        for (Module m : modules) {
            m.setEnabled(false, mc);
        }
    }
}
