package com.sixtyseven.region;

import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class RegionHelper {
   private static final List<int[]> k = new ArrayList<>();
   private static final List<int[]> X = new ArrayList<>();

   private RegionHelper() {
   }

   public static float m$9(float var0) {
      return var0 / 36.0F;
   }

   public static float[] m$a(RegionHelper2.RegionData var0, float var1, float var2, float var3, float var4) {
      float var7 = m$9(var3);
      int[] var8 = var0.cells();
      float var9 = var4 / 2.0F;
      float var10 = var1 + var8[0] * var7 + (var8[0] == 0 ? 0.0F : var9);
      float var11 = var2 + var8[1] * var7 + (var8[1] == 0 ? 0.0F : var9);
      float var12 = var1 + var8[2] * var7 - (var8[2] == 36 ? 0.0F : var9);
      float var13 = var2 + var8[3] * var7 - (var8[3] == 36 ? 0.0F : var9);
      return new float[]{var10, var11, var12 - var10, var13 - var11};
   }

   public static void m$b(
      RenderHelper2 var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      RegionHelper.CallbackLC var7
   ) {
      for (RegionHelper2.RegionData var10 : RegionHelper2.m$0()) {
         float var11 = var7.fill(var10);
         if (!(var11 <= 0.004F)) {
            m$3(
               var0,
               var10,
               var1,
               var2,
               var3,
               var4,
               var5,
               var6,
               RenderHelper.m$e(var10.region().color, Math.min(1.0F, var11))
            );
         }
      }
   }

   public static void m$3(
      RenderHelper2 var0,
      RegionHelper2.RegionData var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8
   ) {
      float[] var9 = m$a(var1, var2, var3, var4, var5);
      int[] var10 = var1.cells();
      byte var11 = 36;
      float var12 = Math.min(var6, Math.min(var9[2], var9[3]) / 2.0F);
      float var13 = var10[0] == 0 && var10[1] == 0 ? var7 : var12;
      float var14 = var10[2] == var11 && var10[1] == 0 ? var7 : var12;
      float var15 = var10[2] == var11 && var10[3] == var11 ? var7 : var12;
      float var16 = var10[0] == 0 && var10[3] == var11 ? var7 : var12;
      var0.m$p(var9[0], var9[1], var9[2], var9[3], var13, var14, var15, var16, var8);
   }

   public static void m$1(RenderHelper2 var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      float var7 = m$9(var3);
      k(var0, k, var1, var2, var7, var4, var5);
      k(var0, X, var1, var2, var7, var4, var6);
   }

   private static void k(RenderHelper2 var0, List<int[]> var1, float var2, float var3, float var4, float var5, int var6) {
      for (int[] var9 : var1) {
         if (var9[0] == 1) {
            float var10 = var0.m$z(var2 + var9[1] * var4 - var5 / 2.0F);
            var0.m$p(var10, var3 + var9[2] * var4, var5, (var9[3] - var9[2]) * var4, 0.0F, var6);
            if (true) {
               continue;
            }
         }

         float var11 = var0.m$10(var3 + var9[1] * var4 - var5 / 2.0F);
         var0.m$p(var2 + var9[2] * var4, var11, (var9[3] - var9[2]) * var4, var5, 0.0F, var6);
      }
   }

   private static void k(int var0, boolean var1) {
      int var2 = 0;
      int var3 = k(var0, 0, var1);

      for (int var4 = 1; var4 <= 36; var4++) {
         int var5 = var4 < 36 ? k(var0, var4, var1) : -1;
         if (var5 != var3) {
            if (var3 == 2) {
               X.add(new int[]{var1 ? 1 : 0, var0, var2, var4});
            } else if (var3 == 1) {
               k.add(new int[]{var1 ? 1 : 0, var0, var2, var4});
            }

            var3 = var5;
            var2 = var4;
         }
      }
   }

   private static int k(int var0, int var1, boolean var2) {
      int var3 = var2 ? RegionHelper2.id(var0 - 1, var1) : RegionHelper2.id(var1, var0 - 1);
      int var4 = var2 ? RegionHelper2.id(var0, var1) : RegionHelper2.id(var1, var0);
      if (var3 / 1000 == var4 / 1000 && var3 < 0 == var4 < 0) {
         return var3 != var4 ? 1 : 0;
      } else {
         return 2;
      }
   }

   public static void m$6(
      RenderHelper2 var0,
      RegionHelper2.RegionData var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8
   ) {
      float[] var9 = m$a(var1, var2, var3, var4, var5);
      float var10 = Math.min(var6, Math.min(var9[2], var9[3]) / 2.0F);
      var0.m$12(var9[0], var9[1], var9[2], var9[3], var10, var7, var8);
   }

   public static void m$5(
      RenderHelper2 var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      RegionHelper.CallbackLB var7
   ) {
      m$5(var0, var1, var2, var3, var4, var5, var6, var7, 0);
   }

   public static void m$5(
      RenderHelper2 var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      RegionHelper.CallbackLB var7,
      int var8
   ) {
      InvalidFont var10 = InterRegular.SEMIBOLD;
      float var11 = m$9(var3);
      float var12 = var11 * 1.32F * var5;
      float var13 = var0.width(var10, "00", 1.0F, true);

      for (RegionHelper2.RegionData var15 : RegionHelper2.m$0()) {
         int var16 = var7.color(var15);
         if (var16 != 0) {
            float[] var17 = m$a(var15, var1, var2, var3, var4);
            String var18 = String.valueOf(var15.number());
            float var19 = Math.min(var12, (var17[2] - Math.max(1.2F, var11 * 0.3F)) / var13);
            var19 = Math.min(var19, var17[3] * 0.82F);
            if (!(var19 < var6)) {
               float var20 = var17[0] + var17[2] / 2.0F;
               float var21 = var17[1] + var17[3] / 2.0F;
               if (var8 != 0) {
                  var0.m$14(
                     var10,
                     var18,
                     var20 + 0.5F,
                     var21 + 0.5F,
                     var19,
                     RenderHelper.m$e(var8, RenderHelper.m$0(var8) / 255.0F * RenderHelper.m$0(var16) / 255.0F)
                  );
               }

               var0.m$14(var10, var18, var20, var21, var19, var16);
            }
         }
      }
   }

   public static double m$4(double var0, float var2) {
      double var3 = Math.min(var2, 36.0F) / 2.0;
      return Math.max(var3, Math.min(36.0 - var3, var0));
   }

   public static void m$c(
      RenderHelper2 var0, RegionHelper.CenterUData var1, float var2, float var3, float var4, float var5
   ) {
      float var7 = var4 / var1.across;
      float var8 = var2 + var4 / 2.0F - (float)(var1.centerU * var7);
      float var9 = var3 + var4 / 2.0F - (float)(var1.centerV * var7);
      float var10 = (var7 >= 12.0F ? 1.5F : 1.0F) / 2.0F;
      float var11 = var2 + var4;
      float var12 = var3 + var4;
      Iterator var13 = RegionHelper2.m$0().iterator();

      while (true) {
         if (!var13.hasNext()) {
            if (var1.numbers) {
               for (RegionHelper2.RegionData var28 : RegionHelper2.m$0()) {
                  k(var0, var1, var28, var8, var9, var7, var10, var2, var3, var11, var12);
                  if (false) {
                     return;
                  }
               }
            }
            break;
         }

         RegionHelper2.RegionData var14 = (RegionHelper2.RegionData)var13.next();
         int[] var15 = var14.cells();
         float var16 = var8 + var15[0] * var7 + var10;
         float var17 = var9 + var15[1] * var7 + var10;
         float var18 = var8 + var15[2] * var7 - var10;
         float var19 = var9 + var15[3] * var7 - var10;
         if (false) {
            break;
         }

         float var20 = Math.max(var16, var2);
         float var21 = Math.max(var17, var3);
         float var22 = Math.min(var18, var11);
         float var23 = Math.min(var19, var12);
         if (!(var22 - var20 < 0.5F) && !(var23 - var21 < 0.5F)) {
            boolean var24 = var14.equals(var1.here);
            float var10001 = var24 ? 1.0F : var1.fill;
            int var25 = RenderHelper.m$e(var14.region().color, var10001);
            float var26 = Math.min(1.0F, Math.min(var22 - var20, var23 - var21) / 2.0F);
            var0.m$p(
               var20,
               var21,
               var22 - var20,
               var23 - var21,
               k(var20 == var16, var21 == var17, var20 == var2 && var21 == var3, var26, var5),
               k(var22 == var18, var21 == var17, var22 == var11 && var21 == var3, var26, var5),
               k(var22 == var18, var23 == var19, var22 == var11 && var23 == var12, var26, var5),
               k(var20 == var16, var23 == var19, var20 == var2 && var23 == var12, var26, var5),
               var25
            );
            if (var24) {
               var0.m$12(var20, var21, var22 - var20, var23 - var21, var26, 1.5F, -1);
            }
         }
      }
   }

   private static float k(boolean var0, boolean var1, boolean var2, float var3, float var4) {
      return var2 ? var4 : (var0 && var1 ? var3 : 0.0F);
   }

   private static void k(
      RenderHelper2 var0,
      RegionHelper.CenterUData var1,
      RegionHelper2.RegionData var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      int[] var12 = var2.cells();
      float var13 = (var12[2] - var12[0]) * var5 - var6 * 2.0F;
      float var14 = (var12[3] - var12[1]) * var5 - var6 * 2.0F;
      float var15 = var3 + var12[0] * var5 + var6;
      float var16 = var4 + var12[1] * var5 + var6;
      float var17 = Math.max(var15, var7);
      float var18 = Math.max(var16, var8);
      float var19 = Math.min(var15 + var13, var9);
      float var20 = Math.min(var16 + var14, var10);
      if (!(var19 <= var17) && !(var20 <= var18)) {
         InvalidFont var21 = InterRegular.BOLD;
         float var22 = Math.min(
            Math.min(20.0F, var5 * 1.32F),
            Math.min((var13 - Math.max(1.2F, var5 * 0.3F)) / var0.width(var21, "00", 1.0F, true), var14 * 0.82F)
         );
         if (!(var22 < 5.5F)) {
            String var23 = String.valueOf(var2.number());
            float var24 = var0.width(var21, var23, var22, true);
            float var25 = var21.capHeight * var22;
            boolean var26 = var5 >= 14.0F && var1.here != null && var2.region() != var1.here.region();
            float var27 = 8.5F;
            float var28 = var26 ? var0.width(InterRegular.SEMIBOLD, var2.region().tag, var27) : 0.0F;
            float var29 = InterRegular.SEMIBOLD.capHeight * var27;
            float var30 = var25 + (var26 ? var29 + 5.0F : 0.0F);
            float var31 = Math.max(var24, var28);
            float var32 = var19 - var17;
            float var33 = var20 - var18;
            if (!(var32 < var24) && !(var33 < var25 + 1.0F)) {
               if (var32 < var31 + 4.0F || var33 < var30 + 4.0F) {
                  var26 = false;
                  var30 = var25;
                  var31 = var24;
               }

               float var34 = (var17 + var19) / 2.0F;
               float var35 = (var18 + var20) / 2.0F;
               float var36 = 9.0F;
               boolean var37 = var1.avoidX >= var17
                  && var1.avoidX <= var19
                  && var1.avoidY >= var18
                  && var1.avoidY <= var20;
               if (var37
                  && Math.abs(var34 - var1.avoidX) < var31 / 2.0F + var36
                  && Math.abs(var35 - var1.avoidY) < var30 / 2.0F + var36) {
                  float var38 = var1.avoidY - var36 - var18;
                  float var39 = var20 - var1.avoidY - var36;
                  float var40 = var1.avoidX - var36 - var17;
                  float var41 = var19 - var1.avoidX - var36;
                  float var42 = Math.max(var38, var39);
                  float var43 = Math.max(var40, var41);
                  float var44 = (var42 - 5.0F) / var30;
                  float var45 = (var43 - 5.0F) / var31;
                  float var46 = Math.min(1.0F, Math.max(var44, var45));
                  if (var46 < 0.55F) {
                     return;
                  }

                  if (var46 < 1.0F) {
                     var22 *= var46;
                     var25 *= var46;
                     var26 = false;
                  }

                  if (var44 >= 1.0F && var45 >= 1.0F ? var42 >= var43 * 0.6F : var44 >= var45) {
                     var35 = var38 >= var39 ? var18 + var38 / 2.0F : var20 - var39 / 2.0F;
                  } else {
                     var34 = var40 >= var41 ? var17 + var40 / 2.0F : var19 - var41 / 2.0F;
                  }
               }

               float var47 = var26 ? var35 - (var29 + 5.0F) / 2.0F : var35;
               var0.m$14(var21, var23, var34 + 0.5F, var47 + 0.75F, var22, -1509949440);
               var0.m$14(var21, var23, var34, var47, var22, -1);
               if (var26) {
                  float var48 = var47 + var25 / 2.0F + 5.0F + var29 / 2.0F;
                  var0.m$14(InterRegular.SEMIBOLD, var2.region().tag, var34 + 0.4F, var48 + 0.5F, var27, -1728053248);
                  var0.m$14(InterRegular.SEMIBOLD, var2.region().tag, var34, var48, var27, -419430401);
               }
            }
         }
      }
   }

   public static float[] m$7(double var0, double var2, float var4, float var5, float var6) {
      double var7 = (var0 + 225000.0) / 450000.0;
      double var9 = (var2 + 225000.0) / 450000.0;
      return !(var7 < 0.0) && !(var7 >= 1.0) && !(var9 < 0.0) && !(var9 >= 1.0)
         ? new float[]{var4 + (float)(var7 * var6), var5 + (float)(var9 * var6)}
         : null;
   }

   public static float[] m$8(double var0, double var2, float var4, float var5, float var6) {
      double var7 = 450000.0;
      double var9 = Math.max(0.0, Math.min(1.0, (var0 + 225000.0) / var7));
      double var11 = Math.max(0.0, Math.min(1.0, (var2 + 225000.0) / var7));
      return new float[]{var4 + (float)(var9 * var6), var5 + (float)(var11 * var6)};
   }

   public static RegionHelper2.RegionData at(float var0, float var1, float var2) {
      if (!(var0 < 0.0F) && !(var1 < 0.0F) && !(var0 >= var2) && !(var1 >= var2)) {
         float var3 = m$9(var2);
         return RegionHelper2.m$3((int)Math.floor(var0 / var3), (int)Math.floor(var1 / var3));
      } else {
         return null;
      }
   }

   public static void m$0(RenderHelper2 var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (var6 != 0) {
         var0.m$y(var1 - var3 * 0.55F, var2 - var3 * 0.55F, var3 * 1.1F, var3 * 1.1F, var3 * 0.55F, var3 * 0.9F, var6);
      }

      var0.m$m();
      var0.m$w((float)Math.toRadians(var4 + 180.0F), var1, var2);
      int var9 = -1946157056;
      float var10 = var3 * 0.78F;
      var0.m$a(
         var1,
         var2 - var3 * 1.2F,
         var1 + var10 * 1.2F,
         var2 + var3 * 0.9F,
         var1,
         var2 + var3 * 0.5F,
         var1 - var10 * 1.2F,
         var2 + var3 * 0.9F,
         var9,
         var9,
         var9,
         var9
      );
      var0.m$a(
         var1,
         var2 - var3,
         var1 + var10,
         var2 + var3 * 0.72F,
         var1,
         var2 + var3 * 0.36F,
         var1 - var10,
         var2 + var3 * 0.72F,
         var5,
         var5,
         var5,
         var5
      );
      var0.m$j();
   }

   public static void m$2(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      var0.m$y(var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F, var3, var3 * 0.8F, -1946157056);
      var0.m$5(var1, var2, var3 + 1.0F, -871691508);
      var0.m$5(var1, var2, var3, var4);
   }

   static {
      for (int var6 = 1; var6 < 36; var6++) {
         k(var6, true);
         k(var6, false);
      }
   }

   @FunctionalInterface
   public interface CallbackLB {
      int color(RegionHelper2.RegionData var1);
   }

   @FunctionalInterface
   public interface CallbackLC {
      float fill(RegionHelper2.RegionData var1);
   }

   public record CenterUData(
      double centerU,
      double centerV,
      float across,
      RegionHelper2.RegionData here,
      float fill,
      boolean numbers,
      float avoidX,
      float avoidY
   ) {
   }
}
