package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
   @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
   private void h0(CallbackInfo var1) {
      FakeLootDropFeature var2 = FakeLootDropFeature.m$25();
      if (var2 != null && var2.isEnabled() && var2.preview.m$d()) {
         var1.cancel();
      }
   }

   @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
   private void h1(CallbackInfoReturnable<Boolean> var1) {
      FakeLootDropFeature var2 = FakeLootDropFeature.m$25();
      if (var2 != null && var2.preview.m$5()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void h2(boolean var1, CallbackInfo var2) {
      FakeLootDropFeature var3 = FakeLootDropFeature.m$25();
      if (var3 != null && var3.preview.m$5()) {
         var2.cancel();
      }
   }
}
