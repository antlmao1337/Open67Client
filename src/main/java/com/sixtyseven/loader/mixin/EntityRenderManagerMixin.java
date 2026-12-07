package com.sixtyseven.loader.mixin;

import com.sixtyseven.social.Singleplayer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderManager.class)
abstract class EntityRenderManagerMixin {
   @Inject(method = "getAndUpdateRenderState", at = @At("RETURN"))
   private void h0(Entity var1, float var2, CallbackInfoReturnable<EntityRenderState> var3) {
      EntityRenderState var4 = (EntityRenderState)var3.getReturnValue();
      if (var4.displayName != null && var1 instanceof PlayerEntity var5) {
         var4.displayName = Singleplayer.highlight(var5.getGameProfile(), var4.displayName);
      }
   }
}
