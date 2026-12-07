package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.ItemOutlinerModule;
import com.sixtyseven.render.shader.OutlineConfig;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin3 {
   @Shadow
   public abstract void renderItem(
      float var1, MatrixStack var2, OrderedRenderCommandQueue var3, ClientPlayerEntity var4, int var5
   );

   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("HEAD")
   )
   private void h0(
      float var1,
      MatrixStack var2,
      OrderedRenderCommandQueue var3,
      ClientPlayerEntity var4,
      int var5,
      CallbackInfo var6
   ) {
      if (!OutlineConfig.m$1()
         && ItemOutlinerModule.active()
         && ItemOutlinerModule.m$25().m$4l(var4)
         && OutlineConfig.m$0()) {
         var2.push();

         try {
            this.renderItem(var1, var2, var3, var4, var5);
         } finally {
            var2.pop();
            OutlineConfig.m$3();
         }
      }
   }

   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("TAIL")
   )
   private void h1(
      float var1,
      MatrixStack var2,
      OrderedRenderCommandQueue var3,
      ClientPlayerEntity var4,
      int var5,
      CallbackInfo var6
   ) {
      if (!OutlineConfig.m$1()) {
         OutlineConfig.m$2();
      }
   }

   @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
   private void h2(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      if (OutlineConfig.m$1()) {
         ItemOutlinerModule var12 = ItemOutlinerModule.m$25();
         if (var12 != null && var12.m$4k(var6, var4)) {
            OutlineConfig.m$4();
         } else {
            var11.cancel();
         }
      }
   }

   @Inject(method = "renderArmHoldingItem", at = @At("HEAD"), cancellable = true)
   private void h3(
      MatrixStack var1, OrderedRenderCommandQueue var2, int var3, float var4, float var5, Arm var6, CallbackInfo var7
   ) {
      if (OutlineConfig.m$1()) {
         var7.cancel();
      }
   }

   @Inject(method = "renderArm", at = @At("HEAD"), cancellable = true)
   private void h4(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, Arm var4, CallbackInfo var5) {
      if (OutlineConfig.m$1()) {
         var5.cancel();
      }
   }
}
