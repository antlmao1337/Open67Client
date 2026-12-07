package com.sixtyseven.loader.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ChunkRendererRegion.class)
public abstract class ChunkRendererRegionMixin {
   @ModifyReturnValue(method = "getBlockState", at = @At("RETURN"))
   private BlockState sixtyseven$displayBlock(BlockState var1) {
      return FakeLootDropFeature.m$1j(var1);
   }
}
