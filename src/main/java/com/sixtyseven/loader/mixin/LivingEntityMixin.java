package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.KnockbackDelayFeature;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {
   @Inject(method = "takeKnockback", at = @At("HEAD"), cancellable = true)
   private void h0(double var1, double var3, double var5, CallbackInfo var7) {
      if ((Object)this instanceof ServerPlayerEntity var8 && KnockbackDelayFeature.m$1h(var8, var1, var3, var5)) {
         var7.cancel();
      }
   }
}
