package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "changeLookDirection(DD)V", at = @At("HEAD"), cancellable = true)
   private void h0(double var1, double var3, CallbackInfo var5) {
      FreelookModule var6 = FreelookModule.m$25();
      if (var6 != null && var6.m$t() && (Object)this == MinecraftClient.getInstance().player) {
         var6.look(var1, var3);
         var5.cancel();
      }
   }
}
