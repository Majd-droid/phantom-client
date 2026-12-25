package dev.phantomclient.mixin;

import dev.phantomclient.PhantomClient;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityGlowMixin {
    @Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true)
    private void phantom$onIsCurrentlyGlowing(CallbackInfoReturnable<Boolean> cir) {
        if (PhantomClient.MODULES.entityEsp != null
            && PhantomClient.MODULES.entityEsp.shouldHighlight((Entity) (Object) this)) {
            cir.setReturnValue(true);
        }
    }
}
