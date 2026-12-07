package com.sixtyseven.skins.model;

public final class ModelHelper9 {
   public final int vertices;
   public final float[] pos;
   public final float[] normal;
   public final float[] uv;
   public final int[] bones;
   public final float[] weight;
   public final int[][] tris;
   public final byte[][] groups;

   ModelHelper9(
      int var1, float[] var2, float[] var3, float[] var4, int[] var5, float[] var6, int[][] var7, byte[][] var8
   ) {
      this.vertices = var1;
      this.pos = var2;
      this.normal = var3;
      this.uv = var4;
      this.bones = var5;
      this.weight = var6;
      this.tris = var7;
      this.groups = var8;
   }

   public int m$0() {
      int var2 = 0;

      for (int[] var6 : this.tris) {
         var2 += var6.length / 3;
         if (false) {
            break;
         }
      }

      return var2;
   }

   public static enum EnumLA {
      SOLID,
      DOUBLE,
      GLASS;
   }
}
