package com.sixtyseven.skins.model;

public final class ModelHelper15 {
   private static final float k = 0.14F;

   private ModelHelper15() {
   }

   public static boolean m$1(float var0, float var1, int var2) {
      int var4 = (int)Math.floor(var0 / var1);

      for (int var5 = var4 - 1; var5 <= var4; var5++) {
         float var6 = var5 * var1 + (0.15F + ModelHelper10.m$0(var5, 1, var2) * 0.7F) * var1;
         if (var0 >= var6 && var0 < var6 + 0.14F) {
            return true;
         }

         if (ModelHelper10.m$0(var5, 2, var2) < 0.22F && var0 >= var6 + 0.3F && var0 < var6 + 0.3F + 0.14F) {
            return true;
         }
      }

      return false;
   }

   public static float m$0(float var0, float var1, int var2) {
      int var4 = (int)Math.floor(var0 / var1);
      float var5 = 0.0F;

      for (int var6 = var4 - 1; var6 <= var4; var6++) {
         float var7 = var6 * var1 + (0.15F + ModelHelper10.m$0(var6, 1, var2) * 0.7F) * var1;
         var5 = Math.max(var5, m$2((var0 - var7) / 0.17F));
         if (ModelHelper10.m$0(var6, 2, var2) < 0.22F) {
            var5 = Math.max(var5, m$2((var0 - var7 - 0.3F) / 0.17F));
         }
      }

      return var5;
   }

   public static int m$6(float var0, float var1, int var2) {
      int var3 = (int)Math.floor(var0 / var1);
      float var4 = var3 * var1 + (0.2F + ModelHelper10.m$0(var3, 3, var2) * 0.4F) * var1;
      float var5 = 0.6F + ModelHelper10.m$0(var3, 4, var2) * 0.9F;
      if (var0 >= var4 && var0 < var4 + var5 && ModelHelper10.m$0(var3, 5, var2) < 0.75F) {
         return ModelHelper10.m$0(var3, 6, var2) < 0.5F ? -1 : 1;
      } else {
         return 0;
      }
   }

   public static int m$3(float var0, float var1, int var2) {
      return Math.floorMod((int)Math.floor(var0 / var1), var2);
   }

   public static float phase(float var0, float var1) {
      float var2 = var0 / var1;
      return (float)(var2 - Math.floor(var2));
   }

   public static float m$a(float var0, float var1) {
      return (float)Math.sin(var0 / var1 * Math.PI * 2.0);
   }

   public static float m$2(float var0) {
      return !(var0 <= 0.0F) && !(var0 >= 1.0F) ? (float)Math.sin(var0 * Math.PI) : 0.0F;
   }

   public static float m$9(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static float m$4(float var0, float var1, float var2) {
      float var3 = (float)(var0 - Math.floor(var0 / var1) * var1);
      return var3 >= var2 ? 0.0F : m$2(var3 / var2);
   }

   public static float m$8(float var0, float var1) {
      return (float)(var0 - Math.floor(var0 / var1) * var1);
   }

   public static float m$b(float var0, float var1, float var2, float var3, float var4) {
      return !(var0 <= var1) && !(var0 >= var2) ? m$9((var0 - var1) / var3) * m$9((var2 - var0) / var4) : 0.0F;
   }

   public static int m$5(float var0, float var1, float var2, int var3, int var4, float[] var5) {
      if (!(var0 < var1) && var3 > 0) {
         float var6 = var0 - var1;
         int var7 = (int)Math.floor(var6 / var2);
         var5[0] = var6 - var7 * var2;
         int var8 = (int)(ModelHelper10.m$0(var7, 11, var4) * var3);
         if (var7 > 0 && var3 > 1) {
            int var9 = (int)(ModelHelper10.m$0(var7 - 1, 11, var4) * var3);
            if (var8 == var9) {
               var8 = (var8 + 1) % var3;
            }
         }

         return Math.min(var3 - 1, var8);
      } else {
         return -1;
      }
   }

   public static float m$7(float var0, float var1, float var2) {
      float var3 = (var0 - var1) / var2;
      if (!(var3 <= 0.0F) && !(var3 >= 1.0F)) {
         return var3 < 0.2F ? m$9(var3 / 0.2F) : 1.0F - m$9((var3 - 0.2F) / 0.8F);
      } else {
         return 0.0F;
      }
   }
}
