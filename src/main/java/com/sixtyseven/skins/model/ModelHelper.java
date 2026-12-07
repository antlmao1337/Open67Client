package com.sixtyseven.skins.model;

import java.util.Arrays;

public final class ModelHelper {
   private final int[] k = new int[128];
   private final boolean[] X = new boolean[128];

   private ModelHelper() {
   }

   public static ModelHelper m$1(Object... var0) {
      ModelHelper var2 = new ModelHelper();
      byte var3 = 0;

      while (var3 + 1 < var0.length) {
         var2.m$2((Character)var0[var3], (Integer)var0[var3 + 1]);
         var3 += 2;
         if (false) {
            break;
         }
      }

      return var2;
   }

   public ModelHelper m$2(char var1, int var2) {
      this.k[var1] = var2;
      this.X[var1] = true;
      return this;
   }

   public ModelHelper m$3(Object... var1) {
      ModelHelper var3 = new ModelHelper();
      System.arraycopy(this.k, 0, var3.k, 0, 128);
      System.arraycopy(this.X, 0, var3.X, 0, 128);
      byte var4 = 0;

      while (var4 + 1 < var1.length) {
         var3.m$2((Character)var1[var4], (Integer)var1[var4 + 1]);
         var4 += 2;
         if (false) {
            break;
         }
      }

      return var3;
   }

   public int m$0(char var1) {
      if (var1 < 128 && this.X[var1]) {
         return this.k[var1];
      } else {
         throw new IllegalArgumentException("No colour for '" + var1 + "' in " + Arrays.toString(this.k()));
      }
   }

   private char[] k() {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < 128; var3++) {
         if (this.X[var3]) {
            var2.append((char)var3);
         }
      }

      return var2.toString().toCharArray();
   }
}
