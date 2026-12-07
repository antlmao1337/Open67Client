package com.sixtyseven.skins.model;

import java.util.Arrays;

public class ModelHelper4 {
   public final int w;
   public final int h;
   private final int[] k;

   public ModelHelper4(int var1, int var2) {
      this.w = var1;
      this.h = var2;
      this.k = new int[var1 * var2];
   }

   public int[] m$b() {
      return this.k;
   }

   public void m$0() {
      Arrays.fill(this.k, 0);
   }

   public int m$6(int var1, int var2) {
      return var1 >= 0 && var2 >= 0 && var1 < this.w && var2 < this.h ? this.k[var2 * this.w + var1] : 0;
   }

   public void m$d(int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var1 < this.w && var2 < this.h) {
         this.k[var2 * this.w + var1] = var3;
      }
   }

   public void m$c(int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var1 < this.w && var2 < this.h) {
         int var4 = var2 * this.w + var1;
         this.k[var4] = ModelHelper13.m$6(var3, this.k[var4]);
      }
   }

   public void m$5(int var1, int var2, int var3, int var4, int var5) {
      for (int var7 = var2; var7 < var2 + var4; var7++) {
         int var8 = var1;

         while (var8 < var1 + var3) {
            this.m$d(var8, var7, var5);
            var8++;
            if (false) {
               break;
            }
         }
      }
   }

   public void m$5(ModelRecord2 var1, int var2) {
      this.m$5(var1.x(), var1.y(), var1.w(), var1.h(), var2);
   }

   public void clear(ModelRecord2 var1) {
      this.m$5(var1, 0);
   }

   public void m$4(ModelRecord2 var1, ModelHelper4.CallbackLA var2) {
      for (int var4 = 0; var4 < var1.h(); var4++) {
         int var5 = 0;

         while (var5 < var1.w()) {
            int var6 = var1.x() + var5;
            int var7 = var1.y() + var4;
            this.m$d(var6, var7, var2.at(var5, var4, this.m$6(var6, var7)));
            var5++;
            if (false) {
               break;
            }
         }
      }
   }

   public void m$7(ModelRecord2 var1, int var2, int var3) {
      this.m$4(
         var1,
         (var3x, var4, var5) -> ModelHelper13.m$5(var2, var3, var1.h() <= 1 ? 0.0F : (float)var4 / (var1.h() - 1))
      );
   }

   public void m$8(ModelRecord2 var1, float var2, int var3) {
      this.m$4(
         var1,
         (var3x, var4, var5) -> ModelHelper13.a(var5) == 0
            ? var5
            : ModelHelper13.m$9(
               var5, 1.0F + (ModelHelper10.m$0(var1.x() + var3x, var1.y() + var4, var3) * 2.0F - 1.0F) * var2
            )
      );
   }

   public void m$5(ModelRecord2 var1, int var2, float var3, int var4) {
      this.m$5(var1, var2);
      this.m$8(var1, var3, var4);
   }

   public void m$9(int var1, int var2, int var3, int var4) {
      this.m$5(var1, var2, var3, 1, var4);
   }

   public void m$e(int var1, int var2, int var3, int var4) {
      this.m$5(var1, var2, 1, var3, var4);
   }

   public void m$2(int var1, int var2, ModelHelper var3, String... var4) {
      for (int var6 = 0; var6 < var4.length; var6++) {
         String var7 = var4[var6];

         for (int var8 = 0; var8 < var7.length(); var8++) {
            char var9 = var7.charAt(var8);
            if (var9 != '.' && var9 != ' ') {
               if (var9 == '_') {
                  this.m$d(var1 + var8, var2 + var6, 0);
               } else {
                  this.m$c(var1 + var8, var2 + var6, var3.m$0(var9));
               }
            }
         }
      }
   }

   public void m$3(int var1, int var2, ModelHelper var3, String... var4) {
      String[] var6 = new String[var4.length];
      int var7 = 0;

      while (var7 < var4.length) {
         var6[var7] = new StringBuilder(var4[var7]).reverse().toString();
         var7++;
         if (false) {
            break;
         }
      }

      this.m$2(var1, var2, var3, var6);
   }

   public void m$1(ModelRecord2 var1, int var2, int var3, boolean var4) {
      int[] var6 = new int[var1.w() * var1.h()];

      for (int var7 = 0; var7 < var1.h(); var7++) {
         int var8 = 0;

         while (var8 < var1.w()) {
            var6[var7 * var1.w() + var8] = this.m$6(var1.x() + var8, var1.y() + var7);
            var8++;
            if (false) {
               break;
            }
         }
      }

      for (int var9 = 0; var9 < var1.h(); var9++) {
         int var10 = 0;

         while (var10 < var1.w()) {
            this.m$d(var2 + (var4 ? var1.w() - 1 - var10 : var10), var3 + var9, var6[var9 * var1.w() + var10]);
            var10++;
            if (false) {
               break;
            }
         }
      }
   }

   public void m$1(ModelRecord2 var1, ModelRecord2 var2, boolean var3) {
      this.m$1(var1, var2.x(), var2.y(), var3);
   }

   public void m$a(ModelHelper4 var1, int var2, int var3) {
      for (int var5 = 0; var5 < var1.h; var5++) {
         int var6 = 0;

         while (var6 < var1.w) {
            this.m$d(var2 + var6, var3 + var5, var1.m$6(var6, var5));
            var6++;
            if (false) {
               break;
            }
         }
      }
   }

   @FunctionalInterface
   public interface CallbackLA {
      int at(int var1, int var2, int var3);
   }
}
