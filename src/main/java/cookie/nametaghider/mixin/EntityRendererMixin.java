package cookie.nametaghider.mixin;

import cookie.nametaghider.NameTagHiderClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Runs at the very END of render-state extraction (RETURN) with a very high priority,
 * so it executes AFTER vanilla and after other mods' injections at the same point.
 * Whatever name text anything put on the render state for the local player gets wiped,
 * so no nametag is submitted for it.
 */
@Mixin(value = EntityRenderer.class, priority = Integer.MAX_VALUE)
public abstract class EntityRendererMixin<T extends Entity, S extends EntityRenderState> {

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void nametaghider$forceHideOwn(T entity, S state, float partialTick, CallbackInfo ci) {
        if (!NameTagHiderClient.hideOwn) return;
        if (entity == Minecraft.getInstance().player) {
            state.nameTag = null;
            state.nameTagAttachment = null;
        }
    }
}
