package com.sixtyseven.legacy.mixin;

import com.sixtyseven.legacy.module.impl.FreecamModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
   @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
   private void h0(PlayerEntity var1, CallbackInfoReturnable<Boolean> var2) {
      Entity var3 = (Entity)(Object)this;
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.player != null && var3 == var4.player && var1 == var4.player) {
         FreecamModule var5 = FreecamModule.m$25();
         if (var5 != null && var5.m$32() && var5.m$38()) {
            var2.setReturnValue(false);
         }
      }
   }
}
