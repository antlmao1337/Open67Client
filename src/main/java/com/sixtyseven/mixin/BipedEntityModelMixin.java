package com.sixtyseven.mixin;

import com.sixtyseven.emotes.EmotesHelper5;
import com.sixtyseven.emotes.choreography.ChoreographyHelper12;
import com.sixtyseven.emotes.choreography.ChoreographyHelper3;
import com.sixtyseven.emotes.choreography.ChoreographyInterface;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BipedEntityModel.class)
public abstract class BipedEntityModelMixin implements ChoreographyInterface {
   @Unique
   private ChoreographyHelper12 sixtyseven$orangeJusticeRig;

   @Override
   public ChoreographyHelper12 sixtyseven$orangeJusticeRig() {
      if (this.sixtyseven$orangeJusticeRig == null) {
         this.sixtyseven$orangeJusticeRig = new ChoreographyHelper12((BipedEntityModel<?>)(Object)this);
      }

      return this.sixtyseven$orangeJusticeRig;
   }

   @Override
   public void sixtyseven$orangeJusticeHand(Arm var1, MatrixStack var2) {
      if (this.sixtyseven$orangeJusticeRig != null) {
         this.sixtyseven$orangeJusticeRig.m$3(var1, var2);
      }
   }

   @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;)V", at = @At("HEAD"))
   private void h0(BipedEntityRenderState var1, CallbackInfo var2) {
      if (this.sixtyseven$orangeJusticeRig != null) {
         this.sixtyseven$orangeJusticeRig.m$2();
      }

      ChoreographyHelper3.m$2((BipedEntityModel<?>)(Object)this);
   }

   @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;)V", at = @At("TAIL"))
   private void h1(BipedEntityRenderState var1, CallbackInfo var2) {
      if (var1 instanceof PlayerEntityRenderState var3) {
         EmotesHelper5.m$0((BipedEntityModel<?>)(Object)this, var3);
      }
   }
}
