package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.CreamyKeysModule;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
   @Inject(method = "onKey", at = @At("HEAD"))
   private void h0(long var1, int var3, KeyInput var4, CallbackInfo var5) {
      CreamyKeysModule var6 = CreamyKeysModule.m$25();
      if (var6 != null && var1 == MinecraftClient.getInstance().getWindow().getHandle()) {
         var6.m$49(var4.key(), var4.scancode(), var3);
      }
   }
}
