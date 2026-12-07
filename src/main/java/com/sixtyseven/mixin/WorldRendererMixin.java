package com.sixtyseven.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.sixtyseven.render.shader.ShaderHelper;
import com.sixtyseven.render.shader.ShaderHelper2;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
   @Inject(method = "render", at = @At("HEAD"))
   private void h0(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      ShaderHelper.m$1(var5, var6, var2.getTickProgress(false));
   }

   @Inject(method = "pushEntityRenders", at = @At("TAIL"))
   private void h1(MatrixStack var1, WorldRenderState var2, OrderedRenderCommandQueue var3, CallbackInfo var4) {
      ShaderHelper2.m$3(var1, var2, var3);
   }
}
