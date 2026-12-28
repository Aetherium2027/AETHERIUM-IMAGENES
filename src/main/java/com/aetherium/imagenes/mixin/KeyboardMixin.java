package com.aetherium.imagenes.mixin;

import com.aetherium.imagenes.SkillSlotInput;
import net.minecraft.client.KeyboardHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
    private void aetherium$captureSkillSlotBeforeHotbar(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        if (SkillSlotInput.captureNumberKey(window, key, action)) {
            ci.cancel();
        }
    }
}
