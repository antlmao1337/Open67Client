package com.sixtyseven.render.shader.sky;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class Rock {
   private static final float[] X = new float[3];
   private static final float[] b = new float[3];
   private static final float[] k = new float[3];

   private Rock() {
   }

   static void m$0(float[] var0) {
      System.arraycopy(X, 0, var0, 0, 3);
   }

   static void render(Immediate var0, double var1, float[] var3, float var4) {
      SkyHelper5.MOON.direction(var1, X);
      SkyHelper5.MOON.m$0(var1, -0.18F, 0.95F, 0.26F, b);
      float var5 = Rings.m$4(X, var4);
      if (!(var5 <= 0.01F)) {
         Rings.m$0(var3, X, k);
         Rings.m$3(var0, "ROCK", X, 0.042F, b, Rings.phase(var1, 0.01F), k, var5, var1, false);
      }
   }
}
