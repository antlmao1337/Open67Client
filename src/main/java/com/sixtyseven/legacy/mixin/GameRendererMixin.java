package com.sixtyseven.legacy.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.legacy.module.impl.FreecamModule;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @ModifyExpressionValue(
      method = "renderHand",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/Perspective;isFirstPerson()Z")
   )
   private boolean sixtyseven$freecamHands(boolean var1) {
      FreecamModule var2 = FreecamModule.m$25();
      return var1 || var2 != null && var2.m$32() && var2.m$5a();
   }
}
