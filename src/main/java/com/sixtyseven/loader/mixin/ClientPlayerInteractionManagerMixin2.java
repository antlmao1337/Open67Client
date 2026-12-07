package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.PlacementFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
abstract class ClientPlayerInteractionManagerMixin2 {
   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
   private void h0(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      if (!PlacementFeature.m$a(MinecraftClient.getInstance(), var2, var3)) {
         var4.setReturnValue(ActionResult.FAIL);
      }
   }
}
