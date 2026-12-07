package com.sixtyseven.render.shader.sky;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class Ocean {
   private static final float b = 0.055F;
   private static final float[] X = new float[3];
   private static final float[] l = new float[3];
   private static final float[] k = new float[3];

   private Ocean() {
   }

   static void m$0(float[] var0) {
      System.arraycopy(X, 0, var0, 0, 3);
   }

   static void render(Immediate var0, double var1, float[] var3, float var4) {
      SkyHelper5.OCEAN.direction(var1, X);
      SkyHelper5.OCEAN.m$0(var1, -0.28F, 0.91F, 0.3F, l);
      float var5 = Rings.m$4(X, var4);
      if (!(var5 <= 0.01F)) {
         Rings.m$0(var3, X, k);
         float var6 = Rings.phase(var1, 0.016F);
         Rings.m$3(var0, "OCEAN", X, 0.055F, l, var6, k, var5, var1, false);
         Rings.m$3(var0, "OCEAN_CLOUDS", X, 0.05566F, l, Rings.phase(var1, 0.023F) + 0.4F, k, var5, var1, false);
         Rings.m$3(var0, "OCEAN_HAZE", X, 0.05709F, l, var6, k, var5, var1, false);
      }
   }
}
