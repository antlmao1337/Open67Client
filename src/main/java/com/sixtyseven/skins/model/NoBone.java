package com.sixtyseven.skins.model;

import java.util.Arrays;

public final class NoBone {
   public final String[] names;
   private final int[] X;
   private final float[] k;
   private final float[] b;
   private final float[] a;
   private final float[] O;
   private final ModelHelper14[] B;
   private ModelHelper2 l;

   NoBone(String[] var1, int[] var2, float[] var3) {
      this.names = var1;
      this.X = var2;
      this.k = var3;
      int var5 = var1.length;
      this.b = new float[var5 * 3];
      this.a = new float[var5 * 3];
      this.O = new float[var5 * 3];
      this.B = new ModelHelper14[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.B[var6] = new ModelHelper14();
      }

      this.m$6();
   }

   public int m$1() {
      return this.names.length;
   }

   void m$7(ModelHelper2 var1) {
      this.l = var1;
   }

   public ModelHelper2 m$7() {
      return this.l;
   }

   public int m$2(String var1) {
      for (int var3 = 0; var3 < this.names.length; var3++) {
         if (this.names[var3].equals(var1)) {
            return var3;
         }
      }

      throw new IllegalArgumentException("No bone " + var1);
   }

   int m$5() {
      return this.names.length * 9;
   }

   void m$8(float[] var1) {
      int var2 = this.names.length * 3;
      System.arraycopy(this.b, 0, var1, 0, var2);
      System.arraycopy(this.a, 0, var1, var2, var2);
      System.arraycopy(this.O, 0, var1, var2 * 2, var2);
   }

   void m$0(float[] var1, float var2) {
      int var4 = this.names.length * 3;
      int var5 = 0;

      while (var5 < var4) {
         float var6 = this.b[var5] - var1[var5];
         var6 -= 360 * Math.round(var6 / 360.0F);
         this.b[var5] = var1[var5] + var6 * var2;
         this.a[var5] = var1[var4 + var5] + (this.a[var5] - var1[var4 + var5]) * var2;
         this.O[var5] = var1[var4 * 2 + var5] + (this.O[var5] - var1[var4 * 2 + var5]) * var2;
         var5++;
         if (false) {
            break;
         }
      }
   }

   public void m$6() {
      Arrays.fill(this.b, 0.0F);
      Arrays.fill(this.a, 0.0F);
      Arrays.fill(this.O, 1.0F);
   }

   public NoBone m$c(int var1, float var2, float var3, float var4) {
      this.b[var1 * 3] = this.b[var1 * 3] + var2;
      this.b[var1 * 3 + 1] = this.b[var1 * 3 + 1] + var3;
      this.b[var1 * 3 + 2] = this.b[var1 * 3 + 2] + var4;
      return this;
   }

   public NoBone m$9(int var1, float var2, float var3, float var4) {
      this.a[var1 * 3] = this.a[var1 * 3] + var2;
      this.a[var1 * 3 + 1] = this.a[var1 * 3 + 1] + var3;
      this.a[var1 * 3 + 2] = this.a[var1 * 3 + 2] + var4;
      return this;
   }

   public NoBone scale(int var1, float var2, float var3, float var4) {
      this.O[var1 * 3] = this.O[var1 * 3] * var2;
      this.O[var1 * 3 + 1] = this.O[var1 * 3 + 1] * var3;
      this.O[var1 * 3 + 2] = this.O[var1 * 3 + 2] * var4;
      return this;
   }

   public NoBone scale(int var1, float var2) {
      return this.scale(var1, var2, var2, var2);
   }

   public float m$d(int var1) {
      return this.b[var1 * 3];
   }

   public int m$3(int var1) {
      return this.X[var1];
   }

   public boolean[] m$b(int var1) {
      boolean[] var3 = new boolean[this.names.length];
      if (var1 < 0) {
         return var3;
      } else {
         var3[var1] = true;

         for (int var4 = var1 + 1; var4 < this.names.length; var4++) {
            int var5 = this.X[var4];
            if (var5 >= 0 && var3[var5]) {
               var3[var4] = true;
            }
         }

         return var3;
      }
   }

   public ModelRecord m$4(int var1) {
      return new ModelRecord(this.k[var1 * 3], this.k[var1 * 3 + 1], this.k[var1 * 3 + 2]);
   }

