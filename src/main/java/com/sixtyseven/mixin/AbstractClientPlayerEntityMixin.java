package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.SkinProtectModule;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityMixin {
   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void h0(CallbackInfoReturnable<SkinTextures> var1) {
      SkinProtectModule var2 = SkinProtectModule.m$25();
      if (var2 != null && var2.isEnabled()) {
         var1.setReturnValue(
            var2.m$62(((AbstractClientPlayerEntity)(Object)this).getUuid(), (SkinTextures)var1.getReturnValue())
         );
      }
   }
}
