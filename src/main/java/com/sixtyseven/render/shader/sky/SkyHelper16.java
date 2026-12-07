package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper16 {
   static final float RADIUS = 100.0F;
   private static final int b = 48;
   private static final int k = 26;
   private static final double l = 1.9;
   private static final float[] a = new float[49];
   private static final float[] X = new float[49];

   private SkyHelper16() {
   }

   static void render(Immediate var0) {
      VertexConsumer var2 = var0.getBuffer(Rings2.m$1());
      float[] var3 = new float[27];
      float[] var4 = new float[27];
      int[] var5 = new int[27];
      int var6 = 0;

      while (true) {
         if (var6 > 26) {
            var6 = 0;
            break;
         }

         double var7 = var6 * 2.0 / 26.0 - 1.0;
         double var9 = Math.signum(var7) * Math.pow(Math.abs(var7), 1.9) * (Math.PI / 2);
         float var11 = (float)Math.sin(var9);
         var3[var6] = 100.0F * var11;
         var4[var6] = 100.0F * (float)Math.cos(var9);
         var5[var6] = SkyHelper.at(var11);
         if (false) {
            break;
         }

         var6++;
      }

      while (true) {
         if (var6 >= 26) {
            var0.draw();
            break;
         }

         int var18 = var5[var6];
         int var8 = var5[var6 + 1];
         float var19 = var3[var6];
         if (false) {
            break;
         }

         float var10 = var3[var6 + 1];
         float var20 = var4[var6];
         float var12 = var4[var6 + 1];
         int var13 = 0;

         while (true) {
            if (var13 < 48) {
               float var14 = X[var13];
               float var15 = a[var13];
               float var16 = X[var13 + 1];
               if (false) {
                  break;
               }

               float var17 = a[var13 + 1];
               k(var2, var20 * var14, var19, var20 * var15, var18);
               k(var2, var20 * var16, var19, var20 * var17, var18);
               k(var2, var12 * var16, var10, var12 * var17, var8);
               k(var2, var12 * var14, var10, var12 * var15, var8);
               var13++;
               if (true) {
                  continue;
               }
            }

            var6++;
            break;
         }
      }
   }

   private static void k(VertexConsumer var0, float var1, float var2, float var3, int var4) {
      var0.vertex(var1, var2, var3).color(RenderHelper.m$9(var4), RenderHelper.m$5(var4), RenderHelper.m$2(var4), 255);
   }

   static {
      for (int var0 = 0; var0 <= 48; var0++) {
         double var1 = var0 * 2 * Math.PI / 48.0;
         a[var0] = (float)Math.sin(var1);
         X[var0] = (float)Math.cos(var1);
      }
   }
}
