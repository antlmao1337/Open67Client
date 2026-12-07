package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import java.util.Arrays;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.util.Identifier;

final class SkyHelper2 {
   private static final int t = 160;
   private static final float k = 0.03F;
   private static final float A = 2.4F;
   private static final float D = 0.028F;
   private static final float J = 2.8F;
   private static final float O = 0.07F;
   private static final int Q = -9204290;
   private static final int u = -6561793;
   private static final Random a = new Random();
   private static boolean f;
   private static float B = 6.0F;
   private static float I;
   private static float l;
   private static float v;
   private static float R;
   private static float W;
   private static float r;
   private static float s;
   private static float X;
   private static float E;
   private static boolean i;
   private static float q;
   private static float b;
   private static float x;
   private static float S;
   private static float h;
   private static float L = 4.0F;
   private static float m;
   private static final float[] Z = new float[160];
   private static final float[] w = new float[160];
   private static final float[] o = new float[160];
   private static final float[] F = new float[160];
   private static final float[] p = new float[160];
   private static final float[] V = new float[160];
   private static int U;
   private static float K;
   private static final float[] y = new float[3];
   private static final float[] C = new float[3];
   private static final float[] n = new float[3];
   private static final float[] e = new float[3];
   private static final float[] z = new float[3];

   private SkyHelper2() {
   }

   static boolean direction(float[] var0) {
      if (!f) {
         return false;
      } else {
         X(X * s, var0);
         return true;
      }
   }

   static void m$3() {
      h = 1.0F;
      m = 8.0F;
      if (!i) {
         x = Math.max(x, 8.0F);
      }
   }

   static void m$0() {
      i = true;
      q = 0.0F;
      b = 2.4F;
   }

   static void m$2() {
      B = 0.0F;
      f = false;
   }

   static void m$4() {
      I = -0.8F;
      l = 0.36F;
      v = 0.48F;
      float var1 = (float)Math.sqrt(I * I + l * l + v * v);
      I /= var1;
      l /= var1;
      v /= var1;
      float var2 = l;
      R = -I * var2;
      W = 1.0F - l * var2;
      r = -v * var2;
      var1 = (float)Math.sqrt(R * R + W * W + r * r);
      R /= var1;
      W /= var1;
      r /= var1;
      float var3 = (float)Math.sqrt(I * I + v * v);
      R = R * 0.82F - v / var3 * 0.57F;
      W *= 0.82F;
      r = r * 0.82F + I / var3 * 0.57F;
      var1 = (float)Math.sqrt(R * R + W * W + r * r);
      R /= var1;
      W /= var1;
      r /= var1;
      s = 2.2F;
      X = 0.15F;
      E = 0.0F;
      f = true;
      i = false;
      x = 60.0F;
      S = 0.0F;
      h = 0.0F;
      L = 60.0F;
      m = 0.0F;
      K = 0.0F;
      Arrays.fill(F, 0.0F);
      X(X * s, y);
   }

   static float[] m$1() {
      return new float[]{f ? 1.0F : 0.0F, X, E, k_float(), S};
   }

   static void render(Immediate var0, float var1, float var2) {
      X(var1);
      if (f) {
         X(X * s, y);
      }

      float var4 = 1.0F - var2;
      if (!(var4 <= 0.01F)) {
         VertexConsumer var5 = var0.getBuffer(Rings2.sky("mote", true));

         for (int var6 = 0; var6 < 160; var6++) {
            if (!(F[var6] <= 0.0F) && !(F[var6] >= 2.4F)) {
               float var7 = 1.0F - F[var6] / 2.4F;
               float var8 = var7 * var7 * 0.24F * (0.55F + 0.75F * p[var6]) * var4;
               if (!(var8 <= 0.004F)) {
                  float var9 = 100.0F * V[var6] * (0.55F + 0.75F * (1.0F - var7));
                  SkyHelper12.m$0(
                     var5, Z[var6], w[var6], o[var6], var9, RenderHelper.m$6(-9204290, -6561793, p[var6]), var8
                  );
               }
            }
         }

         var0.draw();
         if (f) {
            float var10 = SkyHelper.m$2(0.0F, 0.05F, X)
               * (1.0F - SkyHelper.m$2(0.95F, 1.0F, X))
               * SkyHelper.m$2(-0.12F, 0.015F, y[1]);
            if (!(var10 <= 0.01F)) {
               float var11 = k_float();
               float var12 = Math.max(0.0F, var11);
               b(var12);
               SkyHelper9.m$2(y, e, n, C, 0.07F, E, var12, S);
               SkyHelper15.render(var0, E, var12, var10 * var4 * (1.0F + Math.min(0.0F, var11) * 2.5F));
               SkyHelper9.render(var0, k(), var10 * var4, E, var12);
            }
         }
      }
   }

