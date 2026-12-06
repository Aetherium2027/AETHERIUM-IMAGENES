package com.aetherium.imagenes.mixin;

import com.aetherium.imagenes.SkillSlotInput;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
    private void aetherium$castSkillWithNumberAndLeftClick(CallbackInfoReturnable<Boolean> cir) {
        if (SkillSlotInput.handleLeftClick((MinecraftClient) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
