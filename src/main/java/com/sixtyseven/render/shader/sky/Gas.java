package com.sixtyseven.render.shader.sky;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class Gas {
   private static final float O = 0.072F;
   private static final float[] l = new float[3];
   private static final float[] X = new float[3];
   private static final float[] B = new float[3];
   private static final float[] k = new float[3];
   private static final float[] a = new float[3];
   private static final float[] b = new float[]{0.0F, 1.0F, 0.0F};

   private Gas() {
   }

   static void m$0(float[] var0) {
      System.arraycopy(l, 0, var0, 0, 3);
   }

   static void render(Immediate var0, double var1, float[] var3, float var4) {
      SkyHelper5.GAS.direction(var1, l);
      SkyHelper5.GAS.m$0(var1, 0.3F, 0.9F, 0.31F, X);
      float var5 = Rings.m$4(l, var4);
      if (!(var5 <= 0.01F)) {
         Rings.m$0(var3, l, B);
         float var6 = Rings.phase(var1, 0.028F);
         float var7 = Rings.phase(var1, 0.09F) + 0.65F;
         Rings.m$1(l, X, 0.21239999F, var7, k);
         boolean var8 = (k[0] - l[0]) * l[0] + (k[1] - l[1]) * l[1] + (k[2] - l[2]) * l[2] > 0.0F;
         if (var8) {
            k(var0, var1, var5);
         }

         Rings.m$2(var0, l, 0.072F, X, B, var5, var1, true);
         Rings.m$3(var0, "GAS", l, 0.072F, X, var6, B, var5, var1, false);
         Rings.m$3(var0, "HAZE", l, 0.07358399F, X, var6, B, var5, var1, false);
         Rings.m$2(var0, l, 0.072F, X, B, var5, var1, false);
         if (!var8) {
            k(var0, var1, var5);
         }
      }
   }

   private static void k(Immediate var0, double var1, float var3) {
      System.arraycopy(B, 0, a, 0, 3);
      Rings.m$3(var0, "ROCK", k, 0.0105F, b, Rings.phase(var1, 0.047F), a, var3, var1, true);
   }
}
