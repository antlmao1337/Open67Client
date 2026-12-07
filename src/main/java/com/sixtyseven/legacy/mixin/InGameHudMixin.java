package com.sixtyseven.legacy.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.legacy.module.impl.FreecamModule;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InGameHud.class)
public class InGameHudMixin {
   @ModifyExpressionValue(
      method = "renderCrosshair",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/Perspective;isFirstPerson()Z")
   )
   private boolean sixsevenclient$freecamCrosshairInThirdPerson(boolean var1) {
      FreecamModule var2 = FreecamModule.m$25();
      return var2 != null && var2.m$32() && var2.m$38() && !var1 ? true : var1;
   }
}
