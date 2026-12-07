package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GameOptions.class)
public abstract class GameOptionsMixin {
   @Shadow
   private Perspective perspective;

   @ModifyVariable(method = "setPerspective", at = @At("HEAD"), argsOnly = true)
   private Perspective h0(Perspective var1) {
      FreelookModule var2 = FreelookModule.m$25();
      return var2 == null ? var1 : var2.m$4v(this.perspective, var1);
   }
}
