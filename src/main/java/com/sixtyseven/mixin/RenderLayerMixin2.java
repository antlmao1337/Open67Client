package com.sixtyseven.mixin;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderLayer.class)
public interface RenderLayerMixin2 {
   @Invoker("of")
   static RenderLayer sixtyseven$fxCreate(String var0, RenderSetup var1) {
      throw new AssertionError();
   }
}
