package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.sixtyseven.module.impl.AntiGhostBlockModule;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {
   @WrapOperation(
      method = "handleBlockUpdate",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/PendingUpdateManager;hasPendingUpdate(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;)Z"
      )
   )
   private boolean sixtyseven$antiGhostAnswer(
      PendingUpdateManager var1, BlockPos var2, BlockState var3, Operation<Boolean> var4
   ) {
      boolean var5 = (Boolean)var4.call(var1, var2, var3);
      boolean var6 = AntiGhostBlockModule.m$5u((ClientWorld)(Object)this, var2);
      return var5 && !var6;
   }

   @Inject(method = "handlePlayerActionResponse", at = @At("TAIL"))
   private void h0(int var1, CallbackInfo var2) {
      AntiGhostBlockModule.m$1((ClientWorld)(Object)this, var1);
   }
}
