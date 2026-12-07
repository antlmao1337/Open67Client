package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper6 {
   private static final int a = 96;
   private static final int b = 3;
   private static final float k = 0.28F;
   private static final float[] l = new float[3];
   private static final float[] O = new float[3];
   private static final float[] X = new float[1164];

   private SkyHelper6() {
   }

   static void m$0(float var0, float var1, float[] var2) {
      float var3 = (float)Math.cos(var0);
      float var4 = (float)Math.sin(var0);
      var2[0] = l[0] * var3 + O[0] * var4 + 0.351F * var1;
      var2[1] = l[1] * var3 + O[1] * var4 + 0.822F * var1;
      var2[2] = l[2] * var3 + O[2] * var4 + 0.448F * var1;
      SkyHelper12.m$1(var2);
   }

   static void render(Immediate var0, float var1, float var2) {
      float var4 = 1.0F - var2;
      if (!(var4 <= 0.01F)) {
         float var5 = (float)Math.cos(var1);
         float var6 = (float)Math.sin(var1);
         k(var5, var6);
         int var7 = RenderHelper.m$6(SkyHelper.m$4(), SkyHelper.m$3(), 0.42F);
         float var8 = 0.46F * var4;
         VertexConsumer var9 = var0.getBuffer(Rings2.sky("milkyway", true));

         for (int var10 = 0; var10 < 96; var10++) {
            float var11 = var10 / 96.0F;
            float var12 = (var10 + 1) / 96.0F;
            int var13 = 0;

            while (var13 < 3) {
               float var14 = var13 / 3.0F;
               float var15 = (var13 + 1) / 3.0F;
               k(var9, var10, var13, var11, var14, var7, var8);
               k(var9, var10, var13 + 1, var11, var15, var7, var8);
               k(var9, var10 + 1, var13 + 1, var12, var15, var7, var8);
               k(var9, var10 + 1, var13, var12, var14, var7, var8);
               var13++;
               if (false) {
                  break;
               }
            }
         }

         var0.draw();
      }
   }

   private static void k(float var0, float var1) {
      int var3 = 0;

      label25:
      while (var3 <= 96) {
         double var4 = var3 * 2.0 * Math.PI / 96.0;
         float var6 = (float)Math.cos(var4);
         float var7 = (float)Math.sin(var4);
         int var8 = 0;

         while (var8 <= 3) {
            float var9 = -0.28F + 0.56F * var8 / 3.0F;
            float var10 = l[0] * var6 + O[0] * var7 + 0.351F * var9;
            float var11 = l[1] * var6 + O[1] * var7 + 0.822F * var9;
            if (false) {
               continue label25;
            }

            float var12 = l[2] * var6 + O[2] * var7 + 0.448F * var9;
            float var13 = (float)Math.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
            var10 /= var13;
            var11 /= var13;
            var12 /= var13;
            float var14 = var11 * var0 - var12 * var1;
            float var15 = var11 * var1 + var12 * var0;
            int var16 = (var3 * 4 + var8) * 3;
            X[var16] = var10;
            X[var16 + 1] = var14;
            X[var16 + 2] = var15;
            var8++;
            if (false) {
               break;
            }
         }

         var3++;
      }
   }

   private static void k(VertexConsumer var0, int var1, int var2, float var3, float var4, int var5, float var6) {
      int var7 = (var1 * 4 + var2) * 3;
      int var8 = (int)(RenderHelper.m$9(var5) * var6 + 0.5F);
      int var9 = (int)(RenderHelper.m$5(var5) * var6 + 0.5F);
      int var10 = (int)(RenderHelper.m$2(var5) * var6 + 0.5F);
      int var11 = (int)(var6 * 255.0F + 0.5F);
      var0.vertex(X[var7] * 100.0F, X[var7 + 1] * 100.0F, X[var7 + 2] * 100.0F)
         .texture(var3, var4)
         .color(var8, var9, var10, var11);
   }

   static {
      float var0 = 0.351F;
      float var1 = 0.822F;
      float var2 = 0.448F;
      l[0] = -var2;
      l[1] = 0.0F;
      l[2] = var0;
      SkyHelper12.m$1(l);
      O[0] = var1 * l[2] - var2 * l[1];
      O[1] = var2 * l[0] - var0 * l[2];
      O[2] = var0 * l[1] - var1 * l[0];
      SkyHelper12.m$1(O);
   }
}
