package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.JumpCirclesModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin2 {
   @Inject(method = "jump", at = @At("HEAD"))
   private void h0(CallbackInfo var1) {
      if ((Object)this instanceof ClientPlayerEntity var2 && var2 == MinecraftClient.getInstance().player) {
         JumpCirclesModule var3 = JumpCirclesModule.m$25();
         if (var3 != null && var3.isEnabled()) {
            var3.m$4c(var2);
         }
      }
   }
}
