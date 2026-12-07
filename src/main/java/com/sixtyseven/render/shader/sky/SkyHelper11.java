package com.sixtyseven.render.shader.sky;

import com.sixtyseven.module.impl.SkyModule;
import com.sixtyseven.render.RenderHelper;
import java.util.Random;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3fc;

public final class SkyHelper11 {
   private static final long O = 1734856926L;
   private static final int a = 64;
   private static final double x = 4.0;
   private static double[] F;
   private static double[] D;
   private static double[] b;
   private static float[] I;
   private static float[] E;
   private static float[] K;
   private static float[] k;
   private static float[] h;
   private static float[] o;
   private static float[] r;
   private static float[] u;
   private static float[] t;
   private static int n = -1;
   private static SkyParticleType X;
   private static long l;
   private static float m;
   private static double q;
   private static double A;
   private static double s;
   private static boolean B;

   private SkyHelper11() {
   }

   public static void m$0() {
      B = false;
   }

   private static void k(int var0) {
      F = new double[var0];
      D = new double[var0];
      b = new double[var0];
      I = new float[var0];
      E = new float[var0];
      K = new float[var0];
      k = new float[var0];
      h = new float[var0];
      o = new float[var0];
      r = new float[var0];
      u = new float[var0];
      t = new float[var0];
   }

   private static void k(int var0, double var1, double var3, double var5, float var7) {
      Random var9 = new Random(1734856926L);
      int var10 = 0;

      while (true) {
         if (var10 < var0) {
            F[var10] = var1 + (var9.nextDouble() * 2.0 - 1.0) * var7;
            D[var10] = var3 + (var9.nextDouble() * 2.0 - 1.0) * var7;
            if (false) {
               break;
            }

            b[var10] = var5 + (var9.nextDouble() * 2.0 - 1.0) * var7;
            I[var10] = var9.nextFloat() * (float) (Math.PI * 2);
            E[var10] = var9.nextFloat() * (float) (Math.PI * 2);
            K[var10] = 0.55F + 0.9F * var9.nextFloat();
            float var11 = var9.nextFloat();
            k[var10] = 0.55F + 1.1F * var11 * var11;
            h[var10] = var9.nextFloat();
            o[var10] = 0.45F + 0.55F * var9.nextFloat();
            r[var10] = var9.nextFloat() * (float) (Math.PI * 2);
            u[var10] = (var9.nextBoolean() ? 1.0F : -1.0F) * (0.35F + 0.85F * var9.nextFloat());
            t[var10] = 0.65F + 0.7F * var9.nextFloat();
            var10++;
            if (true) {
               continue;
            }
         }

         B = true;
         break;
      }
   }

   static void render(Immediate var0, Camera var1, ClientWorld var2) {
      int var3 = Math.round(SkyModule.m$3r());
      SkyParticleType var4 = SkyModule.m$5y();
      float var5 = SkyModule.m$54();
      Vec3d var6 = var1.getCameraPos();
      if (n != var3 || X != var4) {
         n = var3;
         X = var4;
         k(var3);
         B = false;
      }

      if (!B
         || Math.abs(var6.x - q) > var5 * 4.0
         || Math.abs(var6.y - A) > var5 * 4.0
         || Math.abs(var6.z - s) > var5 * 4.0) {
         k(n, var6.x, var6.y, var6.z, var5);
      }

      q = var6.x;
      A = var6.y;
      s = var6.z;
      k(var6, var2, var5);
      k(var0, var1, var6, var5);
   }

   private static void k(Vec3d var0, ClientWorld var1, float var2) {
      long var4 = System.nanoTime();
      float var6 = l == 0L ? 0.0F : (float)Math.min((var4 - l) / 1.0E9, 0.1);
      l = var4;
      m += var6;
      if (!(var6 <= 0.0F)) {
         float var7 = SkyModule.speed();
         float var8 = X.drift() * var7;
         float var9 = X.sway() * var7;
         float var10 = X.spin() * var7;
         int var11 = 64;

         for (int var12 = 0; var12 < n; var12++) {
            F[var12] = F[var12] + var9 * Math.sin(m * 0.53F * K[var12] + I[var12]) * var6;
            D[var12] = D[var12] + var8 * t[var12] * var6;
            b[var12] = b[var12] + var9 * Math.cos(m * 0.41F * K[var12] + E[var12]) * var6;
            if (var10 != 0.0F) {
               r[var12] = r[var12] + u[var12] * var10 * var6;
            }

            boolean var13 = false;
            double var14 = F[var12] - var0.x;
            double var16 = D[var12] - var0.y;
            double var18 = b[var12] - var0.z;
            if (var14 > var2 || var14 < -var2) {
               F[var12] = var0.x + k(var14, var2);
               var13 = true;
            }

            if (var16 > var2 || var16 < -var2) {
               D[var12] = var0.y + k(var16, var2);
               var13 = true;
            }

            if (var18 > var2 || var18 < -var2) {
               b[var12] = var0.z + k(var18, var2);
               var13 = true;
            }

            if (var13 && var11 > 0 && var1 != null) {
               var11--;
               k(var12, var1, var2, var0);
            }
         }
      }
   }

