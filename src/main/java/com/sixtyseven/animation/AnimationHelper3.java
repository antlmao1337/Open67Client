package com.sixtyseven.animation;

public final class AnimationHelper3 {
   private static float k = 1.0F;
   private static boolean X = true;

   private AnimationHelper3() {
   }

   public static void m$1(boolean var0, float var1) {
      X = var0;
      k = Math.max(0.25F, var1);
   }

   public static float speed() {
      return k;
   }

   public static boolean m$2() {
      return !X;
   }

   public static float m$0(float var0, float var1, float var2, float var3) {
      if (!X) {
         return var1;
      } else {
         float var4 = 1.0F - (float)Math.exp(-var2 * k * var3);
         float var5 = var0 + (var1 - var0) * var4;
         return Math.abs(var5 - var1) < 1.0E-4F ? var1 : var5;
      }
   }
}
