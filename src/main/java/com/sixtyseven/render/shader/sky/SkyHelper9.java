package com.sixtyseven.render.shader.sky;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.sixtyseven.render.RenderHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.util.Identifier;

final class SkyHelper9 {
   private static final int U = 0;
   private static final int A = 1;
   private static final int W = 2;
   private static final int J = 3;
   private static final int R = 4;
   private static final int Q = 5;
   private static final int k = 6;
   private static final int w = 7;
   private static final int b = 8;
   private static final int D = 9;
   private static final int z = 0;
   private static final int v = 1;
   private static final int K = 2;
   private static final int F = 3;
   private static final int B = 4;
   private static final int m = 5;
   private static final int O = 6;
   private static final int E = 7;
   private static final int r = -1972505;
   private static final int y = -14668741;
   private static final int x = -6312005;
   private static final int S = -5602960;
   private static final int f = -11416085;
   static final float MAIN_EXIT = -1.23F;
   static final float SIDE_EXIT = -1.12F;
   static final float SIDE_X = 0.48F;
   static final float SIDE_Y = -0.045F;
   private static final SkyHelper9.NestedLC[] s;
   private static final SkyHelper9.NestedLB[] u;
   private static final SkyHelper9.NestedLB[] a;
   private static final Comparator<SkyHelper9.NestedLB> C = (var0x, var1) -> Float.compare(var1.depth, var0x.depth);
   private static final float[][] X = new float[8][12];
   private static final float[] L = new float[3];
   private static float t;
   private static float Y;
   private static float h;
   private static float i;
   private static float e;
   private static float Z;
   private static float p;
   private static float q;
   private static float l;
   private static float I;
   private static float o;
   private static float V;
   private static float n;

   private SkyHelper9() {
   }

