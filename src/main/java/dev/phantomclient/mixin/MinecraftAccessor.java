package dev.phantomclient.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Minecraft.class)
public interface MinecraftAccessor {
    @Accessor("rightClickDelay")
    int phantom$getRightClickDelay();

    @Accessor("rightClickDelay")
    void phantom$setRightClickDelay(int delay);
}
