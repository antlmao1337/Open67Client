package com.sixtyseven.render.shader;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.impl.MotionBlurModule;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.ui.UiHelper2;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class DynamicTransforms {
   private static final double k = 12.0;
   private static final RenderPipeline r = RenderPipeline.builder()
      .withLocation(SixtysevenHelper.id("pipeline/motion_blur"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(SixtysevenHelper.id("core/motion_blur"))
      .withSampler("InSampler")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
      .build();
   private static GpuTexture b;
   private static GpuTextureView X;
   private static int B;
   private static int l;
   private static boolean O;
   private static long q;
   private static double a;

   private DynamicTransforms() {
   }

   public static void m$0() {
      MotionBlurModule var0 = MotionBlurModule.m$25();
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var0 != null && var0.isEnabled() && var1.world != null) {
         Framebuffer var2 = var1.getFramebuffer();
         int var3 = var2.textureWidth;
         int var4 = var2.textureHeight;
         if (var3 > 0 && var4 > 0 && var2.getColorAttachment() != null) {
            long var5 = System.nanoTime();
            double var7 = q == 0L ? 0.0 : (var5 - q) / 1.0E9;
            q = var5;
            a = a + (1.0 - a) * (1.0 - Math.exp(-12.0 * Math.max(0.0, var7)));
            if (a > 0.999) {
               a = 1.0;
            }

            GpuDevice var9 = RenderSystem.getDevice();
            if (b == null || var3 != B || var4 != l) {
               k();
               b = var9.createTexture(() -> "67client motion blur", 5, TextureFormat.RGBA8, var3, var4, 1, 1);
               X = var9.createTextureView(b);
               B = var3;
               l = var4;
               O = false;
            }

            CommandEncoder var10 = var9.createCommandEncoder();
            if (O) {
               float var11 = var0.m$5h(var7, a);
               int var12 = RenderHelper.m$6(-1, UiHelper2.accent() | 0xFF000000, var0.m$6h());
               Vector4f var13 = new Vector4f(
                  RenderHelper.m$9(var12) / 255.0F,
                  RenderHelper.m$5(var12) / 255.0F,
                  RenderHelper.m$2(var12) / 255.0F,
                  var11
               );
               GpuBufferSlice var14 = RenderSystem.getDynamicUniforms()
                  .write(new Matrix4f(), var13, new Vector3f(), new Matrix4f());

               try (RenderPass var15 = var10.createRenderPass(
                     () -> "67client motion blur", var2.getColorAttachmentView(), OptionalInt.empty()
                  )) {
                  var15.setPipeline(r);
                  var15.setUniform("DynamicTransforms", var14);
                  var15.bindTexture("InSampler", X, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                  var15.draw(0, 3);
               }
            }

            var10.copyTextureToTexture(var2.getColorAttachment(), b, 0, 0, 0, 0, 0, var3, var4);
            O = true;
         }
      }
   }

   public static void m$1() {
      O = false;
      a = 0.0;
      q = 0L;
   }

   private static void k() {
      if (X != null) {
         X.close();
         X = null;
      }

      if (b != null) {
         b.close();
         b = null;
      }
   }
}
