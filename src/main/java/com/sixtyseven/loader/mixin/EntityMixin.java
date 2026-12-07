package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
   private void h0(double var1, double var3, CallbackInfo var5) {
      FakeLootDropFeature var6 = FakeLootDropFeature.m$25();
      if (var6 != null && var6.preview.m$5() && (Object)this == MinecraftClient.getInstance().player) {
         var6.preview.m$c(var1, var3);
         var5.cancel();
      }
   }
}
