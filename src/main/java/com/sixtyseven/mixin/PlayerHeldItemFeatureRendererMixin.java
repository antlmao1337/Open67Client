package com.sixtyseven.mixin;

import com.sixtyseven.skins.SkinsHelper2;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.PlayerHeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerHeldItemFeatureRenderer.class)
public abstract class PlayerHeldItemFeatureRendererMixin {
   @Inject(method = "renderSpyglass", at = @At("HEAD"))
   private void h0(
      PlayerEntityRenderState var1,
      Arm var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      CallbackInfo var6
   ) {
      var3.push();
      SkinsHelper2.m$7(var1, (PlayerEntityModel)((FeatureRenderer)(Object)this).getContextModel(), var3);
   }

   @Inject(method = "renderSpyglass", at = @At("RETURN"))
   private void h1(
      PlayerEntityRenderState var1,
      Arm var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      CallbackInfo var6
   ) {
      var3.pop();
   }
}
