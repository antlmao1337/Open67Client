package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.AuroraContract;
import com.sixtyseven.mixin.RenderLayerMixin2;
import com.sixtyseven.mixin.RenderPipelinesMixin;
import com.sixtyseven.module.impl.AuroraModule;
import java.util.Arrays;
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
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Bloom {
   private static final int O = 80;
   private static final double l = Math.PI * 2;
   private static final int[][] X = new int[][]{
      {5701578, 4377855, 11434495, 16295404},
      {16747208, 13867263, 9427967, 16769266},
      {16765820, 16749678, 16737439, 12944383},
      {14613247, 7858687, 6527743, 11058431},
      {16039167, 12417023, 7892223, 9033215}
   };
   private static RenderLayer B;
   private static RenderLayer k;
   private static RenderLayer a;
   private static int b;

   private Bloom() {
   }

   public static void m$0() {
      if (B == null) {
         B = k("aurora_silk", null, false);
         k = k("aurora_bloom", "BLOOM", true);
         a = k("aurora_stardust", "STARDUST", true);
      }
   }

   private static RenderLayer k(String var0, String var1, boolean var2) {
      Identifier var3 = SixtysevenHelper.id("core/aurora");
      Builder var4 = RenderPipeline.builder(RenderPipelinesMixin.sixtyseven$fxMatricesProjection())
         .withLocation(SixtysevenHelper.id("pipeline/" + var0))
         .withVertexShader(var3)
         .withFragmentShader(var3)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withBlend(var2 ? BlendFunction.ADDITIVE : BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
      if (var1 != null) {
         var4.withShaderDefine(var1);
      }

      net.minecraft.client.render.RenderSetup.Builder var5 = RenderSetup.builder(
         RenderPipelinesMixin.sixtyseven$fxRegister(var4.build())
      );
      if (!var2) {
         var5.translucent();
      }

      return RenderLayerMixin2.sixtyseven$fxCreate("sixtyseven:" + var0, var5.build());
   }

   public static int m$2() {
      return b;
   }

   public static void m$1(MatrixStack var0, WorldRenderState var1, OrderedRenderCommandQueue var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      AuroraModule var5 = AuroraModule.m$25();
      if (B != null && var5 != null && var5.isEnabled()) {
         if (var5.m$w(var4) && (!var4.options.getPerspective().isFirstPerson() || var5.firstPerson.on())) {
            float var6 = var4.getRenderTickCounter().getTickProgress(false);
            Vec3d var7 = var5.origin(0.0, var6);
            Vec3d var8 = var1.cameraRenderState.pos;
            if (var7 != null && !(var7.squaredDistanceTo(var8) > 4096.0)) {
               float var9 = var5.m$d(var6);
               if (!(var9 < 0.005F)) {
                  double var10 = var5.m$c(var6);
                  float var12 = var5.brightness.m$7() / 100.0F * var9;
                  if (var4.options.getPerspective().isFirstPerson()) {
                     var12 *= 0.68F;
                  }

                  int[][] var10000 = X;
                  String var14 = var5.palette.get();

                  int[] var13 = var10000[switch (var14) {
                     case "Candy" -> 1;
                     case "Sunset" -> 2;
                     case "Glacier" -> 3;
                     case "Amethyst" -> 4;
                     default -> 0;
                  }];
                  Quaternionf var41 = var4.gameRenderer.getCamera().getRotation();
                  Vec3d var42 = new Vec3d(new Vector3f(1.0F, 0.0F, 0.0F).rotate(var41));
                  Vec3d var16 = new Vec3d(new Vector3f(0.0F, 1.0F, 0.0F).rotate(var41));
                  Bloom.NestedLB var17 = new Bloom.NestedLB(4096);
                  Bloom.NestedLB var18 = new Bloom.NestedLB(4096);
                  Bloom.NestedLB var19 = new Bloom.NestedLB(1024);
                  float var20 = var5.activity(var6);
                  int var21 = var5.ribbons.m$d();

                  for (int var22 = 0; var22 < var21; var22++) {
                     Vec3d[] var23 = new Vec3d[81];
                     float[] var24 = new float[var23.length];
                     int[] var25 = new int[var23.length];
                     int var26 = 0;

                     while (var26 <= 80) {
                        double var27 = var26 / 80.0;
                        double var29 = var27 * var5.length.m$p();
                        double var31 = (var10 - var29 * Math.max(0.45, var5.speed.m$p() / 100.0)) * 1.9
                           + var22 * (Math.PI * 2) / var21;
                        double var33 = var5.radius.m$p() * (1.0 + var20 * 0.14);
                        String var37 = var5.shape.get();
                        double var35;
                        switch (var37) {
                           case "Halo":
                              var33 *= 1.0 + 0.07 * Math.sin(var31 * 2.0 + var22);
                              var35 = 2.05 + 0.15 * Math.sin(var31 * 2.0 + var22);
                              break;
                           case "Helix":
                              var33 *= 0.86 + 0.12 * Math.sin(var31);
                              var35 = 0.3 + (1.0 - var27) * 1.9 + 0.13 * Math.sin(var31 * 2.0);
                              break;
                           default:
                              var33 *= 1.0 + 0.12 * Math.sin(var31 * 1.6 + var22 * 1.7);
                              var35 = 1.12
                                 + 0.65 * Math.sin(var31 + var22 * 1.4)
                                 + 0.16 * Math.sin(var31 * 2.3 + var22);
                        }

                        Vec3d var52 = var5.m$23() ? var7 : var5.origin(var29, var6);
                        var23[var26] = var52.add(Math.cos(var31) * var33, var35, Math.sin(var31) * var33)
                           .subtract(var8);
                        double var53 = Math.pow(Math.sin(Math.PI * (0.04 + var27 * 0.96)), 0.65);
                        var24[var26] = (float)(0.24 * var5.width.m$p() / 100.0 * var53 * (1.0 + var20 * 0.25));
                        float var40 = (float)Math.pow(1.0 - var27, 0.65);
                        var25[var26] = k(
                           var13, (double)var22 / var21 * 0.7 + var27 * 0.55 + var10 * 0.035, var12 * var40
                        );
                        var26++;
                        if (false) {
                           break;
                        }
                     }

                     k(var17, var18, var23, var24, var25, var10, var42);
                     k(var19, var23[0], var42, var16, 0.11F, var25[0]);
                     if (var5.sparkles.on()) {
                        var26 = 0;

                        while (var26 < 14) {
                           double var47 = k(var26 * 0.61803398875 + var10 * 0.095 + var22 * 0.23);
                           int var48 = Math.min(79, (int)(var47 * 80.0));
                           Vec3d var30 = var23[var48].lerp(var23[var48 + 1], var47 * 80.0 - var48);
                           double var50 = var10 * 0.8 + var26 * 2.4 + var22 * 1.3;
                           var30 = var30.add(
                              Math.sin(var50) * (0.12 + var47 * 0.25),
                              Math.sin(var50 * 1.3) * 0.17 + var47 * 0.28,
                              Math.cos(var50 * 0.7) * 0.18
                           );
                           float var51 = (float)(0.45 + 0.55 * Math.pow(Math.sin(var10 * 1.6 + var26 * 1.7), 2.0));
                           k(
                              var19,
                              var30,
                              var42,
                              var16,
                              0.045F + 0.045F * var51,
                              k(
                                 var13,
                                 (double)var22 / var21 + var47 * 0.4,
                                 var12 * (float)Math.sin(Math.PI * var47) * var51
                              )
                           );
                           var26++;
                           if (false) {
                              break;
                           }
                        }
                     }
                  }

                  if (var5.jumpBloom.on() && !var5.m$23()) {
                     for (AuroraModule.PositionData var44 : var5.m$n()) {
                        double var45 = Math.clamp((var5.m$1t(var6) - var44.born()) / 1.35, 0.0, 1.0);
                        if (false) {
                           return;
                        }

                        k(var17, var18, var19, var44.position().subtract(var8), var45, var13, var12, var42, var16);
                     }
                  }

                  var2.submitCustom(var0, k, var18::m$0);
                  var2.submitCustom(var0, B, var17::m$0);
                  var2.submitCustom(var0, a, var19::m$0);
                  b++;
               }
            }
         }
      }
   }

   private static void k(
      Bloom.NestedLB var0, Bloom.NestedLB var1, Vec3d[] var2, float[] var3, int[] var4, double var5, Vec3d var7
   ) {
      Vec3d var9 = null;
      Vec3d var10 = null;
      Vec3d var11 = null;
      Vec3d var12 = null;
      Vec3d var13 = null;
      int var14 = 0;

      while (var14 < var2.length) {
         Vec3d var15 = var2[Math.min(var14 + 1, var2.length - 1)].subtract(var2[Math.max(0, var14 - 1)]);
         Vec3d var16 = var15.normalize().crossProduct(var2[var14].normalize().multiply(-1.0));
         double var17 = var16.length();
         var16 = var16.lengthSquared() < 1.0E-9 ? var7 : var16.normalize();
         if (var9 != null && var16.dotProduct(var9) < 0.0) {
            var16 = var16.multiply(-1.0);
         }

         if (var9 != null) {
            var16 = var9.lerp(var16, 0.45).normalize();
         }

         Vec3d var19 = var16.multiply(var3[var14] * Math.min(1.0, var17 * 2.0));
         Vec3d var20 = var2[var14].subtract(var19);
         Vec3d var21 = var2[var14].add(var19);
         Vec3d var22 = var19.multiply(2.9);
         Vec3d var23 = var2[var14].subtract(var22);
         Vec3d var24 = var2[var14].add(var22);
         if (var14 > 0) {
            float var25 = (var14 - 1.0F) / 80.0F + (float)(var5 % 100.0) * 0.1F;
            float var26 = var14 / 80.0F + (float)(var5 % 100.0) * 0.1F;
            var0.m$1(var10, var11, var21, var20, var25, var26, var4[var14 - 1], var4[var14]);
            var1.m$1(var12, var13, var24, var23, var25, var26, var4[var14 - 1], var4[var14]);
         }

         var9 = var16;
         var10 = var20;
         var11 = var21;
         var12 = var23;
         var13 = var24;
         var14++;
         if (false) {
            break;
         }
      }
   }

   private static void k(
      Bloom.NestedLB var0,
      Bloom.NestedLB var1,
      Bloom.NestedLB var2,
      Vec3d var3,
      double var4,
      int[] var6,
      float var7,
      Vec3d var8,
      Vec3d var9
   ) {
      float var11 = (float)(Math.sin(Math.PI * Math.pow(var4, 0.55)) * (1.0 - var4)) * var7;
      boolean var10 = false;
      double var12 = 1.0 - Math.pow(1.0 - var4, 3.0);
      int var14 = 0;

      while (true) {
         if (var14 < 2) {
            Vec3d[] var15 = new Vec3d[81];
            float[] var16 = new float[var15.length];
            int[] var17 = new int[var15.length];
            if (var10) {
               break;
            }

            int var18 = 0;

            label45: {
               while (var18 <= 80) {
                  double var19 = (Math.PI * 2) * var18 / 80.0;
                  if (var10) {
                     break label45;
                  }

                  double var21 = (0.35 + var12 * (var14 == 0 ? 2.1 : 1.55))
                     * (1.0 + 0.065 * Math.cos(var19 * 8.0 + var4 * 2.0));
                  var15[var18] = var3.add(
                     Math.cos(var19) * var21, var14 * 0.08 + Math.sin(var19 * 8.0) * 0.012, Math.sin(var19) * var21
                  );
                  var16[var18] = 0.035F + (float)var4 * 0.018F;
                  var17[var18] = k(var6, var18 / 80.0 + var14 * 0.2, var11 * (var14 == 0 ? 1.0F : 0.6F));
                  var18++;
                  if (var10) {
                     break;
                  }
               }

               k(var0, var1, var15, var16, var17, var4, var8);
               var14++;
            }

            if (!var10) {
               continue;
            }
         }

         var14 = 0;
         break;
      }

      while (var14 < 16) {
         double var23 = var14 * (Math.PI * 2) / 16.0 + 0.15;
         double var24 = 0.4 + var12 * 1.8;
         Vec3d var25 = var3.add(
            Math.cos(var23) * var24, Math.sin(Math.PI * var4) * (0.4 + var14 % 3 * 0.12), Math.sin(var23) * var24
         );
         k(var2, var25, var8, var9, 0.065F, k(var6, var14 / 16.0, var11));
         var14++;
         if (var10) {
            break;
         }
      }
   }

   private static void k(Bloom.NestedLB var0, Vec3d var1, Vec3d var2, Vec3d var3, float var4, int var5) {
      Vec3d var6 = var2.multiply(var4);
      Vec3d var7 = var3.multiply(var4);
      var0.m$1(
         var1.subtract(var6).subtract(var7),
         var1.subtract(var6).add(var7),
         var1.add(var6).add(var7),
         var1.add(var6).subtract(var7),
         0.0F,
         1.0F,
         var5,
         var5
      );
   }

   private static int k(int[] var0, double var1, float var3) {
      AuroraContract var4 = AuroraModule.m$25().m$1s();
      return var4 == null ? 0 : var4.tint(var0, var1, var3);
   }

   private static double k(double var0) {
      return var0 - Math.floor(var0);
   }

   private static final class NestedLB {
      private float[] X;
      private int[] b;
      private int k;

      NestedLB(int var1) {
         this.X = new float[var1 * 5];
         this.b = new int[var1];
      }

      void m$1(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, float var5, float var6, int var7, int var8) {
         this.k(var1, var5, 0.0F, var7);
         this.k(var2, var5, 1.0F, var7);
         this.k(var3, var6, 1.0F, var8);
         this.k(var4, var6, 0.0F, var8);
      }

      private void k(Vec3d var1, float var2, float var3, int var4) {
         if (this.k == this.b.length) {
            this.b = Arrays.copyOf(this.b, this.b.length * 2);
            this.X = Arrays.copyOf(this.X, this.X.length * 2);
         }

         int var5 = this.k * 5;
         this.X[var5] = (float)var1.x;
         this.X[var5 + 1] = (float)var1.y;
         this.X[var5 + 2] = (float)var1.z;
         this.X[var5 + 3] = var2;
         this.X[var5 + 4] = var3;
         this.b[this.k++] = var4;
      }

      void m$0(Entry var1, VertexConsumer var2) {
         int var4 = 0;

         while (var4 < this.k) {
            int var5 = var4 * 5;
            var2.vertex(var1, this.X[var5], this.X[var5 + 1], this.X[var5 + 2])
               .texture(this.X[var5 + 3], this.X[var5 + 4])
               .color(this.b[var4]);
            var4++;
            if (false) {
               break;
            }
         }
      }
   }
}
