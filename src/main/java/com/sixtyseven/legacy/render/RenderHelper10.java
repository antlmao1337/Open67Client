package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.render.util.UtilHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector4f;

public final class RenderHelper10 {
   private static final int o = 512;
   private static final int t = 48;
   private static final int w = 262144;
   private static final int y = 18;
   private static final long s = 262143L;
   private static final long q = 1152921504606846976L;
   private static final float k = 0.9F;
   private static final float m = 2.5F;
   private static final float K = 0.22F;
   private static final float f = 1.8F;
   private static final float F = 2.0F;
   private static final float X = 0.2F;
   private static final float B = 16.0F;
   private static final float L = 24.0F;
   private static final float O = 8.0F;
   private static final float V = 0.15F;
   private static final float D = 0.05F;
   private static final float u = 0.05F;
   private static final float x = 0.04F;
   private static double[] E = new double[1024];
   private static double[] a = new double[1024];
   private static double[] A = new double[1024];
   private static int[] I = new int[1024];
   private static float[] h = new float[1024];
   private static float[] n = new float[1024];
   private static boolean[] C = new boolean[1024];
   private static long[] Z = new long[1024];
   private static final Vector4f l = new Vector4f();
   private static int r;
   public static volatile boolean recording;
   private static volatile List<RenderHelper10.WorldXData> b = List.of();

   private RenderHelper10() {
   }

   public static List<RenderHelper10.WorldXData> m$2() {
      return b;
   }

   public static void m$1() {
      r = 0;
      if (recording) {
         b = List.of();
      }
   }

   public static void add(double var0, double var2, double var4, int var6, float var7, float var8) {
      k(var0, var2, var4, var6, var7, var8, false);
   }

   public static void m$0(double var0, double var2, double var4, int var6, float var7, float var8) {
      k(var0, var2, var4, var6, var7, var8, true);
   }

