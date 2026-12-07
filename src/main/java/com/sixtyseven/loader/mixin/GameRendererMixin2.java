package com.sixtyseven.loader.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.loader.runtime.SixtySevenClientMod;
import com.sixtyseven.ui.clickgui.ResetArrangementScreen;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin2 {
   @ModifyArg(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gl/GlobalSettings;set(IIDJLnet/minecraft/client/render/RenderTickCounter;ILnet/minecraft/client/render/Camera;Z)V"
      ),
      index = 5
   )
   private int h0(int var1) {
      return ResetArrangementScreen.blurRadius(var1);
   }

   @ModifyExpressionValue(
      method = "getFov",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F", ordinal = 0)
   )
   private float sixtyseven$customFov(float var1) {
      return SixtySevenClientMod.sprintFov(var1);
   }

   @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
   private void h1(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      var4.setReturnValue(SixtySevenClientMod.fov(var4.getReturnValueF()));
   }
}
