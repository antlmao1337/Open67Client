package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import java.util.Random;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper7 {
   private static final int I = 3;
   private static final float B = 0.3F;
   private static final float l = 0.55F;
   private static final float a = 0.1F;
   private static final float F = 0.17F;
   private static final Random b = new Random();
   private static final float[] s = new float[3];
   private static final float[] n = new float[3];
   private static final float[] k = new float[3];
   private static final float[] m = new float[3];
   private static final float[] r = new float[3];
   private static final float[] u = new float[3];
   private static final float[] x = new float[3];
   private static final float[] A = new float[3];
   private static final float[] K = new float[3];
   private static final float[] q = new float[3];
   private static final boolean[] X = new boolean[3];
   private static float D = 4.0F;
   private static int t = -1;
   private static final float[] h = new float[3];
   private static final float[] O = new float[3];
   private static final float[] E = new float[3];

   private SkyHelper7() {
   }

   static void m$1() {
      D = 0.0F;
   }

   static boolean m$0(float[] var0) {
      if (t >= 0 && X[t]) {
         k(t, x[t] / A[t] * K[t], var0);
         return true;
      } else {
         return false;
      }
   }

   static void render(Immediate var0, float var1, float var2, float var3) {
      D -= var1;
      if (D <= 0.0F) {
         k();
         float var5 = 17.0F - 15.4F * Math.clamp(var2, 0.0F, 1.0F);
         D = var5 * (0.55F + 0.9F * b.nextFloat());
      }

      float var17 = 1.0F - var3;
      int var6 = RenderHelper.m$6(SkyHelper.m$3(), -1, 0.35F);
      VertexConsumer var7 = var0.getBuffer(Rings2.sky("streak", true));
      boolean var8 = false;

      for (int var9 = 0; var9 < 3; var9++) {
         if (X[var9]) {
            x[var9] = x[var9] + var1;
            if (x[var9] >= A[var9]) {
               X[var9] = false;
            } else {
               float var10 = x[var9] / A[var9];
               float var11 = SkyHelper.m$2(0.0F, 0.1F, var10) * (1.0F - SkyHelper.m$2(0.55F, 1.0F, var10));
               if (!(var11 <= 0.01F)) {
                  k(var9, var10 * K[var9], h);
                  k(var9, Math.max(0.0F, var10 * K[var9] - q[var9]), O);
                  E[0] = h[0] + O[0];
                  E[1] = h[1] + O[1];
                  E[2] = h[2] + O[2];
                  if (SkyHelper12.m$1(E)) {
                     float var12 = (h[0] - O[0]) * 100.0F;
                     float var13 = (h[1] - O[1]) * 100.0F;
                     float var14 = (h[2] - O[2]) * 100.0F;
                     float var15 = 0.5F * (float)Math.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
                     if (!(var15 < 0.01F)) {
                        float var16 = SkyHelper12.m$2(E[0], E[1], E[2], var12, var13, var14);
                        SkyHelper12.m$4(var7, E[0], E[1], E[2], var15 * 0.28F, var15, var16, var6, var11 * var17);
                        var8 = true;
                     }
                  }
               }
            }
         }
      }

      if (var8) {
         var0.draw();
      }
   }

   private static void k(int var0, float var1, float[] var2) {
      float var3 = (float)Math.cos(var1);
      float var4 = (float)Math.sin(var1);
      var2[0] = s[var0] * var3 + m[var0] * var4;
      var2[1] = n[var0] * var3 + r[var0] * var4;
      var2[2] = k[var0] * var3 + u[var0] * var4;
   }

   private static void k() {
      for (int var1 = 0; var1 < 3; var1++) {
         if (!X[var1]) {
            float var2 = 0.12F + 0.8F * b.nextFloat();
            float var3 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var2 * var2));
            float var4 = b.nextFloat() * (float) (Math.PI * 2);
            s[var1] = var3 * (float)Math.cos(var4);
            n[var1] = var2;
            k[var1] = var3 * (float)Math.sin(var4);
            float var5 = b.nextFloat() * 2.0F - 1.0F;
            float var6 = b.nextFloat() * 2.0F - 1.0F;
            float var7 = b.nextFloat() * 2.0F - 1.0F;
            float var8 = var5 * s[var1] + var6 * n[var1] + var7 * k[var1];
            var5 -= s[var1] * var8;
            var6 -= n[var1] * var8;
            var7 -= k[var1] * var8;
            float var9 = (float)Math.sqrt(var5 * var5 + var6 * var6 + var7 * var7);
            if (var9 < 1.0E-4F) {
               return;
            }

            m[var1] = var5 / var9;
            r[var1] = var6 / var9;
            u[var1] = var7 / var9;
            K[var1] = 0.3F + 0.25F * b.nextFloat();
            q[var1] = 0.1F + 0.07F * b.nextFloat();
            A[var1] = 0.65F + 0.55F * b.nextFloat();
            x[var1] = 0.0F;
            X[var1] = true;
            t = var1;
            return;
         }
      }
   }
}
