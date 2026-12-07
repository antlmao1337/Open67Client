package com.sixtyseven.loader.mixin;

import com.sixtyseven.hud.HudHelper;
import com.sixtyseven.loader.runtime.SixtySevenClientMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.util.InputUtil.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class MouseMixin2 {
   @Inject(method = "onMouseButton", at = @At("HEAD"))
   private void h0(long var1, MouseInput var3, int var4, CallbackInfo var5) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      if (var1 == var6.getWindow().getHandle() && (var6.currentScreen == null || var4 == 0)) {
         HudHelper.m$2(var3.button(), var4 == 1);
      }

      if (var1 == var6.getWindow().getHandle() && var6.currentScreen == null && var4 == 1) {
         if (var3.button() == 0) {
            SixtySevenClientMod.leftClick();
         }

         SixtySevenClientMod.boundKey(Type.MOUSE.createFromCode(var3.button()));
      }
   }

   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void h1(long var1, double var3, double var5, CallbackInfo var7) {
      if (SixtySevenClientMod.scroll(var5)) {
         var7.cancel();
      }
   }
}
