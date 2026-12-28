package com.aetherium.imagenes.mixin;

import com.aetherium.imagenes.SkillSlotInput;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftClientMixin {
    @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
    private void aetherium$preventRepeatedAttackDuringSkillGesture(CallbackInfoReturnable<Boolean> cir) {
        if (SkillSlotInput.shouldCancelVanillaAttack()) {
            cir.setReturnValue(false);
        }
    }
}
