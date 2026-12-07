package com.sixtyseven.render.shader.sky;

final class SkyHelper5 {
   static final SkyHelper5 GAS = new SkyHelper5(2.1, 0.0);
   static final SkyHelper5 MOON = new SkyHelper5(4.42, 2.25);
   static final SkyHelper5 ICE = new SkyHelper5(0.72, 1.1);
   static final SkyHelper5 OCEAN = new SkyHelper5(5.7, 3.4);
   static final SkyHelper5 VOLCANIC = new SkyHelper5(3.28, 5.65);
   static final double RISE_PERIOD = 1500.0;
   private static final double X = Math.PI * 2;
   private final double b;
   private final double k;

   private SkyHelper5(double var1, double var3) {
      this.b = var1;
      this.k = var3;
   }

   void direction(double var1, float[] var3) {
      double var4 = 0.44 + 0.52 * Math.sin(var1 % 1500.0 * (Math.PI * 2) / 1500.0 + this.k);
      double var6 = this.b + k(var1);
      double var8 = Math.cos(var4);
      var3[0] = (float)(var8 * Math.cos(var6));
      var3[1] = (float)Math.sin(var4);
      var3[2] = (float)(var8 * Math.sin(var6));
   }

   void m$0(double var1, float var3, float var4, float var5, float[] var6) {
      double var7 = k(var1);
      double var9 = Math.cos(var7);
      double var11 = Math.sin(var7);
      double var13 = Math.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
      var6[0] = (float)((var3 * var9 - var5 * var11) / var13);
      var6[1] = (float)(var4 / var13);
      var6[2] = (float)((var3 * var11 + var5 * var9) / var13);
   }

   private static double k(double var0) {
      return var0 % 2400.0 * (Math.PI * 2) / 2400.0;
   }
}
