package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.CreamyKeysModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
   @Inject(method = "onMouseButton", at = @At("HEAD"))
   private void h0(long var1, MouseInput var3, int var4, CallbackInfo var5) {
      CreamyKeysModule var6 = CreamyKeysModule.m$25();
      if (var6 != null && var1 == MinecraftClient.getInstance().getWindow().getHandle()) {
         var6.m$4a(var3.button(), var4);
      }
   }

   @Inject(method = "onMouseScroll", at = @At("HEAD"))
   private void h1(long var1, double var3, double var5, CallbackInfo var7) {
      CreamyKeysModule var8 = CreamyKeysModule.m$25();
      if (var8 != null && var1 == MinecraftClient.getInstance().getWindow().getHandle()) {
         var8.m$4b(var5);
      }
   }
}
