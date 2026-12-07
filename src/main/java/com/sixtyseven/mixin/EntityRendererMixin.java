package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.NametagsModule;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
   @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
   private void h0(
      EntityRenderState var1,
      MatrixStack var2,
      OrderedRenderCommandQueue var3,
      CameraRenderState var4,
      CallbackInfo var5
   ) {
      if (NametagsModule.m$1n(var1)) {
         var5.cancel();
      }
   }
}
