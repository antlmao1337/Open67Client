package com.sixtyseven.render.shader.sky;

import com.sixtyseven.module.impl.SkyModule;
import com.sixtyseven.render.RenderHelper;
import java.util.Random;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper3 {
   private static final long q = 1734827038L;
   private static int a = -1;
   private static float[] h;
   private static float[] B;
   private static float[] k;
   private static float[] O;
   private static float[] X;
   private static float[] r;
   private static float[] b;
   private static float[] l;

   private SkyHelper3() {
   }

   private static void k(int var0) {
      if (a != var0) {
         a = var0;
         h = new float[var0];
         B = new float[var0];
         k = new float[var0];
         O = new float[var0];
         X = new float[var0];
         r = new float[var0];
         b = new float[var0];
         l = new float[var0];
         Random var2 = new Random(1734827038L);
         int var3 = 0;

         while (var3 < var0) {
            float var4 = var2.nextFloat() * 2.0F - 1.0F;
            float var5 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var4 * var4));
            float var6 = var2.nextFloat() * (float) (Math.PI * 2);
            h[var3] = var5 * (float)Math.cos(var6);
            B[var3] = var4;
            k[var3] = var5 * (float)Math.sin(var6);
            boolean var7 = var2.nextFloat() < 0.58F;
            if (var7) {
               float var8 = 0.7F + 0.26F * var2.nextFloat();
               float var9 = h[var3] * 0.351F + B[var3] * 0.822F + k[var3] * 0.448F;
               h[var3] = h[var3] - 0.351F * var9 * var8;
               B[var3] = B[var3] - 0.822F * var9 * var8;
               k[var3] = k[var3] - 0.448F * var9 * var8;
               float var10 = (float)Math.sqrt(h[var3] * h[var3] + B[var3] * B[var3] + k[var3] * k[var3]);
               h[var3] = h[var3] / var10;
               B[var3] = B[var3] / var10;
               k[var3] = k[var3] / var10;
            }

            float var11 = var2.nextFloat();
            float var12 = var7 ? 0.75F : 1.0F;
            O[var3] = 100.0F * (7.0E-4F + 0.0021F * var11 * var11) * var12;
            X[var3] = (var7 ? 0.4F : 0.46F) + 0.6F * var2.nextFloat();
            r[var3] = var2.nextFloat() * (float) (Math.PI * 2);
            b[var3] = 0.45F + 1.3F * var2.nextFloat();
            l[var3] = 1.0F - var2.nextFloat() * var2.nextFloat();
            var3++;
            if (false) {
               break;
            }
         }
      }
   }

   static void render(Immediate var0, float var1, float var2, float var3) {
      int var5 = Math.round(SkyModule.m$65());
      k(var5);
      float var6 = (float)Math.cos(var1);
      float var7 = (float)Math.sin(var1);
      boolean var8 = SkyModule.m$6u();
      float var9 = (1.0F - var3) * (0.55F + 0.45F * SkyModule.m$2l());
      int var10 = SkyHelper.m$4();
      int var11 = SkyHelper.m$3();
      VertexConsumer var12 = var0.getBuffer(Rings2.m$7());

      for (int var13 = 0; var13 < var5; var13++) {
         float var14 = h[var13];
         float var15 = B[var13] * var6 - k[var13] * var7;
         float var16 = B[var13] * var7 + k[var13] * var6;
         if (!(var15 < -0.03F)) {
            float var17 = X[var13] * var9;
            if (var8) {
               var17 *= 0.55F + 0.45F * (float)Math.sin(var2 * b[var13] + r[var13]);
            }

            var17 *= SkyHelper.m$2(-0.03F, 0.06F, var15);
            if (!(var17 <= 0.004F)) {
               int var18 = RenderHelper.m$6(var10, var11, l[var13]);
               SkyHelper12.m$0(var12, var14, var15, var16, O[var13], var18, var17);
            }
         }
      }

      var0.draw();
   }
}
