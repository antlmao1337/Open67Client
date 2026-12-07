package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.sixtyseven.module.impl.AnimationsModule;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin2 {
   @Unique
   private float sixtyseven$swingProgress;

   @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), argsOnly = true, ordinal = 3)
   private float h0(float var1) {
      AnimationsModule var2 = AnimationsModule.active();
      return var2 != null && var2.m$36() ? 0.0F : var1;
   }

   @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
   private void h1(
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
      this.sixtyseven$swingProgress = var5;
   }

   @ModifyReturnValue(method = "shouldSkipHandAnimationOnSwap", at = @At("RETURN"))
   private boolean sixtyseven$replaceInPlace(boolean var1, ItemStack var2, ItemStack var3) {
      AnimationsModule var4 = AnimationsModule.active();
      return var1 || var4 != null && var4.m$36();
   }

   @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true)
   private void h2(float var1, MatrixStack var2, int var3, Arm var4, CallbackInfo var5) {
      AnimationsModule var6 = AnimationsModule.active();
      if (var6 != null) {
         String var7 = var6.swingMotion.get();
         if ("Rotate".equals(var7) || "Static".equals(var7)) {
            var5.cancel();
         } else if ("Compact".equals(var7)) {
            float var8 = var6.m$59(var1);
            float var9 = MathHelper.sin(MathHelper.sqrt(var8) * (float) Math.PI);
            float var10 = var6.m$6c();
            var2.translate(var3 * -0.1F * var9 * var10, 0.055F * var9 * var10, 0.0F);
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var3 * -9.0F * var9 * var10));
            var5.cancel();
         }
      }
   }

   @ModifyExpressionValue(
      method = "updateHeldItems",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;getHandEquippingProgress(F)F"
      )
   )
   private float sixtyseven$keepRaised(float var1) {
      AnimationsModule var2 = AnimationsModule.active();
      return var2 != null && var2.m$3b() ? 1.0F : var1;
   }

   @Inject(method = "resetEquipProgress", at = @At("HEAD"), cancellable = true)
   private void h3(Hand var1, CallbackInfo var2) {
      AnimationsModule var3 = AnimationsModule.active();
      if (var3 != null && var3.m$3b()) {
         var2.cancel();
      }
   }

   @Inject(method = "applyEatOrDrinkTransformation", at = @At("HEAD"), cancellable = true)
   private void h4(MatrixStack var1, float var2, Arm var3, ItemStack var4, PlayerEntity var5, CallbackInfo var6) {
      AnimationsModule var7 = AnimationsModule.active();
      if (var7 != null && var7.m$36()) {
         var6.cancel();
      }
   }

   @Inject(method = "applyEquipOffset", at = @At("TAIL"))
   private void h5(MatrixStack var1, Arm var2, float var3, CallbackInfo var4) {
      AnimationsModule var5 = AnimationsModule.active();
      if (var5 != null) {
         int var6 = var2 == Arm.RIGHT ? 1 : -1;
         var1.translate(-var6 * var5.centerPull.m$7(), var5.liftY.m$7(), var5.liftZ.m$7());
         float var7 = var5.handPitch.m$7();
         if (var5.m$36()) {
            var7 += (var2 == Arm.RIGHT ? -1 : 1) * var5.m$4x(this.sixtyseven$swingProgress);
         }

         float var8 = var5.handYaw.m$7();
         float var9 = var5.handRoll.m$7();
         if (var8 != 0.0F) {
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * var8));
         }

         if (var7 != 0.0F) {
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var7));
         }

         if (var9 != 0.0F) {
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var6 * var9));
         }
      }
   }
}
