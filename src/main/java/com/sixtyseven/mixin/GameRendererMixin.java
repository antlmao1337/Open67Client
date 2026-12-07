package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @Inject(method = "updateCamera", at = @At("HEAD"))
   private void h0(RenderTickCounter var1, CallbackInfo var2) {
      FreelookModule var3 = FreelookModule.m$25();
      if (var3 != null) {
         var3.m$21();
      }
   }
}
