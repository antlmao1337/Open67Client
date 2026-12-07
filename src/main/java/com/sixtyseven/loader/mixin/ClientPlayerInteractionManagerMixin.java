package com.sixtyseven.loader.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerMixin {
   @Accessor("currentBreakingProgress")
   float sixtyseven$getProgress();

   @Accessor("currentBreakingProgress")
   void sixtyseven$setProgress(float var1);
}
