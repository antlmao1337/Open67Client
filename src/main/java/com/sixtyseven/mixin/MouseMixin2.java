package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin2 {
   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void h0(long var1, double var3, double var5, CallbackInfo var7) {
      MinecraftClient var8 = MinecraftClient.getInstance();
      FreelookModule var9 = FreelookModule.m$25();
      if (var1 == var8.getWindow().getHandle() && var8.currentScreen == null && var9 != null && var9.m$4d(var5)) {
         var7.cancel();
      }
   }
}