   private static void k(double var0, double var2, double var4, int var6, float var7, float var8, boolean var9) {
      if (r < 262144 && var6 >>> 24 != 0 && Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4)) {
         if (r == E.length) {
            k();
         }

         E[r] = var0;
         a[r] = var2;
         A[r] = var4;
         I[r] = var6;
         h[r] = var7;
         n[r] = var8;
         C[r] = var9;
         r++;
      }
   }

   private static void k() {
      int var0 = E.length * 2;
      E = Arrays.copyOf(E, var0);
      a = Arrays.copyOf(a, var0);
      A = Arrays.copyOf(A, var0);
      I = Arrays.copyOf(I, var0);
      h = Arrays.copyOf(h, var0);
      n = Arrays.copyOf(n, var0);
      C = Arrays.copyOf(C, var0);
      Z = new long[var0];
   }

   public static boolean m$3(MinecraftClient var0) {
      return r > 0
         && RenderHelper5.m$1()
         && var0.player != null
         && var0.world != null
         && (var0.currentScreen == null || var0.currentScreen instanceof ChatScreen);
   }

   private static int k(Vec3d var0) {
      int var2 = 0;

      for (int var3 = 0; var3 < r; var3++) {
         double var4 = E[var3] - var0.x;
         double var6 = a[var3] - var0.y;
         double var8 = A[var3] - var0.z;
         double var10 = var4 * var4 + var6 * var6 + var8 * var8;
         float var12 = n[var3];
         if (!(var12 > 0.0F) || !(var10 >= (double)var12 * var12)) {
            Z[var2++] = (C[var3] ? 0L : 1152921504606846976L)
               | (long)Float.floatToRawIntBits((float)var10) << 18
               | var3;
         }
      }

      if (var2 > 512) {
         Arrays.sort(Z, 0, var2);
      }

      return var2;
   }

   public static void render(UtilHelper var0, MinecraftClient var1, float var2, float var3) {
      Vec3d var5 = RenderHelper5.m$0();
      float var6 = var2 * 0.5F;
      float var7 = var3 * 0.5F;
      float var8 = RenderHelper5.m$3();
      float var9 = RenderHelper5.m$4();
      float var10 = var8 > 1.0E-6F ? 1.0F / var8 : 0.0F;
      float var11 = var9 > 1.0E-6F ? 1.0F / var9 : 0.0F;
      int var12 = k(var5);
      int var13 = Math.min(var12, 512);
      float var14 = 1.0F / Math.max(0.01F, var0.m$4());
      ArrayList var15 = recording ? new ArrayList(var13) : null;
      var0.m$0();

      for (int var16 = 0; var16 < var13; var16++) {
         int var17 = (int)(Z[var16] & 262143L);
         double var18 = E[var17] - var5.x;
         double var20 = a[var17] - var5.y;
         double var22 = A[var17] - var5.z;
         float var24 = 1.0F;
         float var25 = n[var17];
         if (var25 > 0.0F) {
            double var26 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
            double var28 = var25 * 0.85F;
            if (var26 > var28) {
               var24 = (float)((var25 - var26) / (var25 - var28));
            }
         }

         if (var12 > 512 && var16 >= 464) {
            var24 *= (512 - var16) / 48.0F;
         }

         l.set((float)var18, (float)var20, (float)var22, 1.0F);
         l.mul(RenderHelper5.m$6());
         float var47 = l.x();
         float var27 = l.y();
         float var48 = l.z();
         l.mul(RenderHelper5.m$5());
         float var29 = 0.0F;
         float var30 = 0.0F;
         boolean var31 = false;
         if (l.w() > 0.05F) {
            float var32 = 1.0F / l.w();
            float var33 = (l.x() * var32 * 0.5F + 0.5F) * var2;
            float var34 = (1.0F - (l.y() * var32 * 0.5F + 0.5F)) * var3;
            if (var33 >= 8.0F && var33 <= var2 - 8.0F && var34 >= 8.0F && var34 <= var3 - 8.0F) {
               var29 = var33;
               var30 = var34;
               var31 = true;
            }
         }

         if (!var31) {
            float var49;
            float var51;
            label102: {
               var49 = l.x() * var2;
               var51 = -l.y() * var3;
               float var53 = (float)Math.sqrt(var49 * var49 + var51 * var51);
               if (var53 < 0.001F) {
                  var49 = 0.0F;
                  var51 = 1.0F;
                  if (true) {
                     break label102;
                  }
               }

               var49 /= var53;
               var51 /= var53;
            }

            float var35 = Float.MAX_VALUE;
            if (var49 > 0.0F) {
               var35 = Math.min(var35, (var2 - 8.0F - var6) / var49);
            } else if (var49 < 0.0F) {
               var35 = Math.min(var35, (8.0F - var6) / var49);
            }

            if (var51 > 0.0F) {
               var35 = Math.min(var35, (var3 - 8.0F - var7) / var51);
            } else if (var51 < 0.0F) {
               var35 = Math.min(var35, (8.0F - var7) / var51);
            }

            if (var35 == Float.MAX_VALUE) {
               continue;
            }

            var29 = var6 + var49 * var35;
            var30 = var7 + var51 * var35;
            float var36 = (float)Math.sqrt(var47 * var47 + var27 * var27 + var48 * var48);
            if (var36 > 1.0E-4F && var10 > 0.0F && var11 > 0.0F) {
               float var37 = Math.max(-1.0F, Math.min(1.0F, -var48 / var36));
               float var38 = (float)Math.acos(var37);
               float var39 = (var29 / var2 * 2.0F - 1.0F) * var10;
               float var40 = (1.0F - var30 / var3 * 2.0F) * var11;
               float var41 = (float)Math.atan(Math.sqrt(var39 * var39 + var40 * var40));
               float var42 = (float) Math.PI - var41;
               if (var42 > 0.001F && var38 > var41) {
                  float var43 = Math.min(1.0F, (var38 - var41) / var42);
                  float var44 = var43 * var43 * (3.0F - 2.0F * var43);
                  float var45 = 1.0F - var44 * 0.95F;
                  var29 = var6 + var49 * var35 * var45;
                  var30 = var7 + var51 * var35 * var45;
                  if (var43 > 0.96F) {
                     var24 *= (1.0F - var43) / 0.04F;
                  }
               }
            }
         }

         float var50 = var29 - var6;
         float var52 = var30 - var7;
         float var54 = (float)Math.sqrt(var50 * var50 + var52 * var52);
         var24 *= Math.min(1.0F, Math.max(0.0F, var54 / 24.0F));
         int var55 = (int)((I[var17] >>> 24) * var24);
         if (var55 > 2) {
            int var56 = I[var17] & 16777215;
            int var57 = var55 << 24 | var56;
            int var58 = (int)(var55 * 0.22F) << 24 | var56;
            float var59 = Math.max(0.9F * h[var17], var14);
            var0.m$3(var6, var7, var29, var30, var59 * 2.5F, var58);
            var0.m$3(var6, var7, var29, var30, var59, var57);
            if (var31) {
               float var60 = Math.min(Math.min(var29, var2 - var29), Math.min(var30, var3 - var30)) - 8.0F;
               int var61 = (int)(var55 * Math.min(1.0F, var60 / 16.0F));
               float var62 = 1.8F * Math.max(1.0F, h[var17]);
               var0.m$1(var29, var30, var62 * 2.0F, (int)(var61 * 0.2F) << 24 | var56);
               var0.m$1(var29, var30, var62, var61 << 24 | var56);
            }

            if (var15 != null) {
               var15.add(new RenderHelper10.WorldXData(E[var17], a[var17], A[var17], var29, var30, var31, var57));
            }
         }
      }

      var0.m$2();
      if (var15 != null) {
         b = List.copyOf(var15);
      }

      r = 0;
   }

   public record WorldXData(
      double worldX, double worldY, double worldZ, float toX, float toY, boolean onScreen, int color
   ) {
   }
}