   private static Identifier k() {
      ClientPlayerEntity var0 = MinecraftClient.getInstance().player;
      return var0 == null ? null : var0.getSkin().body().texturePath();
   }

   private static void b(float var0) {
      float var2 = X * s;
      X(var2, y);
      k(var2, C);
      float var3 = 0.13F * (float)Math.sin(E * 0.47F) + 0.1F * var0;
      int var4 = 0;

      while (var4 < 3) {
         C[var4] = C[var4] + y[var4] * var3;
         var4++;
         if (false) {
            break;
         }
      }

      SkyHelper12.m$1(C);
      if (var0 > 0.05F) {
         float var9 = 2.5E-4F * var0;
         y[0] = y[0] + var9 * (float)Math.sin(E * 41.0F);
         y[1] = y[1] + var9 * (float)Math.sin(E * 33.0F + 1.7F);
         y[2] = y[2] + var9 * (float)Math.sin(E * 37.0F + 0.4F);
         SkyHelper12.m$1(y);
      }

      float var10 = y[0] * C[0] + y[1] * C[1] + y[2] * C[2];

      for (int var5 = 0; var5 < 3; var5++) {
         n[var5] = -y[var5] + C[var5] * var10;
      }

      SkyHelper12.m$1(n);
      k(n, C, e);
      float var11 = 0.3F * (float)Math.sin(E * 0.52F) + 0.18F * var0;
      float var6 = (float)Math.cos(var11);
      float var7 = (float)Math.sin(var11);

      for (int var8 = 0; var8 < 3; var8++) {
         n[var8] = n[var8] * var6 + e[var8] * var7;
      }

      k(n, C, e);
   }

   private static void k(float[] var0, float[] var1, float[] var2) {
      var2[0] = var0[1] * var1[2] - var0[2] * var1[1];
      var2[1] = var0[2] * var1[0] - var0[0] * var1[2];
      var2[2] = var0[0] * var1[1] - var0[1] * var1[0];
      SkyHelper12.m$1(var2);
   }

   private static void X(float var0) {
      E += var0;
      if (E > 3600.0F) {
         E -= 3600.0F;
      }

      for (int var2 = 0; var2 < 160; var2++) {
         if (F[var2] > 0.0F) {
            F[var2] = F[var2] + var0;
         }
      }

      if (!f) {
         B -= var0;
         if (B <= 0.0F) {
            k_void();
         }
      } else {
         x -= var0;
         if (!i && x <= 0.0F) {
            i = true;
            q = 0.0F;
            b = 1.5F + 1.1F * a.nextFloat();
         }

         if (i) {
            q += var0;
            if (q >= b) {
               i = false;
               x = 4.0F + 5.0F * a.nextFloat();
            }
         }

         float var5 = Math.max(0.0F, k_float());
         k(var0);
         X += 0.028F * (1.0F + 2.8F * var5) * var0;
         if (X >= 1.0F) {
            f = false;
            B = 11.0F + 17.0F * a.nextFloat();
         } else {
            K += var0;
            float var3 = 0.03F * (1.0F - 0.45F * var5);

            while (K >= var3) {
               K -= var3;
               float var4 = X - 0.028F * (1.0F + 2.8F * var5) * K;
               k(var5, 0.0F, var4);
               if (var5 > 0.45F) {
                  k(var5, 0.002F, var4);
               }
            }
         }
      }
   }

