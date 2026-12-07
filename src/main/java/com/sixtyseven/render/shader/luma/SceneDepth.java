package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.cave.CaveHelper4;
import com.sixtyseven.render.shader.ShaderHelper;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.DynamicUniforms.TransformsValue;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class SceneDepth {
   private static final RenderPipeline q = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
      .withLocation(SixtysevenHelper.id("pipeline/cave_walls"))
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(true)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   private static final RenderPipeline a = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
      .withLocation(SixtysevenHelper.id("pipeline/cave_walls_behind_rock"))
      .withVertexShader(SixtysevenHelper.id("core/cave_walls"))
      .withFragmentShader(SixtysevenHelper.id("core/cave_walls"))
      .withSampler("SceneDepth")
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(true)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   private static final int h = 24;
   private static final int B = 8388608;
   private static final float k = 24.0F;
   private static final Map<Long, SceneDepth.NestedLA> O = new HashMap<>();
   private static ByteBuffer X;
   private static boolean r;
   private static int b;
   private static boolean l;

   private SceneDepth() {
   }

   public static int m$0() {
      return b;
   }

   public static int m$2() {
      return O.size();
   }

   public static void render(
      MatrixStack var0, Vec3d var1, Map<Long, CaveHelper4> var2, float var3, float var4, boolean var5
   ) {
      if (!r) {
         try {
            k(var2);
            b = 0;
            if (O.isEmpty() || var3 <= 0.004F) {
               return;
            }

            k(var0, var1, var3, var4, var5);
         } catch (RuntimeException var7) {
            m$1();
            r = true;
            SixtysevenHelper.LOG
               .error("Cave walls couldn't be drawn and will retry after the module or world reloads", (Throwable)var7);
         }
      }
   }

   public static void m$1() {
      r = false;

      for (SceneDepth.NestedLA var2 : O.values()) {
         var2.buffer.close();
      }

      O.clear();
      b = 0;
      l = false;
   }

   private static void k(Map<Long, CaveHelper4> var0) {
      Iterator var2 = O.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (!var0.containsKey(var3.getKey())) {
            ((SceneDepth.NestedLA)var3.getValue()).buffer.close();
            var2.remove();
         }
      }

      int var11 = 0;
      long var4 = 0L;

      for (Entry var7 : var0.entrySet()) {
         CaveHelper4 var8 = (CaveHelper4)var7.getValue();
         SceneDepth.NestedLA var9 = O.get(var7.getKey());
         if (var9 == null || var9.mesh != var8) {
            if (var8.quads == 0) {
               if (var9 == null) {
                  continue;
               }

               var9.buffer.close();
               O.remove(var7.getKey());
               if (true) {
                  continue;
               }
            }

            if (var11 >= 24 || var4 >= 8388608L) {
               break;
            }

            var11++;
            var4 += var8.quads * 64L;
            GpuBuffer var10 = k(var8);
            if (var9 != null) {
               var9.buffer.close();
            }

            O.put((Long)var7.getKey(), new SceneDepth.NestedLA(var8, var10));
         }
      }
   }

   private static GpuBuffer k(CaveHelper4 var0) {
      int var1 = var0.quads * 64;
      if (X == null || X.capacity() < var1) {
         if (X != null) {
            MemoryUtil.memFree(X);
         }

         X = MemoryUtil.memAlloc(Math.max(var1, 1048576));
      }

      X.clear();
      X.asIntBuffer().put(var0.data(), 0, var0.quads * 4 * 4);
      X.limit(var1);
      return RenderSystem.getDevice().createBuffer(() -> "67client cave walls", 32, X);
   }

   private static void k(MatrixStack var0, Vec3d var1, float var2, float var3, boolean var4) {
      Matrix4f var6 = new Matrix4f(RenderSystem.getModelViewMatrix()).mul(var0.peek().getPositionMatrix());
      FrustumIntersection var7 = ShaderHelper.valid()
         ? new FrustumIntersection(new Matrix4f(ShaderHelper.m$5()).mul(var6))
         : null;
      ArrayList<SceneDepth.NestedLA> var8 = new ArrayList<>();
      ArrayList<TransformsValue> var9 = new ArrayList<>();
      int var10 = 0;

      for (SceneDepth.NestedLA var12 : O.values()) {
         CaveHelper4 var13 = var12.mesh;
         float var14 = (float)(var13.originX - var1.x);
         float var15 = (float)(var13.originZ - var1.z);
         if (var7 == null
            || var7.testAab(
               var14, (float)(var13.minY - var1.y), var15, var14 + 16.0F, (float)(var13.maxY - var1.y), var15 + 16.0F
            )) {
            float var16 = (float)Math.hypot(var14 + 8.0F, var15 + 8.0F);
            float var17 = var2 * (1.0F - k((var16 - (var3 - 24.0F)) / 24.0F));
            if (!(var17 <= 0.004F)) {
               Matrix4f var18 = new Matrix4f(var6).translate(var14, (float)(var13.originY - var1.y), var15);
               var9.add(
                  new TransformsValue(var18, new Vector4f(1.0F, 1.0F, 1.0F, var17), new Vector3f(), new Matrix4f())
               );
               var8.add(var12);
               var10 = Math.max(var10, var13.quads);
               if (false) {
                  break;
               }
            }
         }
      }

      if (!var8.isEmpty()) {
         GpuBufferSlice[] var22 = RenderSystem.getDynamicUniforms()
            .writeTransforms(var9.toArray(new TransformsValue[0]));
         ShapeIndexBuffer var23 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
         GpuBuffer var24 = var23.getIndexBuffer(var10 * 6);
         Framebuffer var25 = MinecraftClient.getInstance().getFramebuffer();
         GpuTextureView var26 = var25.getDepthAttachmentView();
         boolean var27 = var4 && var26 != null;
         RenderPass var28 = var26 != null && !var27
            ? RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(
                  () -> "67client cave walls",
                  var25.getColorAttachmentView(),
                  OptionalInt.empty(),
                  var26,
                  OptionalDouble.empty()
               )
            : RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> "67client cave walls", var25.getColorAttachmentView(), OptionalInt.empty());

         label107: {
            try {
               var28.setPipeline(var27 ? a : q);
               RenderSystem.bindDefaultUniforms(var28);
               if (var27) {
                  var28.bindTexture("SceneDepth", var26, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
               }

               var28.setIndexBuffer(var24, var23.getIndexType());
               int var29 = 0;

               while (var29 < var8.size()) {
                  SceneDepth.NestedLA var19 = (SceneDepth.NestedLA)var8.get(var29);
                  var28.setUniform("DynamicTransforms", var22[var29]);
                  var28.setVertexBuffer(0, var19.buffer);
                  if (false) {
                     break label107;
                  }

                  var28.drawIndexed(0, 0, var19.mesh.quads * 6, 1);
                  var29++;
                  if (false) {
                     break;
                  }
               }
            } catch (Throwable var21) {
               if (var28 != null) {
                  try {
                     var28.close();
                  } catch (Throwable var20) {
                     var21.addSuppressed(var20);
                  }
               }

               throw var21;
            }

            if (var28 != null) {
               var28.close();
            }

            b = var8.size();
         }

         if (!l) {
            l = true;
            SixtysevenHelper.LOG.info("Cave walls: drawing {} chunks ({} on the card)", var8.size(), O.size());
         }
      }
   }

   private static float k(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static final class NestedLA {
      final CaveHelper4 mesh;
      final GpuBuffer buffer;

      NestedLA(CaveHelper4 var1, GpuBuffer var2) {
         this.mesh = var1;
         this.buffer = var2;
      }
   }
}
