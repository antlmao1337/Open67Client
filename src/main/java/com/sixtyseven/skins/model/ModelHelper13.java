package com.sixtyseven.skins.model;

public final class ModelHelper13 {
   public static final int CLEAR = 0;

   private ModelHelper13() {
   }

   public static int m$8(int var0) {
      return 0xFF000000 | var0;
   }

   public static int m$1(int var0, int var1) {
      return (var0 & 0xFF) << 24 | var1 & 16777215;
   }

   public static int a(int var0) {
      return var0 >>> 24;
   }

   public static int m$7(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int m$3(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int b(int var0) {
      return var0 & 0xFF;
   }

   private static int k(float var0) {
      return var0 <= 0.0F ? 0 : (var0 >= 255.0F ? 255 : Math.round(var0));
   }

   public static int m$9(int var0, float var1) {
      return var0 & 0xFF000000 | k(m$7(var0) * var1) << 16 | k(m$3(var0) * var1) << 8 | k(b(var0) * var1);
   }

   public static int m$4(int var0, float var1) {
      return m$5(var0, var0 | 16777215, var1);
   }

   public static int m$2(int var0, float var1) {
      return m$5(var0, var0 & 0xFF000000, var1);
   }

   public static int m$5(int var0, int var1, float var2) {
      if (var2 <= 0.0F) {
         return var0;
      } else {
         return var2 >= 1.0F
            ? var1
            : k(a(var0) + (a(var1) - a(var0)) * var2) << 24
               | k(m$7(var0) + (m$7(var1) - m$7(var0)) * var2) << 16
               | k(m$3(var0) + (m$3(var1) - m$3(var0)) * var2) << 8
               | k(b(var0) + (b(var1) - b(var0)) * var2);
      }
   }

   public static int m$0(int var0, float var1) {
      return k(a(var0) * var1) << 24 | var0 & 16777215;
   }

   public static int m$6(int var0, int var1) {
      int var2 = a(var0);
      if (var2 == 255 || a(var1) == 0) {
         return var0;
      } else if (var2 == 0) {
         return var1;
      } else {
         float var3 = var2 / 255.0F;
         float var4 = a(var1) / 255.0F * (1.0F - var3);
         float var5 = var3 + var4;
         return k(var5 * 255.0F) << 24
            | k((m$7(var0) * var3 + m$7(var1) * var4) / var5) << 16
            | k((m$3(var0) * var3 + m$3(var1) * var4) / var5) << 8
            | k((b(var0) * var3 + b(var1) * var4) / var5);
      }
   }
}
