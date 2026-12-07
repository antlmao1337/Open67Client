package com.sixtyseven.render.shader.outline;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.impl.BlockOutlineModule;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.ui.UiHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public final class Pulse {
   private static final double O = Math.PI * 2;
   private static final Vec3d l = new Vec3d(1.0, 0.0, 0.0);
   private static final Vec3d X = new Vec3d(0.0, 1.0, 0.0);
   private static final Vec3d B = new Vec3d(0.0, 0.0, 1.0);
   private static final double[] k = new double[]{0.72, 0.96, 1.0, 0.84, 0.57, 0.43, 0.5, 0.63};
   private static RenderLayer a;
   private static RenderLayer b;

   private Pulse() {
   }

   private static void k() {
      if (a == null) {
         a = k("block_selector_material", false);
         b = k("block_selector_light", true);
      }
   }

   private static RenderLayer k(String var0, boolean var1) {
      RenderPipeline var2 = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
         .withLocation(SixtysevenHelper.id("pipeline/" + var0))
         .withBlend(var1 ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
      Builder var3 = RenderSetup.builder(RenderPipelines.register(var2));
      if (!var1) {
         var3.translucent();
      }

      return RenderLayer.of("sixtyseven:" + var0, var3.build());
   }

   public static void render(Immediate var0, MatrixStack var1, WorldRenderState var2, BlockOutlineModule var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var3 != null) {
         if (var3.isEnabled() && var4.world != null && var4.player != null && !var4.options.hudHidden) {
            BlockHitResult var5 = var4.crosshairTarget instanceof BlockHitResult var6 && var6.getType() == Type.BLOCK
               ? var6
               : null;
            var3.selector
               .m$2(
                  var4.currentScreen == null ? var2.outlineRenderState : null,
                  var5,
                  var4.world,
                  System.nanoTime(),
                  var3
               );
            if (var3.selector.m$0() != null || var3.selector.m$1() != null) {
               k();
               Vec3d var8 = var2.cameraRenderState.pos;
               k(var0, var1, var8, var3, a, false);
               if (var3.glow.m$p() > 0.0) {
                  k(var0, var1, var8, var3, b, true);
               }
            }
         } else {
            var3.selector.clear();
         }
      }
   }

   private static void k(
      Immediate var0, MatrixStack var1, Vec3d var2, BlockOutlineModule var3, RenderLayer var4, boolean var5
   ) {
      VertexConsumer var6 = var0.getBuffer(var4);
      k(var6, var1, var2, var3, var3.selector.m$1(), var5);
      k(var6, var1, var2, var3, var3.selector.m$0(), var5);
      var0.draw(var4);
   }

   private static void k(
      VertexConsumer var0, MatrixStack var1, Vec3d var2, BlockOutlineModule var3, Static.NestedLC var4, boolean var5
   ) {
      if (var4 != null && !(var4.m$4() <= 0.001)) {
         double var6 = var3.selector.time();
         double var8 = var4.m$1();
         double var10 = var3.animation.is("Pulse") ? Math.sin(var6 * 2.7) : 0.0;
         double var12 = var3.scale.m$p() / 100.0;
         double var14 = var3.spacing.m$p() / 100.0 + (1.0 - var8) * 0.14 + var10 * 0.009;
         float var16 = (float)(var8 * var3.opacity.m$p() / 100.0 * (0.96 + var10 * 0.04));
         if (var5) {
            var16 *= var3.glow.m$7() / 100.0F;
         }

         var1.push();

         try {
            var1.translate(var4.pos.getX() - var2.x, var4.pos.getY() - var2.y, var4.pos.getZ() - var2.z);
            Pulse.OutData var17 = new Pulse.OutData(
               var0, var1.peek(), var5, var16, var2.subtract(var4.pos.getX(), var4.pos.getY(), var4.pos.getZ())
            );
            Box var18 = var4.m$0();
            double var19 = var3.thickness.m$p() * 0.0075 * var12;
            int var21 = k(var3, var6, 0.0);
            int var22 = k(var3, var6, 1.0);
            k(var17, var18, var14, var19, var12, var8, var6, var3.style.get(), var21, var22);
            if (var3.orbitRings.on() && !var3.style.is("Focus")) {
               k(var17, var18, var14, var19, var12, var6, var3, var21, var22);
            }

            if (var3.faceMarker.on()) {
               k(var17, var4, var14, var19, var12, var8, var6, var3, var21, var22);
            }
         } finally {
            var1.pop();
         }
      }
   }

   private static int k(BlockOutlineModule var0, double var1, double var3) {
      if (var0.rainbow.on()) {
         return RenderHelper.m$4((float)((var1 * 30.0 + var3 * 120.0) % 360.0), 0.62F, 1.0F, 255);
      } else {
         float var5 = (float)var3;
         if (var0.animation.is("Gradient Flow")) {
            var5 = (float)(0.5 + 0.5 * Math.sin(var1 * 1.4 + var3 * Math.PI));
         }

         int var6 = var0.color.m$e() ? UiHelper2.accent() : var0.color.color();
         return RenderHelper.m$6(var6 | 0xFF000000, var0.accentColor.color() | 0xFF000000, var5);
      }
   }

   private static void k(
      Pulse.OutData var0,
      Box var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      String var12,
      int var13,
      int var14
   ) {
      double var16 = var12.equals("Focus") ? 0.17 : 0.24;
      double var18 = Math.min(var1.getLengthX() * 0.32, var16 * var6) * (0.55 + var8 * 0.45);
      double var20 = Math.min(var1.getLengthY() * 0.32, var16 * var6) * (0.55 + var8 * 0.45);
      double var22 = Math.min(var1.getLengthZ() * 0.32, var16 * var6) * (0.55 + var8 * 0.45);
      var4 = Math.min(
         var4, (Math.min(var1.getLengthX(), Math.min(var1.getLengthY(), var1.getLengthZ())) + var2 * 2.0) * 0.17
      );

      for (int var24 = 0; var24 < 2; var24++) {
         for (int var25 = 0; var25 < 2; var25++) {
            for (int var26 = 0; var26 < 2; var26++) {
               int var27 = var24 == 0 ? 1 : -1;
               int var28 = var25 == 0 ? 1 : -1;
               int var29 = var26 == 0 ? 1 : -1;
               Vec3d var30 = new Vec3d(
                  var24 == 0 ? var1.minX - var2 : var1.maxX + var2,
                  var25 == 0 ? var1.minY - var2 : var1.maxY + var2,
                  var26 == 0 ? var1.minZ - var2 : var1.maxZ + var2
               );
               int var31 = RenderHelper.m$6(var13, var14, (var24 + var25 + var26) / 4.0F);
               if (var12.equals("Orbit")) {
                  var0.k(var30, X, l, B, var4 * 2.5, var4 * 4.8, var10 * 0.65 + var24 + var26, var31);
               } else {
                  Vec3d[] var32 = new Vec3d[]{
                     var30.add(var27 * var18, 0.0, 0.0),
                     var30.add(0.0, var28 * var20, 0.0),
                     var30.add(0.0, 0.0, var29 * var22)
                  };

                  for (Vec3d var36 : var32) {
                     var0.k(var30, var36, var4, var31, false);
                     Vec3d var37 = new Vec3d(-var27, -var28, -var29).normalize().multiply(var4 * 0.9);
                     var0.k(
                        var30.lerp(var36, 0.18).add(var37),
                        var30.lerp(var36, 0.86).add(var37),
                        var4 * 0.22,
                        var14,
                        true
                     );
                     var0.k(var30.lerp(var36, 0.88), var36, var4 * 1.12, RenderHelper.m$b(var14, 0.3F), true);
                     if (false) {
                        break;
                     }
                  }

                  if (!var12.equals("Focus")) {
                     var0.k(var30, X, l, B, var4 * 1.9, var4 * 3.4, Math.PI / 4, var14);
                  }
               }
            }
         }
      }
   }

   private static void k(
      Pulse.OutData var0,
      Box var1,
      double var2,
      double var4,
      double var6,
      double var8,
      BlockOutlineModule var10,
      int var11,
      int var12
   ) {
      boolean var14 = var10.style.is("Orbit");
      double var15 = (var1.getLengthX() * 0.5 + var2) * Math.sqrt(2.0);
      double var17 = (var1.getLengthZ() * 0.5 + var2) * Math.sqrt(2.0);
      Vec3d var19 = var1.getCenter();
      boolean var13 = false;
      double var20 = var10.animation.is("Pulse") ? 0.0 : var8 * 0.55;
      int var22 = var14 ? 2 : 1;
      int var23 = 0;

      while (var23 < var22) {
         double var24 = var23 == 0 ? 1.0 : -1.0;
         Vec3d var26 = var19.add(0.0, (var23 == 0 ? 0.21 : -0.21) * var1.getLengthY(), 0.0);
         Vec3d var27 = new Vec3d(1.0, var14 ? 0.2 * var24 : 0.07, 0.0).normalize();
         Vec3d var28 = var27.crossProduct(X).normalize();
         double var29 = var20 * var24 + var23 * 1.7;
         int var31 = var23 == 0 ? var11 : var12;
         int var32 = 0;

         while (true) {
            if (var32 < 4) {
               double var33 = var29 + var32 * (Math.PI * 2) / 4.0;
               var0.k(var26, var27, var28, var15, var17, var4 * 0.7, var4 * 0.48, var33, 1.1938052083641213, var31);
               if (var13) {
                  break;
               }

               var0.k(
                  var26,
                  var27,
                  var28,
                  var15,
                  var17,
                  var4 * 0.23,
                  var4 * 0.68,
                  var33,
                  0.2827433388230814,
                  RenderHelper.m$b(var12, 0.25F)
               );
               var32++;
               if (!var13) {
                  continue;
               }
            }

            if (var10.sparkles.on()) {
               var32 = 0;

               do {
                  byte var10001;
                  if (var14) {
                     var10001 = 3;
                     if (!var13) {
                     }
                  } else {
                     var10001 = 2;
                  }

                  if (var32 >= var10001) {
                     break;
                  }

                  double var37 = var29 + var32 * (Math.PI * 2) / (var14 ? 3 : 2);
                  Vec3d var35 = k(var26, var27, var28, var15, var17, var37);
                  var0.k(var35, X, l, B, 0.023 * var6, 0.056 * var6, -var8 + var32, var12);
                  var32++;
               } while (!var13);
            }

            var23++;
            break;
         }

         if (var13) {
            break;
         }
      }
   }

   private static void k(
      Pulse.OutData var0,
      Static.NestedLC var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      BlockOutlineModule var12,
      int var13,
      int var14
   ) {
      Box var16 = var1.m$3();
      Direction var17 = var1.m$2();
      Vec3d var18 = new Vec3d(var17.getOffsetX(), var17.getOffsetY(), var17.getOffsetZ());
      Vec3d var19 = var17.getAxis() == Axis.Y ? l : var18.crossProduct(X).normalize();
      Vec3d var20 = var18.crossProduct(var19).normalize();
      double var21 = k(var16, var18) * 0.5;
      double var23 = k(var16, var19);
      double var25 = k(var16, var20);
      Vec3d var27 = var16.getCenter().add(var18.multiply(var21 + 0.012 + var2 * 0.18));
      double var28 = Math.min(Math.min(var23, var25) * 0.32, 0.235 * var6) * (1.12 - 0.12 * var8);
      double var30 = Math.min(var4 * 0.52, var28 * 0.13);
      double var32 = var12.animation.is("Pulse") ? 0.0 : var10 * 0.72;
      int var34 = 0;

      while (var34 < 3) {
         var0.k(
            var27,
            var19,
            var20,
            var28,
            var28,
            var30,
            var30 * 0.72,
            var32 + var34 * (Math.PI * 2) / 3.0,
            1.5079644737231006,
            var13
         );
         var0.k(
            var27.add(var18.multiply(0.012)),
            var19,
            var20,
            var28 * 0.74,
            var28 * 0.74,
            var30 * 0.55,
            var30 * 0.45,
            -var32 * 1.3 + var34 * (Math.PI * 2) / 3.0,
            1.0681415022205298,
            var14
         );
         var34++;
         if (false) {
            break;
         }
      }

      var34 = 0;

      while (var34 < 12) {
         double var35 = var34 * (Math.PI * 2) / 12.0;
         Vec3d var37 = var19.multiply(Math.cos(var35)).add(var20.multiply(Math.sin(var35)));
         double var38 = var28 * (var34 % 3 == 0 ? 1.24 : 1.14);
         var0.k(
            var27.add(var37.multiply(var28 * 1.05)),
            var27.add(var37.multiply(var38)),
            var30 * 0.27,
            var34 % 3 == 0 ? var14 : RenderHelper.m$b(var13, -0.2F),
            true
         );
         var34++;
         if (false) {
            break;
         }
      }

      double var41 = var28 * 0.14;
      var0.k(
         var27.add(var18.multiply(0.014)),
         var18,
         var19,
         var20,
         var41,
         var41 * 0.65,
         Math.PI / 4,
         RenderHelper.m$b(var14, 0.25F)
      );
   }

   private static double k(Box var0, Vec3d var1) {
      return Math.abs(var1.x) * var0.getLengthX()
         + Math.abs(var1.y) * var0.getLengthY()
         + Math.abs(var1.z) * var0.getLengthZ();
   }

   private static Vec3d k(Vec3d var0, Vec3d var1, Vec3d var2, double var3, double var5, double var7) {
      return var0.add(var1.multiply(Math.cos(var7) * var3)).add(var2.multiply(Math.sin(var7) * var5));
   }

   private record OutData(VertexConsumer out, Entry pose, boolean glow, float alpha, Vec3d eye) {
      private void k(Vec3d var1, int var2, float var3) {
         this.out
            .vertex(this.pose, (float)var1.x, (float)var1.y, (float)var1.z)
            .color(RenderHelper.m$e(var2, var3 * this.alpha));
      }

      private void k(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, int var5, float var6) {
         this.k(var1, var5, var6);
         this.k(var2, var5, var6);
         this.k(var3, var5, var6);
         this.k(var4, var5, var6);
      }

      private void k(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, int var5, float var6, float var7) {
         this.k(var1, var5, var6);
         this.k(var2, var5, var7);
         this.k(var3, var5, var7);
         this.k(var4, var5, var6);
      }

      private void k(Vec3d var1, Vec3d var2, double var3, int var5, boolean var6) {
         if (!this.glow || var6) {
            Vec3d var8 = var2.subtract(var1);
            if (!(var8.lengthSquared() < 1.0E-10) && !(var3 < 1.0E-4)) {
               var8 = var8.normalize();
               Vec3d var9 = var8.crossProduct(Math.abs(var8.y) > 0.9 ? Pulse.l : Pulse.X).normalize();
               Vec3d var10 = var8.crossProduct(var9).normalize();
               if (this.glow) {
                  Vec3d var11 = var8.crossProduct(this.eye.subtract(var1.lerp(var2, 0.5)));
                  var11 = (var11.lengthSquared() < 1.0E-9 ? var9 : var11.normalize()).multiply(var3 * 4.0 + 0.005);
                  this.k(var1, var1.add(var11), var2.add(var11), var2, var5, 0.22F, 0.0F);
                  this.k(var2, var2.subtract(var11), var1.subtract(var11), var1, var5, 0.22F, 0.0F);
                  if (true) {
                     return;
                  }
               }

               this.k(var1, var2, var9, var10, var3, var5, 1.0F, !var6);
            }
         }
      }

      private void k(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, double var5, int var7, float var8, boolean var9) {
         for (int var11 = 0; var11 < 8; var11++) {
            Vec3d var12 = var3.multiply(Math.cos(var11 * (Math.PI * 2) / 8.0) * var5)
               .add(var4.multiply(Math.sin(var11 * (Math.PI * 2) / 8.0) * var5));
            Vec3d var13 = var3.multiply(Math.cos((var11 + 1) * (Math.PI * 2) / 8.0) * var5)
               .add(var4.multiply(Math.sin((var11 + 1) * (Math.PI * 2) / 8.0) * var5));
            int var14 = var9 ? RenderHelper.m$b(var7, -((float)(1.0 - Pulse.k[var11]))) : var7;
            this.k(var1.add(var12), var1.add(var13), var2.add(var13), var2.add(var12), var14, var8);
            if (!this.glow) {
               this.k(var1, var1, var1.add(var13), var1.add(var12), var14, var8);
               this.k(var2, var2, var2.add(var12), var2.add(var13), var14, var8);
            }
         }
      }

      private void k(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, double var5, double var7, double var9, int var11) {
         if (this.glow) {
            int var18 = 0;

            while (var18 < 16) {
               Vec3d var19 = Pulse.k(var1, var3, var4, var5 * 3.0, var5 * 3.0, var18 * (Math.PI * 2) / 16.0);
               Vec3d var20 = Pulse.k(var1, var3, var4, var5 * 3.0, var5 * 3.0, (var18 + 1) * (Math.PI * 2) / 16.0);
               this.k(var1, var19, var20, var1, var11, 0.26F, 0.0F);
               var18++;
               if (false) {
                  break;
               }
            }
         } else {
            Vec3d var13 = var1.add(var2.multiply(var7));
            Vec3d var14 = var1.subtract(var2.multiply(var7));
            int var15 = 0;

            while (var15 < 4) {
               Vec3d var16 = Pulse.k(var1, var3, var4, var5, var5, var9 + var15 * (Math.PI * 2) / 4.0);
               Vec3d var17 = Pulse.k(var1, var3, var4, var5, var5, var9 + (var15 + 1) * (Math.PI * 2) / 4.0);
               this.k(
                  var13, var13, var16, var17, RenderHelper.m$b(RenderHelper.m$b(var11, -(var15 * 0.12F)), 0.12F), 1.0F
               );
               this.k(var14, var14, var17, var16, RenderHelper.m$b(var11, -(0.2F + var15 * 0.1F)), 1.0F);
               var15++;
               if (false) {
                  break;
               }
            }
         }
      }

      private void k(
         Vec3d var1,
         Vec3d var2,
         Vec3d var3,
         double var4,
         double var6,
         double var8,
         double var10,
         double var12,
         double var14,
         int var16
      ) {
         Vec3d var18 = var2.crossProduct(var3).normalize();
         int var19 = Math.max(3, (int)Math.ceil(Math.abs(var14) / (Math.PI * 2) * 96.0));
         boolean var17 = false;
         int var20 = 0;

         while (var20 < var19) {
            label39: {
               label47: {
                  double var21 = var12 + var14 * var20 / var19;
                  double var23 = var12 + var14 * (var20 + 1) / var19;
                  Vec3d var25 = Pulse.k(var1, var2, var3, var4, var6, var21);
                  Vec3d var26 = Pulse.k(var1, var2, var3, var4, var6, var23);
                  Vec3d var27 = var2.multiply(Math.cos(var21)).add(var3.multiply(Math.sin(var21)));
                  Vec3d var28 = var2.multiply(Math.cos(var23)).add(var3.multiply(Math.sin(var23)));
                  if (this.glow) {
                     double var29 = var8 * 5.0 + 0.008;
                     this.k(
                        var25,
                        var25.add(var27.multiply(var29)),
                        var26.add(var28.multiply(var29)),
                        var26,
                        var16,
                        0.2F,
                        0.0F
                     );
                     this.k(
                        var26,
                        var26.subtract(var28.multiply(var29)),
                        var25.subtract(var27.multiply(var29)),
                        var25,
                        var16,
                        0.2F,
                        0.0F
                     );
                     if (!var17) {
                        break label47;
                     }
                  }

                  int var39 = 0;

                  while (var39 < 8) {
                     double var30 = var39 * (Math.PI * 2) / 8.0;
                     if (var17) {
                        break label39;
                     }

                     double var32 = (var39 + 1) * (Math.PI * 2) / 8.0;
                     Vec3d var34 = var25.add(var27.multiply(Math.cos(var30) * var8))
                        .add(var18.multiply(Math.sin(var30) * var10));
                     Vec3d var35 = var25.add(var27.multiply(Math.cos(var32) * var8))
                        .add(var18.multiply(Math.sin(var32) * var10));
                     Vec3d var36 = var26.add(var28.multiply(Math.cos(var30) * var8))
                        .add(var18.multiply(Math.sin(var30) * var10));
                     Vec3d var37 = var26.add(var28.multiply(Math.cos(var32) * var8))
                        .add(var18.multiply(Math.sin(var32) * var10));
                     int var38 = RenderHelper.m$b(var16, -((float)(1.0 - Pulse.k[var39])));
                     this.k(var34, var35, var37, var36, var38, 1.0F);
                     if (var20 == 0) {
                        this.k(var25, var25, var35, var34, var38, 1.0F);
                     }

                     if (var20 == var19 - 1) {
                        this.k(var26, var26, var36, var37, var38, 1.0F);
                     }

                     var39++;
                     if (var17) {
                        break;
                     }
                  }
               }

               var20++;
            }

            if (var17) {
               break;
            }
         }
      }
   }
}
