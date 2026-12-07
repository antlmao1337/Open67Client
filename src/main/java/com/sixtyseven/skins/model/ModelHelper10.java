package com.sixtyseven.skins.model;

public final class ModelHelper10 {
   private ModelHelper10() {
   }

   public static float m$0(int var0, int var1, int var2) {
      int var3 = var0 * 374761393 + var1 * 668265263 + var2 * 1442695041;
      var3 = (var3 ^ var3 >>> 13) * 1274126177;
      var3 ^= var3 >>> 16;
      return (var3 & 16777215) / 1.6777216E7F;
   }

   public static float m$1(float var0, float var1, int var2) {
      int var3 = (int)Math.floor(var0);
      int var4 = (int)Math.floor(var1);
      float var5 = var0 - var3;
      float var6 = var1 - var4;
      var5 = var5 * var5 * (3.0F - 2.0F * var5);
      var6 = var6 * var6 * (3.0F - 2.0F * var6);
      float var7 = m$0(var3, var4, var2);
      float var8 = m$0(var3 + 1, var4, var2);
      float var9 = m$0(var3, var4 + 1, var2);
      float var10 = m$0(var3 + 1, var4 + 1, var2);
      return var7 + (var8 - var7) * var5 + (var9 - var7) * var6 + (var7 - var8 - var9 + var10) * var5 * var6;
   }
}
