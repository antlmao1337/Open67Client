package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.sixtyseven.module.impl.AnimationsModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
   @ModifyReturnValue(method = "getHandSwingDuration", at = @At("RETURN"))
   private int sixtyseven$swingSpeed(int var1) {
      AnimationsModule var2 = AnimationsModule.active();
      if (var2 != null && MinecraftClient.getInstance().player == (Object)this) {
         float var3 = var2.m$3w();
         return var3 <= 0.01F ? var1 : Math.max(1, Math.round(var1 / var3));
      } else {
         return var1;
      }
   }

   @Inject(method = "swingHand(Lnet/minecraft/util/Hand;Z)V", at = @At("HEAD"), cancellable = true)
   private void h0(Hand var1, boolean var2, CallbackInfo var3) {
      LivingEntity var4 = (LivingEntity)(Object)this;
      AnimationsModule var5 = AnimationsModule.active();
      if (var5 != null && MinecraftClient.getInstance().player == var4 && var4.handSwinging && var5.m$36()) {
         var3.cancel();
      }
   }
}
