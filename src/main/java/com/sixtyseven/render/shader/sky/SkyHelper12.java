package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.render.VertexConsumer;

final class SkyHelper12 {
   static final float POLE_X = 0.351F;
   static final float POLE_Y = 0.822F;
   static final float POLE_Z = 0.448F;

   private SkyHelper12() {
   }

   static void m$0(VertexConsumer var0, float var1, float var2, float var3, float var4, int var5, float var6) {
      m$4(var0, var1, var2, var3, var4, var4, 0.0F, var5, var6);
   }

   static void m$4(
      VertexConsumer var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8
   ) {
      float var9 = var1 * 100.0F;
      float var10 = var2 * 100.0F;
      float var11 = var3 * 100.0F;
      float var12 = 0.0F;
      float var13 = 1.0F;
      float var14 = 0.0F;
      if (var2 > 0.99F || var2 < -0.99F) {
         var12 = 1.0F;
         var13 = 0.0F;
      }

      float var15 = var13 * var3 - var14 * var2;
      float var16 = var14 * var1 - var12 * var3;
      float var17 = var12 * var2 - var13 * var1;
      float var18 = (float)Math.sqrt(var15 * var15 + var16 * var16 + var17 * var17);
      if (!(var18 < 1.0E-5F)) {
         var15 /= var18;
         var16 /= var18;
         var17 /= var18;
         float var19 = var2 * var17 - var3 * var16;
         float var20 = var3 * var15 - var1 * var17;
         float var21 = var1 * var16 - var2 * var15;
         if (var6 != 0.0F) {
            float var22 = (float)Math.cos(var6);
            float var23 = (float)Math.sin(var6);
            float var24 = var15 * var22 + var19 * var23;
            float var25 = var16 * var22 + var20 * var23;
            float var26 = var17 * var22 + var21 * var23;
            var19 = var19 * var22 - var15 * var23;
            var20 = var20 * var22 - var16 * var23;
            var21 = var21 * var22 - var17 * var23;
            var15 = var24;
            var16 = var25;
            var17 = var26;
         }

         var15 *= var4;
         var16 *= var4;
         var17 *= var4;
         var19 *= var5;
         var20 *= var5;
         var21 *= var5;
         float var36 = Math.clamp(var8, 0.0F, 1.0F);
         int var37 = (int)(RenderHelper.m$9(var7) * var36 + 0.5F);
         int var38 = (int)(RenderHelper.m$5(var7) * var36 + 0.5F);
         int var39 = (int)(RenderHelper.m$2(var7) * var36 + 0.5F);
         int var40 = (int)(var36 * 255.0F + 0.5F);
         var0.vertex(var9 - var15 + var19, var10 - var16 + var20, var11 - var17 + var21)
            .texture(0.0F, 0.0F)
            .color(var37, var38, var39, var40);
         var0.vertex(var9 - var15 - var19, var10 - var16 - var20, var11 - var17 - var21)
            .texture(0.0F, 1.0F)
            .color(var37, var38, var39, var40);
         var0.vertex(var9 + var15 - var19, var10 + var16 - var20, var11 + var17 - var21)
            .texture(1.0F, 1.0F)
            .color(var37, var38, var39, var40);
         var0.vertex(var9 + var15 + var19, var10 + var16 + var20, var11 + var17 + var21)
            .texture(1.0F, 0.0F)
            .color(var37, var38, var39, var40);
      }
   }

   static float m$2(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = 0.0F;
      float var7 = 1.0F;
      float var8 = 0.0F;
      if (var1 > 0.99F || var1 < -0.99F) {
         var6 = 1.0F;
         var7 = 0.0F;
      }

      float var9 = var7 * var2 - var8 * var1;
      float var10 = var8 * var0 - var6 * var2;
      float var11 = var6 * var1 - var7 * var0;
      float var12 = (float)Math.sqrt(var9 * var9 + var10 * var10 + var11 * var11);
      if (var12 < 1.0E-5F) {
         return 0.0F;
      } else {
         var9 /= var12;
         var10 /= var12;
         var11 /= var12;
         float var13 = var1 * var11 - var2 * var10;
         float var14 = var2 * var9 - var0 * var11;
         float var15 = var0 * var10 - var1 * var9;
         return (float)Math.atan2(
            -(var3 * var9 + var4 * var10 + var5 * var11), var3 * var13 + var4 * var14 + var5 * var15
         );
      }
   }

   static void m$3(float[] var0, float var1, float var2) {
      float var3 = var0[1] * var1 - var0[2] * var2;
      float var4 = var0[1] * var2 + var0[2] * var1;
      var0[1] = var3;
      var0[2] = var4;
   }

   static boolean m$1(float[] var0) {
      float var1 = (float)Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      if (var1 < 1.0E-6F) {
         return false;
      } else {
         var0[0] /= var1;
         var0[1] /= var1;
         var0[2] /= var1;
         return true;
      }
   }
}
