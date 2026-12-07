package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class Rings {
   private static final String[] c = new String[]{
      "RINGS",
      "GAS",
      "ROCK",
      "ICE",
      "CLOUDS",
      "HAZE",
      "ICE_HAZE",
      "RINGS",
      "OCEAN",
      "OCEAN_CLOUDS",
      "OCEAN_HAZE",
      "VOLCANIC",
      "VOLCANIC_HAZE"
   };
   static final String GAS = Rings.c[1];
   static final String ROCK;
   static final String ICE;
   static final String CLOUDS;
   static final String HAZE;
   static final String ICE_HAZE;
   static final String RINGS;
   static final String OCEAN;
   static final String OCEAN_CLOUDS;
   static final String OCEAN_HAZE;
   static final String VOLCANIC;
   static final String VOLCANIC_HAZE;
   static final float RING_INNER = 1.3F;
   static final float RING_OUTER = 2.18F;
   private static final float l = (float) (Math.PI * 2);
   private static final Rings.NestedLA h = new Rings.NestedLA(96, 48);
   private static final Rings.NestedLA r = new Rings.NestedLA(48, 24);
   private static final float[] n = new float[3];
   private static final float[] q = new float[3];
   private static final float[] X = new float[3];
   private static int k;
   private static int B;
   private static int O;
   private static int a;
   private static int b;

   private Rings() {
   }

   static float m$4(float[] var0, float var1) {
      return SkyHelper.m$2(-0.055F, 0.085F, var0[1]) * (1.0F - var1 * 0.65F);
   }

   private static void k(float[] var0) {
      float var1 = Math.abs(var0[1]) < 0.9F ? 0.0F : 1.0F;
      float var2 = Math.abs(var0[1]) < 0.9F ? 1.0F : 0.0F;
      n[0] = var2 * var0[2];
      n[1] = -var1 * var0[2];
      n[2] = var1 * var0[1] - var2 * var0[0];
      SkyHelper12.m$1(n);
      q[0] = var0[1] * n[2] - var0[2] * n[1];
      q[1] = var0[2] * n[0] - var0[0] * n[2];
      q[2] = var0[0] * n[1] - var0[1] * n[0];
      SkyHelper12.m$1(q);
   }

   static void m$0(float[] var0, float[] var1, float[] var2) {
      float var4 = k(var0, var1);
      int var5 = 0;

      while (var5 < 3) {
         var2[var5] = (var0[var5] - var1[var5] * var4) * 0.85F - var1[var5] * 0.65F;
         var5++;
         if (false) {
            break;
         }
      }

      SkyHelper12.m$1(var2);
   }

   private static void k(float[] var0, float[] var1, float var2, float[] var3, float var4, double var5) {
      k(var1);
      float var7 = (float)Math.cos(var2);
      float var8 = (float)Math.sin(var2);
      float var9 = k(var3, n);
      float var10 = k(var3, q);
      X[0] = var9 * var7 - var10 * var8;
      X[1] = k(var3, var1);
      X[2] = var9 * var8 + var10 * var7;
      float var11 = -k(var0, n);
      float var12 = -k(var0, var1);
      float var13 = -k(var0, q);
      float var14 = (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      k = Math.round((float)Math.atan2(var11 * var8 + var13 * var7, var11 * var7 - var13 * var8) * 8192.0F);
      B = Math.round((float)Math.asin(Math.clamp(var12 / var14, -1.0F, 1.0F)) * 8192.0F);
      O = Math.round(phase(var5, 0.025F) * 4096.0F);
      a = Math.round(phase(var5, 0.007F) * 4096.0F);
      b = RenderHelper.m$e(RenderHelper.m$6(-1, SkyHelper.m$4(), 0.055F), Math.clamp(var4, 0.0F, 1.0F));
   }

   static void m$3(
      Immediate var0,
      String var1,
      float[] var2,
      float var3,
      float[] var4,
      float var5,
      float[] var6,
      float var7,
      double var8,
      boolean var10
   ) {
      k(var2, var4, var5, var6, var7, var8);
      VertexConsumer var12 = var0.getBuffer(Rings2.m$3(var1));
      Rings.NestedLA var13 = var10 ? r : h;
      int[] var14 = var13.indices;
      int var15 = var14.length;
      int var16 = 0;

      while (true) {
         if (var16 < var15) {
            int var17 = var14[var16];
            float var18 = var13.x[var17];
            float var19 = var13.y[var17];
            if (false) {
               break;
            }

            float var20 = var13.z[var17];
            k(
               var12,
               var2[0] + var3 * (n[0] * var18 + var4[0] * var19 + q[0] * var20),
               var2[1] + var3 * (n[1] * var18 + var4[1] * var19 + q[1] * var20),
               var2[2] + var3 * (n[2] * var18 + var4[2] * var19 + q[2] * var20),
               var13.lon[var17] + var5,
               var13.lat[var17]
            );
            var16++;
            if (true) {
               continue;
            }
         }

         var0.draw();
         break;
      }
   }

   static void m$2(
      Immediate var0, float[] var1, float var2, float[] var3, float[] var4, float var5, double var6, boolean var8
   ) {
      k(var1, var3, 0.0F, var4, var5, var6);
      float var10 = (float)Math.atan2(k(var1, q), k(var1, n)) - (float) (Math.PI / 2);
      if (!var8) {
         var10 += (float) Math.PI;
      }

      VertexConsumer var11 = var0.getBuffer(Rings2.m$3("RINGS"));
      int var12 = 0;

      while (var12 < 128) {
         float var13 = var10 + (float) Math.PI * var12 / 128.0F;
         float var14 = var10 + (float) Math.PI * (var12 + 1) / 128.0F;
         k(var11, var1, var2, var13, 1.3F);
         k(var11, var1, var2, var14, 1.3F);
         k(var11, var1, var2, var14, 2.18F);
         k(var11, var1, var2, var13, 2.18F);
         var12++;
         if (false) {
            break;
         }
      }

      var0.draw();
   }

   private static void k(VertexConsumer var0, float[] var1, float var2, float var3, float var4) {
      float var5 = (float)Math.cos(var3) * var4;
      float var6 = (float)Math.sin(var3) * var4;
      k(
         var0,
         var1[0] + var2 * (n[0] * var5 + q[0] * var6),
         var1[1] + var2 * (n[1] * var5 + q[1] * var6),
         var1[2] + var2 * (n[2] * var5 + q[2] * var6),
         var3,
         var4
      );
   }

   private static void k(VertexConsumer var0, float var1, float var2, float var3, float var4, float var5) {
      var0.vertex(var1 * 100.0F, var2 * 100.0F, var3 * 100.0F)
         .color(b)
         .texture(var4, var5)
         .overlay(k, B)
         .light(O, a)
         .normal(X[0], X[1], X[2]);
   }

   static void m$1(float[] var0, float[] var1, float var2, float var3, float[] var4) {
      k(var1);
      float var6 = (float)Math.cos(var3);
      float var7 = (float)Math.sin(var3);
      int var8 = 0;

      while (var8 < 3) {
         var4[var8] = var0[var8] + (n[var8] * var6 + q[var8] * var7) * var2;
         var8++;
         if (false) {
            break;
         }
      }
   }

   static float phase(double var0, float var2) {
      return (float)(var0 * var2 % (Math.PI * 2));
   }

   private static float k(float[] var0, float[] var1) {
      return var0[0] * var1[0] + var0[1] * var1[1] + var0[2] * var1[2];
   }

   static {
      String[] var10000 = c;
      ROCK = var10000[2];
      ICE = var10000[3];
      CLOUDS = var10000[4];
      HAZE = var10000[5];
      ICE_HAZE = var10000[6];
      RINGS = var10000[7];
      OCEAN = var10000[8];
      OCEAN_CLOUDS = var10000[9];
      OCEAN_HAZE = var10000[10];
      VOLCANIC = var10000[11];
      VOLCANIC_HAZE = var10000[12];
   }

   private static final class NestedLA {
      final float[] x;
      final float[] y;
      final float[] z;
      final float[] lon;
      final float[] lat;
      final int[] indices;

      NestedLA(int var1, int var2) {
         int var3 = (var1 + 1) * (var2 + 1);
         this.x = new float[var3];
         this.y = new float[var3];
         this.z = new float[var3];
         this.lon = new float[var3];
         this.lat = new float[var3];

         for (int var4 = 0; var4 <= var2; var4++) {
            for (int var5 = 0; var5 <= var1; var5++) {
               int var6 = var4 * (var1 + 1) + var5;
               this.lon[var6] = (float) (Math.PI * 2) * var5 / var1;
               this.lat[var6] = (float) Math.PI * ((float)var4 / var2 - 0.5F);
               float var7 = (float)Math.cos(this.lat[var6]);
               this.x[var6] = var7 * (float)Math.cos(this.lon[var6]);
               this.y[var6] = (float)Math.sin(this.lat[var6]);
               this.z[var6] = var7 * (float)Math.sin(this.lon[var6]);
            }
         }

         this.indices = new int[var1 * var2 * 4];
         int var8 = 0;

         for (int var12 = 0; var12 < var2; var12++) {
            for (int var13 = 0; var13 < var1; var13++) {
               int var14 = var12 * (var1 + 1) + var13;
               this.indices[var8++] = var14;
               this.indices[var8++] = var14 + 1;
               this.indices[var8++] = var14 + var1 + 2;
               this.indices[var8++] = var14 + var1 + 1;
            }
         }
      }
   }
}
