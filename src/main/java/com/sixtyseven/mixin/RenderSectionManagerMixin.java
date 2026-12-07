package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/render/chunk/RenderSectionManager", remap = false)
public abstract class RenderSectionManagerMixin {
   @ModifyExpressionValue(
      method = "shouldUseOcclusionCulling",
      remap = false,
      require = 0,
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;chunkCullingEnabled:Z", remap = true)
   )
   private boolean sixtyseven$freelookTerrain(boolean var1, Camera var2) {
      return var1 && !FreelookModule.m$6v(var2);
   }
}
