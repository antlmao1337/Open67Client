package com.sixtyseven.render.shader;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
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
import com.sixtyseven.module.impl.ItemOutlinerModule;
import com.sixtyseven.render.RenderHelper;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import org.lwjgl.system.MemoryStack;

public final class OutlineConfig {
   private static final float q = 1080.0F;
   private static final int B = 48;
   private static final int F = new Std140SizeCalculator().putVec4().putVec4().putVec4().putVec4().get();
   private static final RenderPipeline r = RenderPipeline.builder()
      .withLocation(SixtysevenHelper.id("pipeline/item_outline_spread"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(SixtysevenHelper.id("core/item_outline_spread"))
      .withSampler("MaskSampler")
      .withSampler("MaskDepthSampler")
      .withSampler("SceneDepthSampler")
      .withUniform("OutlineConfig", UniformType.UNIFORM_BUFFER)
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
      .build();
   private static final RenderPipeline x = RenderPipeline.builder()
      .withLocation(SixtysevenHelper.id("pipeline/item_outline"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(SixtysevenHelper.id("core/item_outline"))
      .withSampler("SpreadSampler")
      .withUniform("OutlineConfig", UniformType.UNIFORM_BUFFER)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
      .build();
   private static GpuTexture X;
   private static GpuTexture l;
   private static GpuTexture h;
   private static GpuTextureView n;
   private static GpuTextureView O;
   private static GpuTextureView b;
   private static GpuBuffer E;
   private static int k;
   private static int K;
   private static boolean u;
   private static boolean a;
   private static GpuTextureView m;
   private static GpuTextureView D;

   private OutlineConfig() {
   }

   public static boolean m$1() {
      return u;
   }

   public static void m$4() {
      a = true;
   }

   public static boolean m$0() {
      Framebuffer var2 = MinecraftClient.getInstance().getFramebuffer();
      int var3 = var2.textureWidth;
      int var4 = var2.textureHeight;
      if (var3 > 0 && var4 > 0 && var2.getColorAttachmentView() != null && var2.getDepthAttachmentView() != null) {
         GpuDevice var5 = RenderSystem.getDevice();
         if (X == null || var3 != k || var4 != K) {
            m$5();
            byte var6 = 12;
            X = var5.createTexture(() -> "67client item outline mask", var6, TextureFormat.RGBA8, var3, var4, 1, 1);
            l = var5.createTexture(
               () -> "67client item outline mask depth", var6, TextureFormat.DEPTH32, var3, var4, 1, 1
            );
            h = var5.createTexture(() -> "67client item outline spread", var6, TextureFormat.RGBA8, var3, var4, 1, 1);
            n = var5.createTextureView(X);
            O = var5.createTextureView(l);
            b = var5.createTextureView(h);
            k = var3;
            K = var4;
         }

         if (E == null) {
            E = var5.createBuffer(() -> "67client item outline config", 136, F);
         }

         var5.createCommandEncoder().clearColorAndDepthTextures(X, 0, l, 1.0);
         m = RenderSystem.outputColorTextureOverride;
         D = RenderSystem.outputDepthTextureOverride;
         RenderSystem.outputColorTextureOverride = n;
         RenderSystem.outputDepthTextureOverride = O;
         u = true;
         a = false;
         return true;
      } else {
         return false;
      }
   }

   public static void m$3() {
      RenderSystem.outputColorTextureOverride = m;
      RenderSystem.outputDepthTextureOverride = D;
      m = null;
      D = null;
      u = false;
   }

   public static void m$2() {
      ItemOutlinerModule var0 = ItemOutlinerModule.m$25();
      if (a && var0 != null && n != null) {
         a = false;
         Framebuffer var1 = MinecraftClient.getInstance().getFramebuffer();
         if (var1.textureWidth == k
            && var1.textureHeight == K
            && var1.getColorAttachmentView() != null
            && var1.getDepthAttachmentView() != null) {
            float var2 = Math.max(1.0F, K / 1080.0F);
            float var3 = var0.width.m$7() * var2;
            float var4 = var0.glow.m$7() / 100.0F;
            float var5 = var4 > 0.0F ? var0.glowSize.m$7() * var2 : 0.0F;
            int var6 = Math.min(48, (int)Math.ceil(var3 + var5) + 1);
            int var7 = var0.m$52();
            int var8 = var0.m$68() == 1 ? var0.m$5r() : var7;
            float var9 = (float)var0.phase();
            GpuDevice var10 = RenderSystem.getDevice();
            CommandEncoder var11 = var10.createCommandEncoder();

            try (MemoryStack var12 = MemoryStack.stackPush()) {
               ByteBuffer var13 = Std140Builder.onStack(var12, F)
                  .putVec4(
                     RenderHelper.m$9(var7) / 255.0F,
                     RenderHelper.m$5(var7) / 255.0F,
                     RenderHelper.m$2(var7) / 255.0F,
                     var0.opacity.m$7() / 100.0F
                  )
                  .putVec4(
                     RenderHelper.m$9(var8) / 255.0F,
                     RenderHelper.m$5(var8) / 255.0F,
                     RenderHelper.m$2(var8) / 255.0F,
                     var0.fill.m$7() / 100.0F
                  )
                  .putVec4(var3, var5, var4, var6)
                  .putVec4(var9, var0.m$68(), var0.shimmer.on() ? 1.0F : 0.0F, var2)
                  .get();
               var11.writeToBuffer(E.slice(), var13);
            }

            GpuSampler var22 = RenderSystem.getSamplerCache().get(FilterMode.NEAREST);

            try (RenderPass var23 = var11.createRenderPass(() -> "67client item outline spread", b, OptionalInt.empty())) {
               var23.setPipeline(r);
               var23.setUniform("OutlineConfig", E);
               var23.bindTexture("MaskSampler", n, var22);
               var23.bindTexture("MaskDepthSampler", O, var22);
               var23.bindTexture("SceneDepthSampler", var1.getDepthAttachmentView(), var22);
               var23.draw(0, 3);
            }

            try (RenderPass var24 = var11.createRenderPass(
                  () -> "67client item outline", var1.getColorAttachmentView(), OptionalInt.empty()
               )) {
               var24.setPipeline(x);
               var24.setUniform("OutlineConfig", E);
               var24.bindTexture("SpreadSampler", b, var22);
               var24.draw(0, 3);
            }
         }
      }
   }

   public static void m$5() {
      if (!u) {
         for (GpuTextureView var4 : new GpuTextureView[]{n, O, b}) {
            if (var4 != null) {
               var4.close();
            }
         }

         for (GpuTexture var8 : new GpuTexture[]{X, l, h}) {
            if (var8 != null) {
               var8.close();
            }
         }

         b = null;
         O = null;
         n = null;
         h = null;
         l = null;
         X = null;
         K = 0;
         k = 0;
         a = false;
      }
   }
}
