package com.sixtyseven.mixin;

import com.sixtyseven.skins.SkinsHelper2;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin3 {
   @Inject(method = "renderArm", at = @At("HEAD"), cancellable = true)
   private void h0(
      MatrixStack var1,
      OrderedRenderCommandQueue var2,
      int var3,
      Identifier var4,
      ModelPart var5,
      boolean var6,
      CallbackInfo var7
   ) {
      PlayerEntityModel var8 = (PlayerEntityModel)((PlayerEntityRenderer)(Object)this).getModel();
      if (SkinsHelper2.m$1(var1, var2, var3, var5 == var8.rightArm)) {
         var7.cancel();
      }
   }
}
