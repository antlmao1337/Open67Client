package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.LumaContract;
import com.sixtyseven.mixin.RenderLayerMixin2;
import com.sixtyseven.mixin.RenderPipelinesMixin;
import com.sixtyseven.module.impl.LumaModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class Sakura {
   private static final float[][] O = new float[][]{
      {0.0F, 0.12F},
      {0.15F, 0.48F},
      {0.38F, 0.78F},
      {0.68F, 1.03F},
      {0.88F, 1.12F},
      {1.02F, 0.96F},
      {1.09F, 0.71F},
      {1.05F, 0.46F},
      {0.93F, 0.23F},
      {0.74F, 0.06F},
      {0.43F, -0.05F},
      {0.0F, -0.13F}
   };
   private static final float[][] X = new float[][]{
      {0.0F, -0.06F},
      {0.34F, -0.13F},
      {0.65F, -0.23F},
      {0.84F, -0.43F},
      {0.83F, -0.61F},
      {0.69F, -0.8F},
      {0.48F, -0.96F},
      {0.36F, -0.79F},
      {0.22F, -0.59F},
      {0.1F, -0.34F},
      {0.0F, -0.26F}
   };
   private static final int[][] k = new int[][]{
      {-8916782, -7620097, -4023297},
      {-23611, -10012, -2645516},
      {-17554, -29282, -6996},
      {-7873025, -4736257, -3147017}
   };
   private static final int[] b = new int[]{-1, 1};
   private static RenderLayer a;
   private static RenderLayer r;
   private static int B;

   private Sakura() {
   }

   public static void m$0() {
      if (a == null) {
         a = k("luma_wings", BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
         r = k("luma_light", BlendFunction.ADDITIVE);
      }
   }

   private static RenderLayer k(String var0, BlendFunction var1) {
      Identifier var2 = SixtysevenHelper.id("core/luma");
      RenderPipeline var3 = RenderPipelinesMixin.sixtyseven$fxRegister(
         RenderPipeline.builder(RenderPipelinesMixin.sixtyseven$fxMatricesProjection())
            .withLocation(SixtysevenHelper.id("pipeline/" + var0))
            .withVertexShader(var2)
            .withFragmentShader(var2)
            .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
            .withBlend(var1)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build()
      );
      return RenderLayerMixin2.sixtyseven$fxCreate("sixtyseven:" + var0, RenderSetup.builder(var3).build());
   }

   public static int m$2() {
      return B;
   }

   public static void m$1(MatrixStack var0, WorldRenderState var1, OrderedRenderCommandQueue var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      LumaModule var5 = LumaModule.m$25();
      if (a != null
         && var5 != null
         && var5.isEnabled()
         && var4.world != null
         && var4.player != null
         && var4.player.isAlive()
         && !var4.player.isSpectator()
         && !var4.player.isInvisible()
         && !var4.player.isSleeping()) {
         if (var5.m$4() != 0) {
            Vec3d var6 = var1.cameraRenderState.pos;
            if (!(var4.player.getEntityPos().squaredDistanceTo(var6) > 4096.0)) {
               float var7 = var4.getRenderTickCounter().getTickProgress(false);
               float var8 = var5.m$d(var7);
               if (!(var8 < 0.01F)) {
                  float var9 = (float)(var5.m$c(var7) % 6283.185307179586);
                  boolean var10 = var5.m$23();
                  float var11 = var5.size.m$7() * 0.0024F;
                  float var12 = var5.m$m(var7);
                  float var13 = var5.glow.m$7() / 100.0F;
                  boolean var14 = var5.stardust.on();
                  String var16 = var5.palette.get();

                  byte var15 = switch (var16) {
                     case "Sakura" -> 1;
                     case "Sunset" -> 2;
                     case "Glacier" -> 3;
                     default -> 0;
                  };
                  Vector3f var31 = new Vector3f(var4.gameRenderer.getCamera().getHorizontalPlane());
                  Vector3f var32 = var31.cross(new Vector3f(0.0F, 1.0F, 0.0F), new Vector3f());
                  if (var32.lengthSquared() < 1.0E-5F) {
                     var32.set(1.0F, 0.0F, 0.0F);
                  }

                  var32.normalize();
                  Vector3f var18 = new Vector3f(var32).cross(var31).normalize();
                  Vec3d var19 = new Vec3d(var32);
                  Vec3d var20 = new Vec3d(var18);
                  Sakura.PositionData[] var21 = new Sakura.PositionData[var5.m$4()];
                  int var22 = 0;

                  while (var22 < var21.length) {
                     LumaModule.NestedLA var23 = var5.m$p(var22);
                     Vec3d var24 = var23.m$2(var7);
                     int var25 = var5.trails.on() && !var10
                        ? Math.min(var23.m$1() - 1, (int)Math.ceil(var5.trailLength.m$p() * 20.0))
                        : 0;
                     Vec3d[] var26 = new Vec3d[Math.max(0, var25)];

                     for (int var27 = 0; var27 < var26.length; var27++) {
                        var26[var27] = var23.history(var27 + 1).lerp(var23.history(var27), var7).subtract(var6);
                     }

                     int var33 = k[var15][var22 % 3];
                     float var28 = var8 * (float)MathHelper.clamp((var24.distanceTo(var6) - 0.45) / 0.7, 0.0, 1.0);
                     var21[var22] = new Sakura.PositionData(var24.subtract(var6), var26, var33, var28);
                     float var29 = var10
                        ? 0.24F
                        : 0.25F
                           + (0.5F + 0.5F * MathHelper.sin(var9 * (8.0F + var22 % 3 * 0.7F) + var22 * 1.9F)) * 0.9F;
                     float var30 = var11 * (0.85F + var22 % 4 * 0.1F);
                     var0.push();
                     var0.translate(var24.x - var6.x, var24.y - var6.y, var24.z - var6.z);
                     var0.multiply(RotationAxis.POSITIVE_Y.rotation(var23.m$0(var7)));
                     var0.multiply(
                        RotationAxis.POSITIVE_X
                           .rotationDegrees(-18.0F + (var10 ? 0.0F : MathHelper.sin(var9 * 1.3F + var22) * 12.0F))
                     );
                     var0.multiply(
                        RotationAxis.POSITIVE_Z
                           .rotationDegrees(var10 ? 0.0F : MathHelper.sin(var9 * 0.9F + var22 * 2) * 18.0F)
                     );
                     var0.scale(var30, var30, var30);
                     var2.submitCustom(var0, a, (var3, var4x) -> k(var3, var4x, var29, var33, var28));
                     var0.pop();
                     var22++;
                     if (false) {
                        break;
                     }
                  }

                  var2.submitCustom(
                     var0,
                     r,
                     (var8x, var9x) -> {
                        for (int var11x = 0; var11x < var21.length; var11x++) {
                           Sakura.PositionData var12x = var21[var11x];
                           if (!(var12x.alpha < 0.005)) {
                              if (var13 > 0.0F) {
                                 k(
                                    var8x,
                                    var9x,
                                    var12x.position,
                                    var19,
                                    var20,
                                    var11 * (1.9F + var12 * 0.5F),
                                    var12x.color,
                                    var12x.alpha * var13 * 0.24F,
                                    1
                                 );
                                 k(
                                    var8x,
                                    var9x,
                                    var12x.position,
                                    var19,
                                    var20,
                                    var11 * 0.21F,
                                    k(var12x.color, -1, 0.65F),
                                    var12x.alpha * var13 * 0.8F,
                                    4
                                 );
                              }

                              k(var8x, var9x, var12x, var19, var11);
                              if (var14 && var12x.trail.length > 6) {
                                 int var13x = 5 + var11x % 3;

                                 while (var13x < var12x.trail.length) {
                                    float var14x = 1.0F - (float)var13x / var12x.trail.length;
                                    float var15x = 0.45F
                                       + 0.55F
                                          * MathHelper.sin(var9 * 2.5F + var11x * 2 + var13x)
                                          * MathHelper.sin(var9 * 2.5F + var11x * 2 + var13x);
                                    Vec3d var16x = var12x.trail[var13x]
                                       .add(
                                          Math.sin(var11x * 5 + var13x) * 0.06,
                                          var13x * 0.004,
                                          Math.cos(var11x + var13x * 3) * 0.06
                                       );
                                    k(
                                       var8x,
                                       var9x,
                                       var16x,
                                       var19,
                                       var20,
                                       0.035F * var15x,
                                       var12x.color,
                                       var12x.alpha * var14x * var15x * 0.7F,
                                       4
                                    );
                                    var13x += 7;
                                    if (false) {
                                       break;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  );
                  B++;
               }
            }
         }
      }
   }

   private static void k(Entry var0, VertexConsumer var1, float var2, int var3, float var4) {
      for (int var9 : b) {
         k(var0, var1, O, 0.4F, 0.38F, var9, var2, var3, var4);
         k(var0, var1, X, 0.32F, -0.42F, var9, var2 * 0.82F, k(var3, -1713153, 0.22F), var4);
         if (false) {
            break;
         }
      }

      int var16 = k(var3, -2852, 0.8F);
      int var17 = 0;

      while (var17 < 8) {
         double var19 = var17 * Math.PI / 4.0;
         double var10 = (var17 + 1) * Math.PI / 4.0;
         float var12 = (float)Math.cos(var19);
         float var13 = (float)Math.sin(var19);
         float var14 = (float)Math.cos(var10);
         float var15 = (float)Math.sin(var10);
         k(var0, var1, var12 * 0.028F, var13 * 0.028F, -0.37F, 0.0F, 0.0F, var16, var4, 2, 0.0F, var12, var13, 0.0F);
         k(var0, var1, var14 * 0.028F, var15 * 0.028F, -0.37F, 0.0F, 0.0F, var16, var4, 2, 0.0F, var14, var15, 0.0F);
         k(var0, var1, var14 * 0.045F, var15 * 0.045F, 0.3F, 0.0F, 0.0F, var16, var4, 2, 0.0F, var14, var15, 0.0F);
         k(var0, var1, var12 * 0.045F, var13 * 0.045F, 0.3F, 0.0F, 0.0F, var16, var4, 2, 0.0F, var12, var13, 0.0F);
         var17++;
         if (false) {
            break;
         }
      }

      for (int var22 : b) {
         k(var0, var1, var22 * 0.025F, 0.01F, 0.24F, 0.0F, 0.0F, var16, var4, 2, 0.0F, 0.0F, 1.0F, 0.0F);
         k(var0, var1, var22 * 0.014F, 0.01F, 0.24F, 0.0F, 0.0F, var16, var4, 2, 0.0F, 0.0F, 1.0F, 0.0F);
         k(var0, var1, var22 * 0.125F, 0.035F, 0.53F, 0.0F, 0.0F, var16, var4, 2, 0.0F, 0.0F, 1.0F, 0.0F);
         k(var0, var1, var22 * 0.139F, 0.035F, 0.53F, 0.0F, 0.0F, var16, var4, 2, 0.0F, 0.0F, 1.0F, 0.0F);
         if (false) {
            break;
         }
      }
   }

   private static void k(
      Entry var0,
      VertexConsumer var1,
      float[][] var2,
      float var3,
      float var4,
      int var5,
      float var6,
      int var7,
      float var8
   ) {
      float var10 = MathHelper.cos(var6);
      float var11 = MathHelper.sin(var6);
      int var12 = k(var7, -1, 0.65F);
      int var13 = 0;

      while (var13 < var2.length) {
         float[] var14 = var2[var13];
         float[] var15 = var2[(var13 + 1) % var2.length];
         k(var0, var1, var3, var4, var5, var10, var11, var12, var8, 0.0F);
         k(var0, var1, var14[0], var14[1], var5, var10, var11, var7, var8, 1.0F);
         k(var0, var1, var15[0], var15[1], var5, var10, var11, var7, var8, 1.0F);
         k(var0, var1, var3, var4, var5, var10, var11, var12, var8, 0.0F);
         var13++;
         if (false) {
            break;
         }
      }
   }

   private static void k(
      Entry var0,
      VertexConsumer var1,
      float var2,
      float var3,
      int var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9
   ) {
      k(var0, var1, var4 * var2 * var5, var2 * var6, var3, var2, var3, var7, var8, 0, var9, -var4 * var6, var5, 0.0F);
   }

   private static void k(Entry var0, VertexConsumer var1, Sakura.PositionData var2, Vec3d var3, float var4) {
      Vec3d[] var6 = var2.trail;

      for (int var7 = 0; var7 + 1 < var6.length; var7++) {
         Vec3d var8 = var6[var7];
         Vec3d var9 = var6[var7 + 1];
         Vec3d var10 = var9.subtract(var8);
         if (!(var10.lengthSquared() < 1.0E-7) && !(var10.lengthSquared() > 16.0)) {
            Vec3d var11 = var10.crossProduct(var8.add(var9).multiply(0.5));
            var11 = var11.lengthSquared() < 1.0E-10 ? var3 : var11.normalize();
            float var12 = 1.0F - (float)var7 / var6.length;
            float var13 = 1.0F - (float)(var7 + 1) / var6.length;
            Vec3d var14 = var11.multiply(var4 * 0.055 * var12);
            Vec3d var15 = var11.multiply(var4 * 0.055 * var13);
            float var16 = var2.alpha * 0.65F;
            k(var0, var1, var8.add(var14), 0.0F, 0.0F, var2.color, var16 * var12 * var12, 3);
            k(var0, var1, var8.subtract(var14), 1.0F, 0.0F, var2.color, var16 * var12 * var12, 3);
            k(var0, var1, var9.subtract(var15), 1.0F, 1.0F, var2.color, var16 * var13 * var13, 3);
            k(var0, var1, var9.add(var15), 0.0F, 1.0F, var2.color, var16 * var13 * var13, 3);
         }
      }
   }

   private static void k(
      Entry var0, VertexConsumer var1, Vec3d var2, Vec3d var3, Vec3d var4, float var5, int var6, float var7, int var8
   ) {
      Vec3d var9 = var3.multiply(var5);
      Vec3d var10 = var4.multiply(var5);
      k(var0, var1, var2.subtract(var9).subtract(var10), 0.0F, 0.0F, var6, var7, var8);
      k(var0, var1, var2.add(var9).subtract(var10), 1.0F, 0.0F, var6, var7, var8);
      k(var0, var1, var2.add(var9).add(var10), 1.0F, 1.0F, var6, var7, var8);
      k(var0, var1, var2.subtract(var9).add(var10), 0.0F, 1.0F, var6, var7, var8);
   }

   private static void k(
      Entry var0, VertexConsumer var1, Vec3d var2, float var3, float var4, int var5, float var6, int var7
   ) {
      k(var0, var1, (float)var2.x, (float)var2.y, (float)var2.z, var3, var4, var5, var6, var7, 0.0F, 0.0F, 1.0F, 0.0F);
   }

   private static void k(
      Entry var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      int var14 = Math.clamp((long)Math.round(var8 * 255.0F), 0, 255) << 24 | var7 & 16777215;
      var1.vertex(var0, var2, var3, var4)
         .color(var14)
         .texture(var5, var6)
         .overlay(var9, 0)
         .light(Math.round(var10 * 4096.0F), 0)
         .normal(var0, var11, var12, var13);
   }

   private static int k(int var0, int var1, float var2) {
      LumaContract var3 = LumaModule.m$25().m$1s();
      return var3 == null ? var0 : var3.mix(var0, var1, var2);
   }

   private record PositionData(Vec3d position, Vec3d[] trail, int color, float alpha) {
   }
}
