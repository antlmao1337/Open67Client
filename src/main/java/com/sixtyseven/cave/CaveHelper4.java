package com.sixtyseven.cave;

public final class CaveHelper4 {
   public static final int INTS_PER_VERTEX = 4;
   public static final int BYTES_PER_QUAD = 64;
   public final long key;
   public final int originX;
   public final int originY;
   public final int originZ;
   public final int minY;
   public final int maxY;
   public final int quads;
   private final int[] k;

   CaveHelper4(long var1, int var3, int var4, int var5, int var6, int var7, int var8, int[] var9) {
      this.key = var1;
      this.originX = var3;
      this.originY = var4;
      this.originZ = var5;
      this.minY = var6;
      this.maxY = var7;
      this.quads = var8;
      this.k = var9;
   }

   public int[] data() {
      return this.k;
   }
}
