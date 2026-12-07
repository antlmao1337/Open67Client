package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.NameProtectModule;
import com.sixtyseven.module.impl.NametagsModule;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin2 {
   @Inject(
      method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void h0(
      PlayerEntityRenderState var1,
      MatrixStack var2,
      OrderedRenderCommandQueue var3,
      CameraRenderState var4,
      CallbackInfo var5
   ) {
      if (NametagsModule.m$1n(var1)) {
         var5.cancel();
      } else {
         NameProtectModule var6 = NameProtectModule.active();
         if (var6 != null && var1.playerName != null) {
            var1.playerName = var6.m$z(var1.playerName);
         }
      }
   }
}
