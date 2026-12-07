package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.render.entity.ItemFrameEntityRenderer;
import net.minecraft.client.render.entity.state.ItemFrameEntityRenderState;
import net.minecraft.entity.decoration.ItemFrameEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFrameEntityRenderer.class)
public class ItemFrameEntityRendererMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/decoration/ItemFrameEntity;Lnet/minecraft/client/render/entity/state/ItemFrameEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void h0(ItemFrameEntity var1, ItemFrameEntityRenderState var2, float var3, CallbackInfo var4) {
      if (FakeLootDropFeature.m$1k(var1.getHeldItemStack()) != var1.getHeldItemStack()) {
         var2.mapId = null;
         var2.displayName = null;
      }
   }
}
