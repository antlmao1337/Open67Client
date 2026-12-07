package com.sixtyseven.loader.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.sixtyseven.loader.runtime.SixtySevenClientMod;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
   @Inject(
      method = "render",
      at = @At(
         value = "INVOKE",
         shift = Shift.AFTER,
         target = "Lnet/minecraft/client/gui/hud/InGameHud;render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V"
      )
   )
   private void h0(CallbackInfo var1, @Local DrawContext var2) {
      SixtySevenClientMod.drawHud(var2);
   }
}
