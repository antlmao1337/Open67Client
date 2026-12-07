package com.sixtyseven.render.shader.sky;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class Volcanic {
   private static final float b = 0.047F;
   private static final float[] X = new float[3];
   private static final float[] l = new float[3];
   private static final float[] k = new float[3];

   private Volcanic() {
   }

   static void m$0(float[] var0) {
      System.arraycopy(X, 0, var0, 0, 3);
   }

   static void render(Immediate var0, double var1, float[] var3, float var4) {
      SkyHelper5.VOLCANIC.direction(var1, X);
      SkyHelper5.VOLCANIC.m$0(var1, 0.41F, 0.84F, -0.35F, l);
      float var5 = Rings.m$4(X, var4);
      if (!(var5 <= 0.01F)) {
         Rings.m$0(var3, X, k);
         float var6 = Rings.phase(var1, 0.021F);
         Rings.m$3(var0, "VOLCANIC", X, 0.047F, l, var6, k, var5, var1, false);
         Rings.m$3(var0, "VOLCANIC_HAZE", X, 0.048221998F, l, var6, k, var5, var1, false);
      }
   }
}