   public void m$a() {
      int var2 = 0;

      while (var2 < this.names.length) {
         ModelHelper14 var3;
         label18: {
            var3 = this.B[var2];
            int var4 = this.X[var2];
            if (var4 < 0) {
               var3.m$2();
               var3.m$8(
                  this.k[var2 * 3] + this.a[var2 * 3],
                  this.k[var2 * 3 + 1] + this.a[var2 * 3 + 1],
                  this.k[var2 * 3 + 2] + this.a[var2 * 3 + 2]
               );
               if (true) {
                  break label18;
               }
            }

            var3.m$7(this.B[var4]);
            var3.m$8(
               this.k[var2 * 3] - this.k[var4 * 3] + this.a[var2 * 3],
               this.k[var2 * 3 + 1] - this.k[var4 * 3 + 1] + this.a[var2 * 3 + 1],
               this.k[var2 * 3 + 2] - this.k[var4 * 3 + 2] + this.a[var2 * 3 + 2]
            );
         }

         var3.m$9(this.b[var2 * 3], this.b[var2 * 3 + 1], this.b[var2 * 3 + 2]);
         var3.scale(this.O[var2 * 3], this.O[var2 * 3 + 1], this.O[var2 * 3 + 2]);
         var2++;
         if (false) {
            break;
         }
      }
   }

   public ModelHelper14 m$e(int var1) {
      return this.B[var1];
   }

   public void skin(ModelHelper9 var1, float[] var2, float[] var3) {
      float[] var5 = var1.pos;
      float[] var6 = var1.normal;
      int var7 = 0;

      while (var7 < var1.vertices) {
         int var8 = var1.bones[var7 * 2];
         int var9 = var1.bones[var7 * 2 + 1];
         float var10 = var1.weight[var7];
         float var11 = var5[var7 * 3];
         float var12 = var5[var7 * 3 + 1];
         float var13 = var5[var7 * 3 + 2];
         float var14 = var6[var7 * 3];
         float var15 = var6[var7 * 3 + 1];
         float var16 = var6[var7 * 3 + 2];
         float[] var17 = this.B[var8].m;
         float var18 = var11 - this.k[var8 * 3];
         float var19 = var12 - this.k[var8 * 3 + 1];
         float var20 = var13 - this.k[var8 * 3 + 2];
         float var21 = var17[0] * var18 + var17[1] * var19 + var17[2] * var20 + var17[3];
         float var22 = var17[4] * var18 + var17[5] * var19 + var17[6] * var20 + var17[7];
         float var23 = var17[8] * var18 + var17[9] * var19 + var17[10] * var20 + var17[11];
         float var24 = var17[0] * var14 + var17[1] * var15 + var17[2] * var16;
         float var25 = var17[4] * var14 + var17[5] * var15 + var17[6] * var16;
         float var26 = var17[8] * var14 + var17[9] * var15 + var17[10] * var16;
         if (var9 != var8 && var10 < 1.0F) {
            float[] var27 = this.B[var9].m;
            float var28 = var11 - this.k[var9 * 3];
            float var29 = var12 - this.k[var9 * 3 + 1];
            float var30 = var13 - this.k[var9 * 3 + 2];
            float var31 = 1.0F - var10;
            var21 = var21 * var10 + (var27[0] * var28 + var27[1] * var29 + var27[2] * var30 + var27[3]) * var31;
            var22 = var22 * var10 + (var27[4] * var28 + var27[5] * var29 + var27[6] * var30 + var27[7]) * var31;
            var23 = var23 * var10 + (var27[8] * var28 + var27[9] * var29 + var27[10] * var30 + var27[11]) * var31;
            var24 = var24 * var10 + (var27[0] * var14 + var27[1] * var15 + var27[2] * var16) * var31;
            var25 = var25 * var10 + (var27[4] * var14 + var27[5] * var15 + var27[6] * var16) * var31;
            var26 = var26 * var10 + (var27[8] * var14 + var27[9] * var15 + var27[10] * var16) * var31;
         }

         float var32 = (float)Math.sqrt(var24 * var24 + var25 * var25 + var26 * var26);
         if (var32 > 1.0E-6F) {
            var24 /= var32;
            var25 /= var32;
            var26 /= var32;
         }

         var2[var7 * 3] = var21;
         var2[var7 * 3 + 1] = var22;
         var2[var7 * 3 + 2] = var23;
         var3[var7 * 3] = var24;
         var3[var7 * 3 + 1] = var25;
         var3[var7 * 3 + 2] = var26;
         var7++;
         if (false) {
            break;
         }
      }
   }
}
