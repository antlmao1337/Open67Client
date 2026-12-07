package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.BlockOutlineModule;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin3 {
   @Inject(
      method = "renderTargetBlockOutline(Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/util/math/MatrixStack;ZLnet/minecraft/client/render/state/WorldRenderState;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void h0(Immediate var1, MatrixStack var2, boolean var3, WorldRenderState var4, CallbackInfo var5) {
      BlockOutlineModule var6 = BlockOutlineModule.m$25();
      if (var6 != null && var6.isEnabled()) {
         var5.cancel();
      }
   }
}
