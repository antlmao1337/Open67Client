package com.sixtyseven.mixin;

import com.sixtyseven.render.shader.DynamicTransforms;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin2 {
   @Unique
   private boolean sixtyseven$worldDrawn;

   @Inject(method = "renderWorld", at = @At("TAIL"))
   private void h0(RenderTickCounter var1, CallbackInfo var2) {
      this.sixtyseven$worldDrawn = true;
   }

   @Inject(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/state/GuiRenderState;clear()V")
   )
   private void h1(RenderTickCounter var1, boolean var2, CallbackInfo var3) {
      if (this.sixtyseven$worldDrawn) {
         this.sixtyseven$worldDrawn = false;
         DynamicTransforms.m$0();
      }
   }
}
