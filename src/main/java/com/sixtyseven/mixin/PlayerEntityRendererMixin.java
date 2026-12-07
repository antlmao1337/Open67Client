package com.sixtyseven.mixin;

import com.sixtyseven.emotes.EmotesHelper5;
import com.sixtyseven.emotes.choreography.ChoreographyHelper3;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.BipedEntityModel.ArmPose;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
   @Inject(method = "renderArm", at = @At("HEAD"))
   private void h0(CallbackInfo var1) {
      ChoreographyHelper3.m$2((BipedEntityModel<?>)((PlayerEntityRenderer)(Object)this).getModel());
   }

   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void h1(PlayerLikeEntity var1, PlayerEntityRenderState var2, float var3, CallbackInfo var4) {
      if (EmotesHelper5.m$3(var1.getId())) {
         var2.rightHandItemState.clear();
         var2.leftHandItemState.clear();
         var2.rightHandItem = ItemStack.EMPTY;
         var2.leftHandItem = ItemStack.EMPTY;
         var2.spyglassState.clear();
         var2.rightArmPose = ArmPose.EMPTY;
         var2.leftArmPose = ArmPose.EMPTY;
         var2.handSwingProgress = 0.0F;
         var2.isUsingItem = false;
         var2.itemUseTime = 0.0F;
      }
   }
}
