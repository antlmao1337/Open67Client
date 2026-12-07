package com.sixtyseven.mixin;

import com.sixtyseven.render.shader.sky.SkyHelper10;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.world.MoonPhase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRendering.class)
public abstract class SkyRenderingMixin {
   @Inject(method = "renderTopSky", at = @At("HEAD"), cancellable = true)
   private void h0(int var1, CallbackInfo var2) {
      if (SkyHelper10.m$d()) {
         SkyHelper10.m$a();
         var2.cancel();
      }
   }

   @Inject(method = "renderGlowingSky", at = @At("HEAD"), cancellable = true)
   private void h1(MatrixStack var1, float var2, int var3, CallbackInfo var4) {
      if (SkyHelper10.m$d()) {
         var4.cancel();
      }
   }

   @Inject(method = "renderCelestialBodies", at = @At("HEAD"), cancellable = true)
   private void h2(
      MatrixStack var1, float var2, float var3, float var4, MoonPhase var5, float var6, float var7, CallbackInfo var8
   ) {
      if (SkyHelper10.m$d()) {
         var8.cancel();
      }
   }

   @Inject(method = "renderSkyDark", at = @At("HEAD"), cancellable = true)
   private void h3(CallbackInfo var1) {
      if (SkyHelper10.m$d()) {
         var1.cancel();
      }
   }
}
