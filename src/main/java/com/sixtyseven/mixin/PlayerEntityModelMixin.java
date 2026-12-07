package com.sixtyseven.mixin;

import com.sixtyseven.emotes.choreography.ChoreographyHelper3;
import com.sixtyseven.emotes.choreography.ChoreographyInterface;
import com.sixtyseven.skins.SkinsHelper2;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public abstract class PlayerEntityModelMixin {
   @Inject(
      method = "setArmAngle(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/util/Arm;Lnet/minecraft/client/util/math/MatrixStack;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void h0(PlayerEntityRenderState var1, Arm var2, MatrixStack var3, CallbackInfo var4) {
      if (SkinsHelper2.m$6(var1, (PlayerEntityModel)(Object)this, var2, var3)) {
         var4.cancel();
      }
   }

   @Inject(
      method = "setArmAngle(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/util/Arm;Lnet/minecraft/client/util/math/MatrixStack;)V",
      at = @At("TAIL")
   )
   private void h1(PlayerEntityRenderState var1, Arm var2, MatrixStack var3, CallbackInfo var4) {
      ChoreographyHelper3.m$4((PlayerEntityModel)(Object)this, var2, var3);
      ((ChoreographyInterface)this).sixtyseven$orangeJusticeHand(var2, var3);
   }
}