   private static double k(double var0, float var2) {
      double var3 = var2 * 2.0;
      return var0 - var3 * Math.floor((var0 + var2) / var3);
   }

   private static void k(int var0, ClientWorld var1, float var2, Vec3d var3) {
      if (!var1.getBlockState(BlockPos.ofFloored(F[var0], D[var0], b[var0])).isAir()) {
         double var4 = (Math.random() * 2.0 - 1.0) * var2;
         double var6 = (Math.random() * 2.0 - 1.0) * var2;
         F[var0] = var3.x + var4;
         b[var0] = var3.z + var6;
      }
   }

   private static void k(Immediate var0, Camera var1, Vec3d var2, float var3) {
      Vector3fc var5 = var1.getDiagonalPlane();
      Vector3fc var6 = var1.getVerticalPlane();
      float var7 = SkyModule.m$3t() * X.scale() * 0.5F;
      float var8 = SkyModule.m$3s();
      boolean var9 = X.spin() != 0.0F;
      int var10 = SkyHelper.m$4();
      int var11 = SkyHelper.m$3();
      float var12 = 1.1F;
      float var13 = var3 * 0.55F;
      VertexConsumer var14 = var0.getBuffer(Rings2.motes(X, SkyModule.m$6()));

      for (int var15 = 0; var15 < n; var15++) {
         float var16 = (float)(F[var15] - var2.x);
         float var17 = (float)(D[var15] - var2.y);
         float var18 = (float)(b[var15] - var2.z);
         float var19 = (float)Math.sqrt(var16 * var16 + var17 * var17 + var18 * var18);
         if (!(var19 > var3)) {
            float var20 = o[var15]
               * var8
               * SkyHelper.m$2(0.3F, var12, var19)
               * (1.0F - SkyHelper.m$2(var13, var3, var19));
            if (!(var20 <= 0.004F)) {
               float var21 = -var5.x();
               float var22 = -var5.y();
               float var23 = -var5.z();
               float var24 = var6.x();
               float var25 = var6.y();
               float var26 = var6.z();
               if (var9) {
                  float var27 = (float)Math.cos(r[var15]);
                  float var28 = (float)Math.sin(r[var15]);
                  float var29 = var21 * var27 + var24 * var28;
                  float var30 = var22 * var27 + var25 * var28;
                  float var31 = var23 * var27 + var26 * var28;
                  var24 = var24 * var27 - var21 * var28;
                  var25 = var25 * var27 - var22 * var28;
                  var26 = var26 * var27 - var23 * var28;
                  var21 = var29;
                  var22 = var30;
                  var23 = var31;
               }

               float var40 = var7 * k[var15];
               var21 *= var40;
               var22 *= var40;
               var23 *= var40;
               var24 *= var40;
               var25 *= var40;
               var26 *= var40;
               int var41 = RenderHelper.m$6(var10, var11, h[var15]);
               float var42 = Math.clamp(var20, 0.0F, 1.0F);
               int var43 = (int)(RenderHelper.m$9(var41) * var42 + 0.5F);
               int var44 = (int)(RenderHelper.m$5(var41) * var42 + 0.5F);
               int var32 = (int)(RenderHelper.m$2(var41) * var42 + 0.5F);
               int var33 = (int)(var42 * 255.0F + 0.5F);
               var14.vertex(var16 - var21 + var24, var17 - var22 + var25, var18 - var23 + var26)
                  .texture(0.0F, 0.0F)
                  .color(var43, var44, var32, var33);
               var14.vertex(var16 - var21 - var24, var17 - var22 - var25, var18 - var23 - var26)
                  .texture(0.0F, 1.0F)
                  .color(var43, var44, var32, var33);
               var14.vertex(var16 + var21 - var24, var17 + var22 - var25, var18 + var23 - var26)
                  .texture(1.0F, 1.0F)
                  .color(var43, var44, var32, var33);
               var14.vertex(var16 + var21 + var24, var17 + var22 + var25, var18 + var23 + var26)
                  .texture(1.0F, 0.0F)
                  .color(var43, var44, var32, var33);
            }
         }
      }

      var0.draw();
   }
}