   private static float k_float() {
      if (!i) {
         return 0.0F;
      } else {
         float var0 = q / b;
         if (var0 < 0.2F) {
            return -0.2F * (float)Math.sin(Math.PI * (var0 / 0.2F));
         } else if (var0 < 0.34F) {
            float var2 = (var0 - 0.2F) / 0.14F;
            return 1.16F * var2 * var2 * (3.0F - 2.0F * var2);
         } else if (var0 < 0.7F) {
            return 1.05F + 0.05F * (float)Math.sin(E * 26.0F);
         } else {
            float var1 = (var0 - 0.7F) / 0.3F;
            return (1.0F - var1) * (1.0F - var1);
         }
      }
   }

   private static void k(float var0) {
      label30: {
         if (i) {
            h = 0.0F;
            m = 0.0F;
            L = 2.5F + 3.0F * a.nextFloat();
            if (true) {
               break label30;
            }
         }

         if (h > 0.0F) {
            m -= var0;
            if (!(m <= 0.0F)) {
               break label30;
            }

            h = 0.0F;
            L = 5.0F + 8.0F * a.nextFloat();
            if (true) {
               break label30;
            }
         }

         L -= var0;
         if (L <= 0.0F) {
            h = 1.0F;
            m = 2.5F + 2.5F * a.nextFloat();
         }
      }

      float var2 = h > S ? 1.6F : 3.8F;
      S = S + Math.clamp(h - S, -var2 * var0, var2 * var0);
      S = Math.clamp(S, 0.0F, 1.0F);
   }

   private static void k(float var0, float var1, float var2) {
      X(var2 * s, y);
      k(var2 * s, z);
      float var3 = y[0] - z[0] * 0.07F * 1.7F;
      float var4 = y[1] - z[1] * 0.07F * 1.7F;
      float var5 = y[2] - z[2] * 0.07F * 1.7F;
      if (var1 > 0.0F) {
         var3 += (a.nextFloat() * 2.0F - 1.0F) * var1;
         var4 += (a.nextFloat() * 2.0F - 1.0F) * var1;
         var5 += (a.nextFloat() * 2.0F - 1.0F) * var1;
         float var6 = (float)Math.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
         var3 /= var6;
         var4 /= var6;
         var5 /= var6;
      }

      float var10 = (float)Math.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
      Z[U] = var3 / var10;
      w[U] = var4 / var10;
      o[U] = var5 / var10;
      F[U] = 1.0E-4F;
      p[U] = var0;
      V[U] = var1 > 0.0F ? 0.005F : 0.008F;
      U = (U + 1) % 160;
   }

   private static void X(float var0, float[] var1) {
      float var2 = (float)Math.cos(var0);
      float var3 = (float)Math.sin(var0);
      var1[0] = I * var2 + R * var3;
      var1[1] = l * var2 + W * var3;
      var1[2] = v * var2 + r * var3;
   }

   private static void k(float var0, float[] var1) {
      float var2 = (float)Math.cos(var0);
      float var3 = (float)Math.sin(var0);
      var1[0] = -I * var3 + R * var2;
      var1[1] = -l * var3 + W * var2;
      var1[2] = -v * var3 + r * var2;
   }

   private static void k_void() {
      float var0 = -0.05F + 0.3F * a.nextFloat();
      float var1 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var0 * var0));
      float var2 = a.nextFloat() * (float) (Math.PI * 2);
      I = var1 * (float)Math.cos(var2);
      l = var0;
      v = var1 * (float)Math.sin(var2);
      float var3 = a.nextFloat() * 2.0F - 1.0F;
      float var4 = 0.55F + 0.45F * a.nextFloat();
      float var5 = a.nextFloat() * 2.0F - 1.0F;
      float var6 = var3 * I + var4 * l + var5 * v;
      var3 -= I * var6;
      var4 -= l * var6;
      var5 -= v * var6;
      float var7 = (float)Math.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
      if (var7 < 1.0E-4F) {
         B = 1.0F;
      } else {
         R = var3 / var7;
         W = var4 / var7;
         r = var5 / var7;
         s = 1.9F + 0.8F * a.nextFloat();
         X = 0.0F;
         E = 0.0F;
         f = true;
         i = false;
         x = 1.8F + 2.5F * a.nextFloat();
         K = 0.0F;
         S = 0.0F;
         h = 0.0F;
         L = 2.5F + 3.0F * a.nextFloat();
      }
   }
}
