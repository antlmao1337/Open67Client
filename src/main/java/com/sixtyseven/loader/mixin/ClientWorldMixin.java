package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.PlacementFeature;
import com.sixtyseven.loader.runtime.SimulationDistanceFeature;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
abstract class ClientWorldMixin {
   @Inject(method = "handleBlockUpdate", at = @At("RETURN"))
   private void h0(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      PlacementFeature.m$6y((ClientWorld)(Object)this, var1, var2);
      SimulationDistanceFeature.m$l((ClientWorld)(Object)this, var1);
   }
}
