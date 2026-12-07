package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.block.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/world/LevelSlice", remap = false)
public abstract class LevelSliceMixin {
   @Inject(
      target = @Desc(args = {int.class, int.class, int.class}, ret = BlockState.class, value = "getBlockState"),
      at = @At("RETURN"),
      cancellable = true
   )
   private void h0(int var1, int var2, int var3, CallbackInfoReturnable<BlockState> var4) {
      BlockState var5 = (BlockState)var4.getReturnValue();
      BlockState var6 = FakeLootDropFeature.m$1j(var5);
      if (var6 != var5) {
         var4.setReturnValue(var6);
      }
   }
}
