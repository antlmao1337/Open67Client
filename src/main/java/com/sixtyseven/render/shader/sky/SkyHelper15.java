package com.sixtyseven.render.shader.sky;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper15 {
   private static final int l = 24;
   private static final int k = 28;
   private static final float[] a = new float[25];
   private static final float[] b = new float[25];
   private static final float[] X = new float[3];

   private SkyHelper15() {
   }

   static void render(Immediate var0, float var1, float var2, float var3) {
      VertexConsumer var5 = var0.getBuffer(Rings2.m$6());
      float var6 = 1.0F + 0.045F * (float)Math.sin(var1 * 31.0F) + 0.023F * (float)Math.sin(var1 * 47.0F);

      for (int var7 = 0; var7 < 3; var7++) {
         float var8 = (0.95F + var2 * 2.4F) * (var7 == 0 ? 1.0F : 0.7F) * var6;
         float var9 = var7 == 0 ? 0.206F : 0.108F;

         for (int var10 = 0; var10 < 2; var10++) {
            for (int var11 = 0; var11 < 28; var11++) {
               float var12 = var11 / 28.0F;
               float var13 = (var11 + 1.0F) / 28.0F;
               int var14 = 0;

               while (var14 < 24) {
                  k(var5, var7, var14, var12, var8, var9, var10, var1, var3, var2);
                  k(var5, var7, var14 + 1, var12, var8, var9, var10, var1, var3, var2);
                  k(var5, var7, var14 + 1, var13, var8, var9, var10, var1, var3, var2);
                  k(var5, var7, var14, var13, var8, var9, var10, var1, var3, var2);
                  var14++;
                  if (false) {
                     break;
                  }
               }
            }
         }
      }

      var0.draw();
      VertexConsumer var15 = var0.getBuffer(Rings2.sky("mote", true));
      int var16 = 0;

      while (var16 < 3) {
         SkyHelper9.m$1(var16, 0.05F, X);
         SkyHelper12.m$1(X);
         SkyHelper12.m$0(var15, X[0], X[1], X[2], var16 == 0 ? 0.86F : 0.45F, -8594433, var3 * (0.17F + 0.15F * var2));
         var16++;
         if (false) {
            break;
         }
      }

      var0.draw();
   }

   private static void k(
      VertexConsumer var0,
      int var1,
      int var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9
   ) {
      float var10 = 1.0F + 0.2F * (float)Math.cos(var3 * 39.0F - 0.7F) * (1.0F - var3);
      float var11 = var5 * (float)Math.pow(1.0F - var3, 0.72F) * var10 * (var6 == 0 ? 1.0F : 0.34F);
      SkyHelper9.m$0(var1, var3 * var4, var11 * a[var2], var11 * b[var2], X);
      float var12 = var8 * (var6 == 0 ? 0.18F : 0.4F) * (0.7F + 0.3F * Math.min(1.0F, var9));
      var0.vertex(X[0] * 100.0F, X[1] * 100.0F, X[2] * 100.0F)
         .texture((float)(var2 * Math.PI * 2.0 / 24.0) + var7 * 5.0F, var3)
         .color(var6 == 0 ? 78 : 195, var6 == 0 ? 133 : 231, 255, Math.round(var12 * 255.0F));
   }

   static {
      for (int var0 = 0; var0 <= 24; var0++) {
         a[var0] = (float)Math.cos(var0 * Math.PI * 2.0 / 24.0);
         b[var0] = (float)Math.sin(var0 * Math.PI * 2.0 / 24.0);
      }
   }
}
