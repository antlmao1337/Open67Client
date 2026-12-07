package com.sixtyseven.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import net.minecraft.client.gl.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesMixin {
   @Accessor("TRANSFORMS_AND_PROJECTION_SNIPPET")
   static Snippet sixtyseven$fxMatricesProjection() {
      throw new AssertionError();
   }

   @Invoker("register")
   static RenderPipeline sixtyseven$fxRegister(RenderPipeline var0) {
      throw new AssertionError();
   }
}
