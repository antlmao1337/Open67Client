package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.cave.CaveHelper;
import com.sixtyseven.cave.CaveHelper2;
import com.sixtyseven.cave.CaveHelper8;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.impl.CaveAnalyzerModule;
import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class LumaHelper {
   private static final RenderLayer a = k();
   private static final double b = 34.0;
   private static final float k = 0.0013F;
   private static final float l = 0.05F;
   private static final float B = 0.03F;
   private static final double X = 3.0;

   private LumaHelper() {
   }

   private static RenderLayer k() {
      RenderPipeline var0 = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
         .withLocation(SixtysevenHelper.id("pipeline/cave_beam"))
         .withCull(false)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .build();
      return RenderLayer.of("sixtyseven:cave_beam", RenderSetup.builder(var0).translucent().build());
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, CaveAnalyzerModule var3) {
      boolean var5 = var3.m$6n().m$4().stream().anyMatch(var0x -> var0x.fade >= 0.01F)
         || var3.m$6s().m$2().stream().anyMatch(var0x -> var0x.fade >= 0.01F);
      if (var5) {
         VertexConsumer var6 = var0.getBuffer(a);
         Entry var7 = var1.peek();
         float var8 = var3.beamRange.m$7();
         int var9 = var3.m$y();
         int var10 = var3.m$16();

         for (CaveHelper var12 : var3.m$6n().m$4()) {
            float var13 = var12.fade * MathHelper.lerp(var12.highlight, 0.55F, 0.95F);
            k(
               var6,
               var7,
               var2,
               var12,
               var13,
               1.0F + 0.4F * var12.highlight,
               RenderHelper.m$6(var9, var10, var12.highlight),
               var8
            );
         }

         int var15 = var3.m$6r();
         boolean var16 = var3.tunnelPath.on();

         for (CaveHelper8 var14 : var3.m$6s().m$2()) {
            if (!(var14.fade < 0.01F)) {
               if (var16) {
                  k(var6, var7, var2, var14, var14.fade * 0.6F, var15, var8);
               }

               k(var6, var7, var2, var14, var14.fade * 0.8F, 1.0F, var15, var8);
            }
         }

         var0.draw(a);
      }
   }

   private static boolean k(
      VertexConsumer var0, Entry var1, Vec3d var2, CaveHelper2 var3, float var4, float var5, int var6, float var7
   ) {
      double var8 = var3.x - var2.x;
      double var10 = var3.z - var2.z;
      float var12 = (float)Math.sqrt(var8 * var8 + var10 * var10);
      var4 *= k(var12) * k(var12, var7);
      if (var4 < 0.01F) {
         return false;
      } else {
         float var13 = Math.max(0.05F, var12 * 0.0013F) * var5;
         float var14 = (float)(-var10 / Math.max(var12, 0.001F)) * var13;
         float var15 = (float)(var8 / Math.max(var12, 0.001F)) * var13;
         float var16 = (float)var8;
         float var17 = (float)var10;
         float var18 = (float)(var3.floor - var2.y);
         float var19 = (float)(var3.y - var2.y);
         float var20 = Math.max(var19 + 34.0F, 16.0F);
         k(
            var0,
            var1,
            var16,
            var17,
            var14,
            var15,
            var18,
            var19,
            RenderHelper.m$e(var6, var4 * 0.75F),
            RenderHelper.m$e(var6, var4)
         );
         k(
            var0,
            var1,
            var16,
            var17,
            var14,
            var15,
            var19,
            var20,
            RenderHelper.m$e(var6, var4),
            RenderHelper.m$e(var6, 0.0F)
         );
         return true;
      }
   }

   private static boolean k(
      VertexConsumer var0, Entry var1, Vec3d var2, CaveHelper8 var3, float var4, int var5, float var6
   ) {
      double var8 = var3.shownAX;
      double var10 = var3.shownAZ;
      double var12 = Math.hypot(var3.shownBX - var8, var3.shownBZ - var10);
      boolean var7 = false;
      if (var12 < 1.0) {
         return false;
      } else {
         double var14 = (var3.shownBX - var8) / var12;
         double var16 = (var3.shownBZ - var10) / var12;
         double var18 = var3.m$b() + 0.06 - var2.y;
         int var20 = Math.max(1, (int)Math.ceil(var12 / 3.0));
         byte var21 = 0;
         LumaHelper.NestedLA var22 = new LumaHelper.NestedLA();
         LumaHelper.NestedLA var23 = new LumaHelper.NestedLA();
         var22.at(var8 - var2.x, var18, var10 - var2.z, var14, var16, var4, var5, var6);
         int var24 = 1;

         int var10000;
         while (true) {
            if (var24 <= var20) {
               double var25 = var12 * var24 / var20;
               var23.at(
                  var8 + var14 * var25 - var2.x, var18, var10 + var16 * var25 - var2.z, var14, var16, var4, var5, var6
               );
               float var28;
               var10000 = (var28 = var22.alpha - 0.004F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
               if (var7) {
                  break;
               }

               if (var10000 > 0 || var23.alpha > 0.004F) {
                  var0.vertex(var1, var22.x - var22.sideX, var22.y - var22.sideY, var22.z - var22.sideZ)
                     .color(var22.color);
                  var0.vertex(var1, var22.x + var22.sideX, var22.y + var22.sideY, var22.z + var22.sideZ)
                     .color(var22.color);
                  var0.vertex(var1, var23.x + var23.sideX, var23.y + var23.sideY, var23.z + var23.sideZ)
                     .color(var23.color);
                  var0.vertex(var1, var23.x - var23.sideX, var23.y - var23.sideY, var23.z - var23.sideZ)
                     .color(var23.color);
                  var21 = 1;
               }

               LumaHelper.NestedLA var27 = var22;
               var22 = var23;
               var23 = var27;
               var24++;
               if (!var7) {
                  continue;
               }
            }

            var10000 = var21;
            break;
         }

         return var10000 != 0;
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9
   ) {
      var0.vertex(var1, var2 - var4, var6, var3 - var5).color(var8);
      var0.vertex(var1, var2 + var4, var6, var3 + var5).color(var8);
      var0.vertex(var1, var2 + var4, var7, var3 + var5).color(var9);
      var0.vertex(var1, var2 - var4, var7, var3 - var5).color(var9);
   }

   private static float k(float var0) {
      return X((var0 - 2.0F) / 8.0F);
   }

   private static float k(float var0, float var1) {
      return 1.0F - X((var0 - var1 * 0.8F) / (var1 * 0.2F));
   }

   private static float X(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static final class NestedLA {
      float x;
      float y;
      float z;
      float sideX;
      float sideY;
      float sideZ;
      float alpha;
      int color;

      void at(double var1, double var3, double var5, double var7, double var9, float var11, int var12, float var13) {
         this.x = (float)var1;
         this.y = (float)var3;
         this.z = (float)var5;
         double var16 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
         double var18 = -var9 * var3;
         double var20 = var9 * var1 - var7 * var5;
         double var22 = var7 * var3;
         double var24 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
         boolean var14 = false;
         if (var24 < 1.0E-4) {
            var18 = -var9;
            var20 = 0.0;
            var22 = var7;
            var24 = 1.0;
         }

         float var26 = Math.max(0.03F, (float)var16 * 0.0013F * 0.8F);
         this.sideX = (float)(var18 / var24) * var26;
         this.sideY = (float)(var20 / var24) * var26;
         this.sideZ = (float)(var22 / var24) * var26;
         this.alpha = var11 * LumaHelper.k((float)var16) * LumaHelper.k((float)var16, var13);
         this.color = RenderHelper.m$e(var12, this.alpha);
         if (var14) {
            int var15 = 0;
            Keybind.r = ++var15;
         }
      }
   }
}
