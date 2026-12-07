package com.sixtyseven.render.shader.sky;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class Ice {
   private static final float[] X = new float[3];
   private static final float[] b = new float[3];
   private static final float[] k = new float[3];

   private Ice() {
   }

   static void m$0(float[] var0) {
      System.arraycopy(X, 0, var0, 0, 3);
   }

   static void render(Immediate var0, double var1, float[] var3, float var4) {
      SkyHelper5.ICE.direction(var1, X);
      SkyHelper5.ICE.m$0(var1, 0.52F, 0.74F, -0.42F, b);
      float var5 = Rings.m$4(X, var4);
      if (!(var5 <= 0.01F)) {
         Rings.m$0(var3, X, k);
         float var6 = Rings.phase(var1, 0.042F);
         Rings.m$3(var0, "ICE", X, 0.041F, b, var6, k, var5, var1, false);
         Rings.m$3(var0, "CLOUDS", X, 0.041328F, b, Rings.phase(var1, 0.049F) + 0.4F, k, var5, var1, false);
         Rings.m$3(var0, "ICE_HAZE", X, 0.042435F, b, var6, k, var5, var1, false);
      }
   }
}
