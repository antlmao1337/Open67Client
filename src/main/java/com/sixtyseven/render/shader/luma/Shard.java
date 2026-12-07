package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.CrystalPulseContract;
import com.sixtyseven.mixin.RenderLayerMixin2;
import com.sixtyseven.mixin.RenderPipelinesMixin;
import com.sixtyseven.module.impl.CrystalPulseModule;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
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
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Shard {
   private static final double O = Math.PI * 2;
   private static final Vec3d l = new Vec3d(1.0, 0.0, 0.0);
   private static final Vec3d X = new Vec3d(0.0, 0.0, 1.0);
   private static final int[][] B = new int[][]{
      {7798752, 10923519}, {12355839, 15839487}, {7588607, 14352383}, {16747711, 16765925}, {16756325, 16740747}
   };
   private static RenderLayer k;
   private static RenderLayer a;
   private static int b;

   private Shard() {
   }

   public static void m$0() {
      if (k == null) {
         k = k("crystal_pulse", false);
         a = k("crystal_glints", true);
      }
   }

   private static RenderLayer k(String var0, boolean var1) {
      Identifier var2 = SixtysevenHelper.id("core/crystal_pulse");
      Builder var3 = RenderPipeline.builder(RenderPipelinesMixin.sixtyseven$fxMatricesProjection())
         .withLocation(SixtysevenHelper.id("pipeline/" + var0))
         .withVertexShader(var2)
         .withFragmentShader(var2)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
      if (var1) {
         var3.withShaderDefine("SHARD");
      }

      return RenderLayerMixin2.sixtyseven$fxCreate(
         "sixtyseven:" + var0, RenderSetup.builder(RenderPipelinesMixin.sixtyseven$fxRegister(var3.build())).build()
      );
   }

   public static int m$2() {
      return b;
   }

   public static void m$1(MatrixStack var0, WorldRenderState var1, OrderedRenderCommandQueue var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      CrystalPulseModule var5 = CrystalPulseModule.m$25();
      if (k != null && var5 != null && var5.isEnabled() && var4.player != null && var4.world != null) {
         if (var5.m$30(var4.world) && !var4.player.isSpectator()) {
            float var6 = var4.getRenderTickCounter().getTickProgress(false);
            var var7 = var5.m$2o(var6);
            var var8 = var5.impacts.on() ? var5.m$53() : List.of();
            if (!var7.isEmpty() || !var8.isEmpty()) {
               Vec3d var9 = var1.cameraRenderState.pos;
               Quaternionf var10 = var4.gameRenderer.getCamera().getRotation();
               Vec3d var11 = new Vec3d(new Vector3f(1.0F, 0.0F, 0.0F).rotate(var10));
               Vec3d var12 = new Vec3d(new Vector3f(0.0F, 1.0F, 0.0F).rotate(var10));
               int[][] var10000 = B;
               String var14 = var5.palette.get();

               int[] var13 = var10000[switch (var14) {
                  case "Amethyst" -> 1;
                  case "Glacier" -> 2;
                  case "Rose" -> 3;
                  case "Ember" -> 4;
                  default -> 0;
               }];
               double var43 = var5.m$c(var6);
               double var16 = var5.m$1t(var6);
               double var18 = var5.size.m$p() / 100.0;
               float var20 = var5.intensity.m$7() / 100.0F;
               int var21 = var5.focus.on() && var4.crosshairTarget instanceof EntityHitResult var22
                  ? var22.getEntity().getId()
                  : -1;
               Shard.NestedLA var44 = new Shard.NestedLA(4096);
               Shard.NestedLA var45 = new Shard.NestedLA(512);

               for (CrystalPulseModule.PositionData var25 : var7) {
                  float var26 = var20 * (float)var25.arrival() * k(var25.position(), var9, var5.range.m$p());
                  if (!(var26 < 0.005F)) {
                     boolean var27 = var25.id() == var21;
                     var26 *= var27 ? 1.0F : 0.9F;
                     Vec3d var28 = var25.position().add(0.0, 0.045, 0.0).subtract(var9);
                     double var29 = var43 * 0.38 + Math.floorMod(var25.id(), 37) * 0.17;
                     double var31 = 0.78 * var18;
                     k(var44, var28, l, X, var31, 0.085 * var18, 0.0, Math.PI * 2, var13, var29, var26, false);
                     if (!var5.style.is("Minimal")) {
                        int var33 = 0;

                        while (var33 < 4) {
                           double var34 = var29 * 0.5 + var33 * (Math.PI * 2) / 4.0;
                           k(
                              var44,
                              var28.add(0.0, 0.012, 0.0),
                              l,
                              X,
                              var31 * 1.24,
                              0.052 * var18,
                              var34,
                              var34 + 0.72,
                              var13,
                              var29 + 0.7,
                              var26 * 0.62F,
                              true
                           );
                           var33++;
                           if (false) {
                              break;
                           }
                        }

                        if (var27) {
                           var33 = 0;

                           while (var33 < 4) {
                              double var55 = (Math.PI / 4) + var33 * (Math.PI * 2) / 4.0;
                              k(
                                 var45,
                                 var28.add(Math.cos(var55) * var31 * 1.25, 0.065, Math.sin(var55) * var31 * 1.25),
                                 var11,
                                 var12,
                                 0.085 * var18,
                                 k(var13, var55, var26 * 0.85F)
                              );
                              var33++;
                              if (false) {
                                 break;
                              }
                           }
                        }

                        if (var5.style.is("Orbit")) {
                           Vec3d var53 = var28.add(0.0, 1.05, 0.0);
                           Vec3d var56 = new Vec3d(0.0, 0.52, 0.854166);
                           double var35 = -var43 * 0.65 + var29;
                           k(
                              var44,
                              var53,
                              l,
                              var56,
                              0.99 * var18,
                              0.055 * var18,
                              var35,
                              var35 + 5.340707511102648,
                              var13,
                              var29,
                              var26 * 0.55F,
                              true
                           );
                           Vec3d var37 = var53.add(l.multiply(Math.cos(var35 + 5.340707511102648) * 0.99 * var18))
                              .add(var56.multiply(Math.sin(var35 + 5.340707511102648) * 0.99 * var18));
                           k(var45, var37, var11, var12, 0.1 * var18, k(var13, var29, var26));
                        }
                     }
                  }
               }

               Iterator var46 = var8.iterator();

               label122:
               while (true) {
                  if (var46.hasNext()) {
                     CrystalPulseModule.PositionData2 var47 = (CrystalPulseModule.PositionData2)var46.next();
                     double var49 = Math.clamp((var16 - var47.born()) / var47.duration(), 0.0, 1.0);
                     if (false) {
                        break;
                     }

                     if (var49 >= 1.0) {
                        continue;
                     }

                     float var50 = var20 * k(var47.position(), var9, var5.range.m$p());
                     Vec3d var51 = var47.position().subtract(var9);
                     double var30 = AnimationHelper3.m$2() ? 0.35 : 1.0 - Math.pow(1.0 - var49, 3.0);
                     float var32 = (float)Math.pow(1.0 - var49, 1.7) * var50;
                     double var54 = 0.45 + var30 * var5.spread.m$p();
                     k(var44, var51, l, X, var54, 0.13, 0.0, Math.PI * 2, var13, var47.seed() * 0.1, var32, false);
                     k(
                        var44,
                        var51.add(0.0, 0.028, 0.0),
                        l,
                        X,
                        var54 * 0.77,
                        0.055,
                        0.0,
                        Math.PI * 2,
                        var13,
                        var47.seed() * 0.1 + 1.8,
                        var32 * 0.6F,
                        false
                     );
                     if (!var5.shards.on() || AnimationHelper3.m$2()) {
                        continue;
                     }

                     int var57 = 0;

                     while (true) {
                        if (var57 >= 8) {
                           continue label122;
                        }

                        double var36 = var57 * (Math.PI * 2) / 8.0 + var47.seed() * 0.71;
                        double var38 = 0.3 + var30 * var5.spread.m$p() * (0.52 + var57 % 3 * 0.12);
                        double var40 = 0.16 + Math.sin(var49 * Math.PI) * (0.38 + var57 % 3 * 0.16);
                        Vec3d var42 = var51.add(Math.cos(var36) * var38, var40, Math.sin(var36) * var38);
                        k(
                           var45,
                           var42,
                           var11,
                           var12,
                           (0.075 + var57 % 2 * 0.025) * (1.0 - var49 * 0.6),
                           k(var13, var36, var32 * 0.8F)
                        );
                        var57++;
                        if (false) {
                           continue label122;
                        }
                     }
                  }

                  if (var44.k > 0) {
                     var2.submitCustom(var0, k, var44::m$0);
                  }
                  break;
               }

               if (var45.k > 0) {
                  var2.submitCustom(var0, a, var45::m$0);
               }

               if (var44.k > 0 || var45.k > 0) {
                  b++;
               }
            }
         }
      }
   }

   private static float k(Vec3d var0, Vec3d var1, double var2) {
      double var4 = var0.distanceTo(var1);
      return (float)(Math.clamp((var2 - var4) / 3.0, 0.0, 1.0) * Math.clamp((var4 - 0.35) / 1.4, 0.0, 1.0));
   }

   private static void k(
      Shard.NestedLA var0,
      Vec3d var1,
      Vec3d var2,
      Vec3d var3,
      double var4,
      double var6,
      double var8,
      double var10,
      int[] var12,
      double var13,
      float var15,
      boolean var16
   ) {
      int var18 = Math.max(8, (int)Math.ceil((var10 - var8) / (Math.PI * 2) * 80.0));
      Vec3d var19 = null;
      Vec3d var20 = null;
      int var21 = 0;
      int var22 = 0;

      while (var22 <= var18) {
         double var23 = (double)var22 / var18;
         double var25 = var8 + (var10 - var8) * var23;
         Vec3d var27 = var2.multiply(Math.cos(var25)).add(var3.multiply(Math.sin(var25)));
         Vec3d var28 = var1.add(var27.multiply(var4 - var6));
         Vec3d var29 = var1.add(var27.multiply(var4 + var6));
         float var30 = var16 ? (float)Math.pow(Math.sin(var23 * Math.PI), 0.45) : 1.0F;
         int var31 = k(var12, var25 + var13, var15 * var30);
         if (var22 > 0) {
            var0.m$1(var19, var20, var29, var28, var21, var31);
         }

         var19 = var28;
         var20 = var29;
         var21 = var31;
         var22++;
         if (false) {
            break;
         }
      }
   }

   private static int k(int[] var0, double var1, float var3) {
      CrystalPulseContract var4 = CrystalPulseModule.m$25().m$1s();
      return var4 == null ? 0 : var4.tint(var0, var1, var3);
   }

   private static void k(Shard.NestedLA var0, Vec3d var1, Vec3d var2, Vec3d var3, double var4, int var6) {
      Vec3d var7 = var2.multiply(var4);
      Vec3d var8 = var3.multiply(var4 * 1.35);
      var0.m$1(
         var1.subtract(var7).subtract(var8),
         var1.subtract(var7).add(var8),
         var1.add(var7).add(var8),
         var1.add(var7).subtract(var8),
         var6,
         var6
      );
   }

   private static final class NestedLA {
      private float[] X;
      private int[] b;
      private int k;

      NestedLA(int var1) {
         this.X = new float[var1 * 5];
         this.b = new int[var1];
      }

      void m$1(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, int var5, int var6) {
         this.k(var1, 0.0F, 0.0F, var5);
         this.k(var2, 0.0F, 1.0F, var5);
         this.k(var3, 1.0F, 1.0F, var6);
         this.k(var4, 1.0F, 0.0F, var6);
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
