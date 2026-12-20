package dev.twerkshamer.mixin;

import dev.twerkshamer.LabelRenderer;
import net.minecraft.client.entity.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererMixin {
    @Inject(method = "render(Lnet/minecraft/client/entity/AbstractClientPlayerEntity;DDDFF)V", at = @At("TAIL"))
    private void twerkshamer$label(AbstractClientPlayerEntity p, double x, double y, double z,
                                   float yaw, float tickDelta, CallbackInfo ci) {
        LabelRenderer.render(p, x, y, z);
    }
}