   static void m$2(
      float[] var0, float[] var1, float[] var2, float[] var3, float var4, float var5, float var6, float var7
   ) {
      t = var0[0];
      Y = var0[1];
      h = var0[2];
      i = var1[0];
      e = var1[1];
      Z = var1[2];
      p = var2[0];
      q = var2[1];
      l = var2[2];
      I = var3[0];
      o = var3[1];
      V = var3[2];
      n = var4;
      int var10 = 0;
      boolean var8 = false;

      while (var10 < X.length) {
         k(var10, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
         var10++;
         if (var8) {
            break;
         }
      }

      float var15 = 0.035F * (float)Math.sin(var5 * 1.9F) * (0.35F + var6);
      float var11 = 0.03F * (float)Math.sin(var5 * 1.4F + 0.6F) * (0.35F + var6);
      k(1, 0.0F, 0.0F, -0.9F, var15, var11, 0.0F, 0.0F, 0.0F, 0.0F);
      k(6, -0.48F, -0.045F, -0.88F, var15 * 0.7F, -var11, 0.0F, 0.0F, 0.0F, 0.0F);
      k(7, 0.48F, -0.045F, -0.88F, var15 * 0.7F, var11, 0.0F, 0.0F, 0.0F, 0.0F);
      k(2, -0.48F, -0.07F, -0.82F, 0.075F * (float)Math.sin(var5 * 1.3F) + 0.12F * var6, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      k(3, 0.48F, -0.07F, -0.82F, -0.075F * (float)Math.sin(var5 * 1.3F) + 0.12F * var6, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      float var12 = var7 * var7 * (3.0F - 2.0F * var7);
      k(4, 0.0F, 0.3F, -0.098F, -1.22F * var12, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      float var13 = 0.42F * (float)Math.sin(var5 * 0.85F) * var12;
      k(5, 0.0F, 0.0F, 0.0F, -0.75F, var13, 0.0F, 0.0F, 0.235F + 0.195F * var12, 0.245F);
   }

   static void m$1(int var0, float var1, float[] var2) {
      m$0(var0, var1, 0.0F, 0.0F, var2);
   }

   static void m$0(int var0, float var1, float var2, float var3, float[] var4) {
      int var5 = var0 == 0 ? 1 : (var0 == 1 ? 6 : 7);
      float var6 = var0 == 0 ? 0.0F : (var0 == 1 ? -0.48F : 0.48F);
      float var7 = var0 == 0 ? 0.0F : -0.045F;
      float var8 = (var0 == 0 ? -1.23F : -1.12F) - var1;
      k(X[var5], var6 + var2, var7 + var3, var8, L);
      var4[0] = t + n * (L[0] * i + L[1] * p + L[2] * I);
      var4[1] = Y + n * (L[0] * e + L[1] * q + L[2] * o);
      var4[2] = h + n * (L[0] * Z + L[1] * l + L[2] * V);
   }

   static void render(Immediate var0, Identifier var1, float var2, float var3, float var4) {
      for (SkyHelper9.NestedLC var9 : s) {
         float[] var10 = X[var9.part];
         k(var10, var9.x, var9.y, var9.z, L);
         var9.height = L[1];
         var9.wx = (t + n * (L[0] * i + L[1] * p + L[2] * I)) * 100.0F;
         var9.wy = (Y + n * (L[0] * e + L[1] * q + L[2] * o)) * 100.0F;
         var9.wz = (h + n * (L[0] * Z + L[1] * l + L[2] * V)) * 100.0F;
         float var11 = var10[0] * var9.nx + var10[1] * var9.ny + var10[2] * var9.nz;
         float var12 = var10[3] * var9.nx + var10[4] * var9.ny + var10[5] * var9.nz;
         float var13 = var10[6] * var9.nx + var10[7] * var9.ny + var10[8] * var9.nz;
         var9.wnx = var11 * i + var12 * p + var13 * I;
         var9.wny = var11 * e + var12 * q + var13 * o;
         var9.wnz = var11 * Z + var12 * l + var13 * V;
         if (false) {
            break;
         }
      }

      int var26 = 0;

      for (SkyHelper9.NestedLB var33 : u) {
         if (var33.a.material != 7 || var1 != null) {
            SkyHelper9.NestedLC var35 = var33.a;
            SkyHelper9.NestedLC var38 = var33.b;
            SkyHelper9.NestedLC var40 = var33.c;
            float var14 = var38.wx - var35.wx;
            float var15 = var38.wy - var35.wy;
            float var16 = var38.wz - var35.wz;
            float var17 = var40.wx - var35.wx;
            float var18 = var40.wy - var35.wy;
            float var19 = var40.wz - var35.wz;
            if (var35.material == 4
               || !(
                  (var15 * var19 - var16 * var18) * var35.wx
                        + (var16 * var17 - var14 * var19) * var35.wy
                        + (var14 * var18 - var15 * var17) * var35.wz
                     >= 0.0F
               )) {
               float var20 = (var35.wx + var38.wx + var40.wx) / 3.0F;
               float var21 = (var35.wy + var38.wy + var40.wy) / 3.0F;
               float var22 = (var35.wz + var38.wz + var40.wz) / 3.0F;
               var33.depth = var20 * var20 + var21 * var21 + var22 * var22;
               a[var26++] = var33;
            }
         }
      }

      int var28 = Math.round(var3 % (float) (Math.PI * 2) * 4096.0F);
      int var30 = Math.round(Math.clamp(var4, 0.0F, 1.2F) * 16384.0F);
      int var32 = RenderHelper.m$6(SkyHelper.m$4(), -2365198, 0.24F);
      GpuTextureView var34 = SkyHelper14.m$0();

      try {
         VertexConsumer var36 = var0.getBuffer(Rings2.m$5(var1, false));
         int var39 = 0;

         for (int var41 = 0; var41 < var26; var41++) {
            SkyHelper9.NestedLB var43 = a[var41];
            if (var43.a.material == 4) {
               a[var39++] = var43;
            } else {
               k(var36, var43.a, var2, var28, var30, var32);
               k(var36, var43.b, var2, var28, var30, var32);
               k(var36, var43.c, var2, var28, var30, var32);
            }
         }

         var0.draw();
         Arrays.sort(a, 0, var39, C);
         var36 = var0.getBuffer(Rings2.m$5(var1, true));
         int var42 = 0;

         while (var42 < var39) {
            SkyHelper9.NestedLB var44 = a[var42];
            k(var36, var44.a, var2, var28, var30, var32);
            k(var36, var44.b, var2, var28, var30, var32);
            k(var36, var44.c, var2, var28, var30, var32);
            var42++;
            if (false) {
               break;
            }
         }

         var0.draw();
      } finally {
         RenderSystem.outputDepthTextureOverride = var34;
      }
   }

   private static void k(VertexConsumer var0, SkyHelper9.NestedLC var1, float var2, int var3, int var4, int var5) {
      int var6 = var1.material == 3 ? var5 : var1.colour;
      var0.vertex(var1.wx, var1.wy, var1.wz)
         .color(RenderHelper.m$e(var6, var2))
         .texture(var1.u, var1.v)
         .overlay(var1.material, Math.round(var1.height * 8192.0F))
         .light(var3, var4)
         .normal(var1.wnx, var1.wny, var1.wnz);
   }

   private static void k(
      int var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      float var10 = (float)Math.cos(var4);
      float var11 = (float)Math.sin(var4);
      float var12 = (float)Math.cos(var5);
      float var13 = (float)Math.sin(var5);
      float var14 = (float)Math.cos(var6);
      float var15 = (float)Math.sin(var6);
      float[] var16 = X[var0];
      var16[0] = var14 * var12;
      var16[1] = var14 * var13 * var11 - var15 * var10;
      var16[2] = var14 * var13 * var10 + var15 * var11;
      var16[3] = var15 * var12;
      var16[4] = var15 * var13 * var11 + var14 * var10;
      var16[5] = var15 * var13 * var10 - var14 * var11;
      var16[6] = -var13;
      var16[7] = var12 * var11;
      var16[8] = var12 * var10;
      var16[9] = var1 + var7 - var16[0] * var1 - var16[1] * var2 - var16[2] * var3;
      var16[10] = var2 + var8 - var16[3] * var1 - var16[4] * var2 - var16[5] * var3;
      var16[11] = var3 + var9 - var16[6] * var1 - var16[7] * var2 - var16[8] * var3;
   }

   private static void k(float[] var0, float var1, float var2, float var3, float[] var4) {
      var4[0] = var0[0] * var1 + var0[1] * var2 + var0[2] * var3 + var0[9];
      var4[1] = var0[3] * var1 + var0[4] * var2 + var0[5] * var3 + var0[10];
      var4[2] = var0[6] * var1 + var0[7] * var2 + var0[8] * var3 + var0[11];
   }

   static {
      SkyHelper9.NestedLA var0 = new SkyHelper9.NestedLA();
      var0.m$6(
         0.0F,
         0.0F,
         new float[]{
            -0.88F,
            0.22F,
            -0.8F,
            0.27F,
            -0.67F,
            0.294F,
            -0.4F,
            0.3F,
            0.16F,
            0.3F,
            0.48F,
            0.29F,
            0.65F,
            0.265F,
            0.8F,
            0.232F,
            0.95F,
            0.193F,
            1.1F,
            0.15F,
            1.23F,
            0.108F,
            1.34F,
            0.069F,
            1.43F,
            0.035F,
            1.49F,
            0.001F
         },
         64,
         0,
         -1972505,
         0,
         false,
         true
      );
      var0.m$0(0.0F, 0.0F, -0.66F, -0.62F, 0.302F, 3, -1972505, 0);
      var0.m$0(0.0F, 0.0F, 0.49F, 0.525F, 0.289F, 2, -6312005, 0);
      var0.m$0(0.0F, 0.0F, -0.79F, -0.755F, 0.281F, 2, -6312005, 0);
      var0.m$0(0.0F, 0.0F, -0.56F, -0.54F, 0.303F, 2, -6312005, 0);

      for (int var4 : new int[]{-1, 1}) {
         float var5 = var4 * 0.48F;
         var0.m$6(
            var5,
            -0.045F,
            new float[]{
               -0.9F,
               0.09F,
               -0.8F,
               0.135F,
               -0.58F,
               0.145F,
               0.02F,
               0.145F,
               0.22F,
               0.134F,
               0.36F,
               0.104F,
               0.47F,
               0.056F,
               0.53F,
               0.001F
            },
            40,
            9,
            -1972505,
            0,
            false,
            true
         );
         var0.m$0(var5, -0.045F, -0.73F, -0.64F, 0.146F, 1, -14668741, 0);
         var0.m$0(var5, -0.045F, -0.26F, -0.2F, 0.148F, 3, -1972505, 0);
         var0.m$0(var5, -0.045F, 0.035F, 0.06F, 0.145F, 2, -6312005, 0);
         var0.m$2(var5, -0.045F, -1.12F, 0.9F, 0.135F, var4 < 0 ? 6 : 7);
         float[] var6 = new float[]{
            var4 * 0.24F, -0.02F, var4 * 0.94F, -0.73F, var4 * 0.88F, -0.94F, var4 * 0.25F, -0.76F
         };
         var0.m$7(var6, -0.07F, 0.055F, 9, -1972505, 0);
         float[] var7 = new float[]{
            var4 * 0.48F, -0.82F, var4 * 0.87F, -0.94F, var4 * 0.81F, -1.055F, var4 * 0.45F, -0.94F
         };
         var0.m$7(var7, -0.068F, 0.028F, 1, -14668741, var4 < 0 ? 2 : 3);
         float[] var8 = new float[]{
            var4 * 0.75F, -0.565F, var4 * 0.93F, -0.735F, var4 * 0.89F, -0.79F, var4 * 0.73F, -0.61F
         };
         var0.m$7(var8, -0.035F, 0.008F, 3, -1972505, 0);
         var0.m$5(
            var4 * 0.895F, -0.032F, -0.77F, 0.02F, 0.02F, 0.035F, 12, 6, 8, var4 < 0 ? -41901 : -10361931, 0, false
         );
         var0.m$6(
            var5,
            0.1F,
            new float[]{-0.57F, 0.01F, -0.54F, 0.016F, 0.05F, 0.016F, 0.08F, 0.01F},
            12,
            2,
            -6312005,
            0,
            false,
            false
         );
      }

      var0.m$2(0.0F, 0.0F, -1.23F, 1.0F, 0.254F, 1);
      var0.m$6(
         0.0F, 0.0F, new float[]{-0.972F, 0.109F, -0.93F, 0.12F, -0.865F, 0.21F}, 40, 1, -14668741, 0, false, true
      );

      for (int var9 = 0; var9 < 4; var9++) {
         float var13 = (float)((Math.PI / 4) + var9 * Math.PI * 0.5);
         float var17 = (float)Math.cos(var13);
         float var21 = (float)Math.sin(var13);
         var0.m$1(var17 * 0.19F, var21 * 0.19F, -0.86F, var17 * 0.135F, var21 * 0.135F, -1.0F, 0.014F, 2, -6312005, 0);
      }

      for (int var22 : new int[]{-1, 1}) {
         var0.m$6(
            var22 * 0.226F,
            0.207F,
            new float[]{-0.57F, 0.012F, -0.52F, 0.019F, 0.29F, 0.019F, 0.34F, 0.009F},
            12,
            2,
            -6312005,
            0,
            false,
            false
         );

         for (int var25 = 0; var25 < 7; var25++) {
            float var28 = -0.71F + var25 * 0.021F;
            var0.m$7(
               new float[]{
                  var22 * 0.13F,
                  var28,
                  var22 * 0.245F,
                  var28,
                  var22 * 0.245F,
                  var28 + 0.01F,
                  var22 * 0.13F,
                  var28 + 0.01F
               },
               0.224F,
               0.014F,
               2,
               -6312005,
               0
            );
         }
      }

      for (float var23 : new float[]{-0.53F, 0.5F}) {
         for (int var26 = 0; var26 < 16; var26++) {
            var0.m$3(var26 * (float) Math.PI / 8.0F, var23, var23 < 0.0F ? 0.304F : 0.291F);
         }
      }

      var0.m$4(0.0F, 0.287F, 0.245F, 0.205F, 0.369F, 0.018F, 2, -6312005, 0);
      var0.m$4(0.0F, 0.299F, 0.245F, 0.188F, 0.351F, 0.008F, 1, -14668741, 0);
      var0.m$5(0.0F, 0.301F, 0.245F, 0.184F, 0.218F, 0.342F, 40, 12, 4, -13536613, 4, true);
      var0.m$4(0.0F, 0.302F, 0.245F, 0.185F, 0.343F, 0.01F, 2, -6312005, 4);

      for (float var24 : new float[]{0.1F, 0.4F}) {
         float var27 = (float)Math.sqrt(1.0 - Math.pow((var24 - 0.245F) / 0.342F, 2.0));

         for (int var29 = 0; var29 < 24; var29++) {
            float var30 = (float) Math.PI * var29 / 24.0F;
            float var31 = (float) Math.PI * (var29 + 1) / 24.0F;
            var0.m$1(
               0.186F * var27 * (float)Math.cos(var30),
               0.301F + 0.22F * var27 * (float)Math.sin(var30),
               var24,
               0.186F * var27 * (float)Math.cos(var31),
               0.301F + 0.22F * var27 * (float)Math.sin(var31),
               var24,
               0.006F,
               2,
               -6312005,
               4
            );
         }
      }

      var0.m$7(
         new float[]{-0.12F, -0.115F, 0.12F, -0.115F, 0.12F, -0.085F, -0.12F, -0.085F}, 0.309F, 0.028F, 2, -6312005, 0
      );
      var0.m$4(0.0F, 0.297F, -0.32F, 0.092F, 0.133F, 0.005F, 2, -6312005, 0);
      var0.m$5(0.0F, 0.304F, 0.64F, 0.038F, 0.012F, 0.015F, 16, 6, 5, -11416085, 0, false);
      var0.head(false);
      var0.head(true);
      s = var0.vertices.toArray(SkyHelper9.NestedLC[]::new);
      u = var0.faces.toArray(SkyHelper9.NestedLB[]::new);
      a = new SkyHelper9.NestedLB[u.length];
   }

   private static final class NestedLA {
      final List<SkyHelper9.NestedLC> vertices = new ArrayList<>();
      final List<SkyHelper9.NestedLB> faces = new ArrayList<>();

      SkyHelper9.NestedLC v(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         int var9,
         int var10,
         int var11
      ) {
         SkyHelper9.NestedLC var12 = new SkyHelper9.NestedLC(
            var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11
         );
         this.vertices.add(var12);
         return var12;
      }

      void m$9(SkyHelper9.NestedLC var1, SkyHelper9.NestedLC var2, SkyHelper9.NestedLC var3) {
         float var4 = var2.x - var1.x;
         float var5 = var2.y - var1.y;
         float var6 = var2.z - var1.z;
         float var7 = var3.x - var1.x;
         float var8 = var3.y - var1.y;
         float var9 = var3.z - var1.z;
         float var10 = (var5 * var9 - var6 * var8) * (var1.nx + var2.nx + var3.nx)
            + (var6 * var7 - var4 * var9) * (var1.ny + var2.ny + var3.ny)
            + (var4 * var8 - var5 * var7) * (var1.nz + var2.nz + var3.nz);
         this.faces
            .add(var10 >= 0.0F ? new SkyHelper9.NestedLB(var1, var2, var3) : new SkyHelper9.NestedLB(var1, var3, var2));
      }

      void m$8(SkyHelper9.NestedLC var1, SkyHelper9.NestedLC var2, SkyHelper9.NestedLC var3, SkyHelper9.NestedLC var4) {
         this.m$9(var1, var2, var3);
         this.m$9(var1, var3, var4);
      }

      void m$6(float var1, float var2, float[] var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
         for (int var10 = 0; var10 < var3.length / 2 - 1; var10++) {
            float var11 = var3[var10 * 2];
            float var12 = var3[var10 * 2 + 1];
            float var13 = var3[var10 * 2 + 2];
            float var14 = var3[var10 * 2 + 3];
            float var15 = (var12 - var14) / (var13 - var11);
            float var16 = var15;
            if (var9) {
               int var17 = Math.max(0, var10 - 1) * 2;
               int var18 = Math.min(var3.length / 2 - 1, var10 + 2) * 2;
               var15 = (var3[var17 + 1] - var14) / (var13 - var3[var17]);
               var16 = (var12 - var3[var18 + 1]) / (var3[var18] - var11);
            }

            float var25 = var8 ? -1.0F : 1.0F;

            for (int var26 = 0; var26 < var4; var26++) {
               float var19 = (float)(var26 * Math.PI * 2.0 / var4);
               float var20 = (float)((var26 + 1) * Math.PI * 2.0 / var4);
               float var21 = (float)Math.cos(var19);
               float var22 = (float)Math.sin(var19);
               float var23 = (float)Math.cos(var20);
               float var24 = (float)Math.sin(var20);
               this.m$8(
                  this.v(
                     var1 + var21 * var12,
                     var2 + var22 * var12,
                     var11,
                     var21 * var25,
                     var22 * var25,
                     var15 * var25,
                     (float)var26 / var4,
                     var11,
                     var5,
                     var6,
                     var7
                  ),
                  this.v(
                     var1 + var23 * var12,
                     var2 + var24 * var12,
                     var11,
                     var23 * var25,
                     var24 * var25,
                     var15 * var25,
                     (var26 + 1.0F) / var4,
                     var11,
                     var5,
                     var6,
                     var7
                  ),
                  this.v(
                     var1 + var23 * var14,
                     var2 + var24 * var14,
                     var13,
                     var23 * var25,
                     var24 * var25,
                     var16 * var25,
                     (var26 + 1.0F) / var4,
                     var13,
                     var5,
                     var6,
                     var7
                  ),
                  this.v(
                     var1 + var21 * var14,
                     var2 + var22 * var14,
                     var13,
                     var21 * var25,
                     var22 * var25,
                     var16 * var25,
                     (float)var26 / var4,
                     var13,
                     var5,
                     var6,
                     var7
                  )
               );
            }
         }
      }

      void m$0(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
         this.m$6(
            var1,
            var2,
            new float[]{var3, var5 - 0.002F, var3 + 0.004F, var5, var4 - 0.004F, var5, var4, var5 - 0.002F},
            48,
            var6,
            var7,
            var8,
            false,
            false
         );
      }

      void m$2(float var1, float var2, float var3, float var4, float var5, int var6) {
         float var7 = var3 + 0.29F * var4;
         this.m$6(
            var1,
            var2,
            new float[]{
               var3,
               var5,
               var3 + 0.035F,
               var5 * 0.98F,
               var3 + 0.1F,
               var5 * 0.8F,
               var3 + 0.18F,
               var5 * 0.55F,
               var7,
               var5 * 0.4F
            },
            48,
            6,
            -5602960,
            var6,
            false,
            true
         );
         this.m$6(
            var1,
            var2,
            new float[]{
               var3 + 0.002F,
               var5 * 0.91F,
               var3 + 0.07F,
               var5 * 0.77F,
               var3 + 0.17F,
               var5 * 0.47F,
               var7 - 0.004F,
               var5 * 0.29F
            },
            48,
            1,
            -14668741,
            var6,
            true,
            true
         );
         this.m$0(var1, var2, var3 - 0.009F, var3 + 0.017F, var5 * 1.025F, 2, -6312005, var6);

         for (int var8 = 0; var8 < 40; var8++) {
            float var9 = (float)(var8 * Math.PI * 2.0 / 40.0);
            float var10 = (float)((var8 + 1) * Math.PI * 2.0 / 40.0);
            float var11 = var5 * 0.3F;
            this.m$9(
               this.v(var1, var2, var7, 0.0F, 0.0F, -1.0F, 0.5F, 0.5F, 5, -11416085, var6),
               this.v(
                  var1 + var11 * (float)Math.cos(var9),
                  var2 + var11 * (float)Math.sin(var9),
                  var7,
                  0.0F,
                  0.0F,
                  -1.0F,
                  0.0F,
                  0.0F,
                  5,
                  -11416085,
                  var6
               ),
               this.v(
                  var1 + var11 * (float)Math.cos(var10),
                  var2 + var11 * (float)Math.sin(var10),
                  var7,
                  0.0F,
                  0.0F,
                  -1.0F,
                  1.0F,
                  0.0F,
                  5,
                  -11416085,
                  var6
               )
            );
         }
      }

      void m$5(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         int var7,
         int var8,
         int var9,
         int var10,
         int var11,
         boolean var12
      ) {
         for (int var13 = 0; var13 < var8; var13++) {
            for (int var14 = 0; var14 < var7; var14++) {
               SkyHelper9.NestedLC[] var15 = new SkyHelper9.NestedLC[4];
               int[] var16 = new int[]{0, 1, 1, 0};
               int[] var17 = new int[]{0, 0, 1, 1};

               for (int var18 = 0; var18 < 4; var18++) {
                  float var19 = (float)(var14 + var16[var18]) / var7;
                  float var20 = (float)(var13 + var17[var18]) / var8;
                  float var21 = (float)(var19 * Math.PI * 2.0);
                  float var22 = (float)(var12 ? var20 * Math.PI / 2.0 : (var20 - 0.5) * Math.PI);
                  float var23 = (float)(Math.cos(var21) * Math.cos(var22));
                  float var24 = (float)Math.sin(var22);
                  float var25 = (float)(Math.sin(var21) * Math.cos(var22));
                  var15[var18] = this.v(
                     var1 + var4 * var23,
                     var2 + var5 * var24,
                     var3 + var6 * var25,
                     var23 / var4,
                     var24 / var5,
                     var25 / var6,
                     var19,
                     var20,
                     var9,
                     var10,
                     var11
                  );
               }

               this.m$8(var15[0], var15[1], var15[2], var15[3]);
            }
         }
      }

      void m$7(float[] var1, float var2, float var3, int var4, int var5, int var6) {
         float var7 = 0.0F;
         float var8 = 0.0F;

         for (int var9 = 0; var9 < 4; var9++) {
            var7 += var1[var9 * 2] * 0.25F;
            var8 += var1[var9 * 2 + 1] * 0.25F;
         }

         SkyHelper9.NestedLC[] var16 = new SkyHelper9.NestedLC[4];
         SkyHelper9.NestedLC[] var10 = new SkyHelper9.NestedLC[4];

         for (int var11 = 0; var11 < 4; var11++) {
            float var12 = var7 + (var1[var11 * 2] - var7) * 0.96F;
            float var13 = var8 + (var1[var11 * 2 + 1] - var8) * 0.96F;
            var16[var11] = this.v(var12, var2 + var3 * 0.5F, var13, 0.0F, 1.0F, 0.0F, var12, var13, var4, var5, var6);
            var10[var11] = this.v(var12, var2 - var3 * 0.5F, var13, 0.0F, -1.0F, 0.0F, var12, var13, var4, var5, var6);
         }

         this.m$8(var16[0], var16[1], var16[2], var16[3]);
         this.m$8(var10[0], var10[1], var10[2], var10[3]);

         for (int var17 = 0; var17 < 4; var17++) {
            int var18 = (var17 + 1) % 4;
            float var19 = -(var1[var18 * 2 + 1] - var1[var17 * 2 + 1]);
            float var14 = var1[var18 * 2] - var1[var17 * 2];
            if (var19 * ((var1[var17 * 2] + var1[var18 * 2]) * 0.5F - var7)
                  + var14 * ((var1[var17 * 2 + 1] + var1[var18 * 2 + 1]) * 0.5F - var8)
               < 0.0F) {
               var19 = -var19;
               var14 = -var14;
            }

            float var15 = (float)Math.sqrt(var19 * var19 + var14 * var14) * 0.38F;
            this.m$8(
               this.v(var16[var17].x, var16[var17].y, var16[var17].z, var19, var15, var14, 0.0F, 0.0F, var4, var5, var6),
               this.v(var16[var18].x, var16[var18].y, var16[var18].z, var19, var15, var14, 1.0F, 0.0F, var4, var5, var6),
               this.v(var1[var18 * 2], var2, var1[var18 * 2 + 1], var19, var15, var14, 1.0F, 1.0F, var4, var5, var6),
               this.v(var1[var17 * 2], var2, var1[var17 * 2 + 1], var19, var15, var14, 0.0F, 1.0F, var4, var5, var6)
            );
            this.m$8(
               this.v(var1[var17 * 2], var2, var1[var17 * 2 + 1], var19, -var15, var14, 0.0F, 0.0F, var4, var5, var6),
               this.v(var1[var18 * 2], var2, var1[var18 * 2 + 1], var19, -var15, var14, 1.0F, 0.0F, var4, var5, var6),
               this.v(
                  var10[var18].x, var10[var18].y, var10[var18].z, var19, -var15, var14, 1.0F, 1.0F, var4, var5, var6
               ),
               this.v(
                  var10[var17].x, var10[var17].y, var10[var17].z, var19, -var15, var14, 0.0F, 1.0F, var4, var5, var6
               )
            );
         }
      }

      void m$4(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
         for (int var10 = 0; var10 < 64; var10++) {
            float var11 = (float)(var10 * Math.PI * 2.0 / 64.0);
            float var12 = (float)((var10 + 1) * Math.PI * 2.0 / 64.0);
            this.m$1(
               var1 + var4 * (float)Math.cos(var11),
               var2,
               var3 + var5 * (float)Math.sin(var11),
               var1 + var4 * (float)Math.cos(var12),
               var2,
               var3 + var5 * (float)Math.sin(var12),
               var6,
               var7,
               var8,
               var9
            );
         }
      }

      void m$1(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         int var8,
         int var9,
         int var10
      ) {
         float var11 = var4 - var1;
         float var12 = var5 - var2;
         float var13 = var6 - var3;
         float var14 = (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
         var11 /= var14;
         var12 /= var14;
         var13 /= var14;
         float var15 = -var13;
         float var16 = 0.0F;
         float var17 = var11;
         float var18 = (float)Math.sqrt(var15 * var15 + var11 * var11);
         if (var18 < 0.001F) {
            var15 = 1.0F;
            var17 = 0.0F;
            var18 = 1.0F;
         }

         var15 /= var18;
         var17 /= var18;
         float var19 = var12 * var17 - var13 * var16;
         float var20 = var13 * var15 - var11 * var17;
         float var21 = var11 * var16 - var12 * var15;

         for (int var22 = 0; var22 < 6; var22++) {
            SkyHelper9.NestedLC[] var23 = new SkyHelper9.NestedLC[4];

            for (int var24 = 0; var24 < 4; var24++) {
               float var25 = (float)((var22 + (var24 != 1 && var24 != 2 ? 0 : 1)) * Math.PI / 3.0);
               float var26 = (float)Math.cos(var25);
               float var27 = (float)Math.sin(var25);
               float var28 = var15 * var26 + var19 * var27;
               float var29 = var16 * var26 + var20 * var27;
               float var30 = var17 * var26 + var21 * var27;
               boolean var31 = var24 >= 2;
               var23[var24] = this.v(
                  (var31 ? var4 : var1) + var28 * var7,
                  (var31 ? var5 : var2) + var29 * var7,
                  (var31 ? var6 : var3) + var30 * var7,
                  var28,
                  var29,
                  var30,
                  var22 / 6.0F,
                  var31 ? 1.0F : 0.0F,
                  var8,
                  var9,
                  var10
               );
            }

            this.m$8(var23[0], var23[1], var23[2], var23[3]);
         }
      }

      void m$3(float var1, float var2, float var3) {
         float var4 = (float)Math.cos(var1);
         float var5 = (float)Math.sin(var1);
         float var6 = var4 * var3;
         float var7 = var5 * var3;

         for (int var8 = 0; var8 < 6; var8++) {
            float var9 = (float)(var8 * Math.PI / 3.0);
            float var10 = (float)((var8 + 1) * Math.PI / 3.0);
            this.m$9(
               this.v(var6, var7, var2, var4, var5, 0.0F, 0.0F, 0.0F, 2, -6312005, 0),
               this.v(
                  var6 - var5 * 0.01F * (float)Math.cos(var9),
                  var7 + var4 * 0.01F * (float)Math.cos(var9),
                  var2 + 0.01F * (float)Math.sin(var9),
                  var4,
                  var5,
                  0.0F,
                  0.0F,
                  0.0F,
                  2,
                  -6312005,
                  0
               ),
               this.v(
                  var6 - var5 * 0.01F * (float)Math.cos(var10),
                  var7 + var4 * 0.01F * (float)Math.cos(var10),
                  var2 + 0.01F * (float)Math.sin(var10),
                  var4,
                  var5,
                  0.0F,
                  0.0F,
                  0.0F,
                  2,
                  -6312005,
                  0
               )
            );
         }
      }

      void head(boolean var1) {
         float var2 = var1 ? 0.087F : 0.081F;
         float var3 = var1 ? 32.0F : 0.0F;
         float[][] var4 = new float[][]{
            {-1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F},
            {1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F},
            {-1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F},
            {1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F},
            {-1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F},
            {-1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F}
         };
         float[][] var5 = new float[][]{
            {0.0F, 0.0F, 1.0F},
            {1.0F, 0.0F, 0.0F},
            {-1.0F, 0.0F, 0.0F},
            {0.0F, 0.0F, -1.0F},
            {0.0F, 1.0F, 0.0F},
            {0.0F, -1.0F, 0.0F}
         };
         float[][] var6 = new float[][]{
            {8.0F, 8.0F, 16.0F, 16.0F},
            {0.0F, 8.0F, 8.0F, 16.0F},
            {16.0F, 8.0F, 24.0F, 16.0F},
            {24.0F, 8.0F, 32.0F, 16.0F},
            {8.0F, 0.0F, 16.0F, 8.0F},
            {16.0F, 0.0F, 24.0F, 8.0F}
         };

         for (int var7 = 0; var7 < 6; var7++) {
            SkyHelper9.NestedLC[] var8 = new SkyHelper9.NestedLC[4];

            for (int var9 = 0; var9 < 4; var9++) {
               var8[var9] = this.v(
                  var4[var7][var9 * 3] * var2,
                  var4[var7][var9 * 3 + 1] * var2,
                  var4[var7][var9 * 3 + 2] * var2,
                  var5[var7][0],
                  var5[var7][1],
                  var5[var7][2],
                  (var6[var7][var9 < 2 ? 0 : 2] + var3) / 64.0F,
                  var6[var7][var9 != 0 && var9 != 3 ? 3 : 1] / 64.0F,
                  7,
                  -1,
                  5
               );
            }

            this.m$8(var8[0], var8[1], var8[2], var8[3]);
         }
      }
   }

   private static final class NestedLB {
      final SkyHelper9.NestedLC a;
      final SkyHelper9.NestedLC b;
      final SkyHelper9.NestedLC c;
      float depth;

      NestedLB(SkyHelper9.NestedLC var1, SkyHelper9.NestedLC var2, SkyHelper9.NestedLC var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }
   }

   private static final class NestedLC {
      final float x;
      final float y;
      final float z;
      final float nx;
      final float ny;
      final float nz;
      final float u;
      final float v;
      final int material;
      final int colour;
      final int part;
      float wx;
      float wy;
      float wz;
      float wnx;
      float wny;
      float wnz;
      float height;

      NestedLC(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         int var9,
         int var10,
         int var11
      ) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         float var12 = (float)Math.sqrt(var4 * var4 + var5 * var5 + var6 * var6);
         this.nx = var4 / var12;
         this.ny = var5 / var12;
         this.nz = var6 / var12;
         this.u = var7;
         this.v = var8;
         this.material = var9;
         this.colour = var10;
         this.part = var11;
      }
   }
}
