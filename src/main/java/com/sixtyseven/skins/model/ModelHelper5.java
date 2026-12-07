package com.sixtyseven.skins.model;

import java.util.Arrays;

public final class ModelHelper5 {
   public final String name;
   public final float fps;
   public final int frames;
   private final float[][] k;

   public ModelHelper5(String var1, float var2, int var3, float[][] var4) {
      this.name = var1;
      this.fps = var2;
      this.frames = var3;
      this.k = var4;
   }

   public float m$1() {
      return Math.max(1, this.frames - 1) / this.fps;
   }

   public boolean m$2(int var1) {
      return var1 >= 0 && var1 < this.k.length && this.k[var1] != null;
   }

   public void m$0(NoBone var1, float var2, float var3, boolean var4, boolean[] var5) {
      if (!(var3 <= 0.0F)) {
         float var7 = this.k(var2, var4);
         int var8 = (int)Math.floor(var7);
         int var9 = Math.min(this.frames - 1, var8 + 1);
         float var10 = var7 - var8;
         int var11 = Math.min(this.k.length, var1.m$1());

         for (int var12 = 0; var12 < var11; var12++) {
            float[] var13 = this.k[var12];
            if (var13 != null && (var5 == null || var12 >= var5.length || !var5[var12])) {
               int var14 = var8 * 6;
               int var15 = var9 * 6;
               var1.m$c(
                  var12,
                  k(var13[var14], var13[var15], var10) * var3,
                  k(var13[var14 + 1], var13[var15 + 1], var10) * var3,
                  k(var13[var14 + 2], var13[var15 + 2], var10) * var3
               );
               var1.m$9(
                  var12,
                  k(var13[var14 + 3], var13[var15 + 3], var10) * var3,
                  k(var13[var14 + 4], var13[var15 + 4], var10) * var3,
                  k(var13[var14 + 5], var13[var15 + 5], var10) * var3
               );
            }
         }
      }
   }

   public void m$3(int var1, float var2, boolean var3, float[] var4) {
      Arrays.fill(var4, 0, 6, 0.0F);
      if (this.m$2(var1)) {
         float var6 = this.k(var2, var3);
         int var7 = (int)Math.floor(var6);
         int var8 = Math.min(this.frames - 1, var7 + 1);
         float var9 = var6 - var7;
         float[] var10 = this.k[var1];
         int var11 = 0;

         while (var11 < 6) {
            var4[var11] = k(var10[var7 * 6 + var11], var10[var8 * 6 + var11], var9);
            var11++;
            if (false) {
               break;
            }
         }
      }
   }

   private float k(float var1, boolean var2) {
      float var3 = var1 * this.fps;
      int var4 = this.frames - 1;
      if (var4 <= 0) {
         return 0.0F;
      } else if (var2) {
         var3 %= var4;
         if (var3 < 0.0F) {
            var3 += var4;
         }

         return var3;
      } else {
         return Math.max(0.0F, Math.min((float)var4, var3));
      }
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }
}
