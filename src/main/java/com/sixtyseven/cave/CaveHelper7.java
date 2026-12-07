package com.sixtyseven.cave;

import net.minecraft.block.BlockState;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;

final class CaveHelper7 {
   static final int ROCK = 0;
   static final int AIR = 1;
   static final int WATER = 2;
   static final int LAVA = 3;
   static final int SKY = 4;
   final long key;
   final int shape;
   final int lo;
   final int hi;
   private final int k;
   private final PalettedContainer<BlockState>[] X;

   private CaveHelper7(long var1, int var3, int var4, int var5, int var6, PalettedContainer<BlockState>[] var7) {
      this.key = var1;
      this.shape = var3;
      this.lo = var4;
      this.hi = var5;
      this.k = var6;
      this.X = var7;
   }

   static CaveHelper7 m$2(WorldChunk var0, long var1, int var3, int var4, int var5) {
      return k(var0, var1, var3, var4, var5, true);
   }

   static CaveHelper7 m$5(Chunk var0, long var1, int var3, int var4, int var5) {
      return k(var0, var1, var3, var4, var5, false);
   }

   @SuppressWarnings("unchecked")
   private static CaveHelper7 k(Chunk var0, long var1, int var3, int var4, int var5, boolean var6) {
      int var8 = var4 >> 4;
      int var9 = var0.sectionIndexToCoord(Math.max(0, var0.getHighestNonEmptySection()));
      int var10 = Math.max(0, Math.max(var9, var5 >> 4) - var8 + 1);
      PalettedContainer<BlockState>[] var11 = new PalettedContainer[var10];
      ChunkSection[] var12 = var0.getSectionArray();

      for (int var13 = 0; var13 < var10; var13++) {
         int var14 = var0.sectionCoordToIndex(var8 + var13);
         if (var14 >= 0 && var14 < var12.length) {
            ChunkSection var15 = var12[var14];
            if (var15 != null && !var15.isEmpty()) {
               var11[var13] = var6 ? var15.getBlockStateContainer().copy() : var15.getBlockStateContainer();
            }
         }
      }

      return new CaveHelper7(var1, var3, var4, var5, var8, var11);
   }

   static int index(int var0, int var1, int var2, int var3) {
      return (var1 - var3) << 8 | var2 << 4 | var0;
   }

   static int m$4(byte[] var0, int var1) {
      return var0[var1 >> 1] >> ((var1 & 1) << 2) & 15;
   }

   byte[] m$1() {
      int height = this.hi - this.lo + 1;
      byte[] out = new byte[((height << 8) + 1) >> 1];
      int topY = ((this.k + this.X.length) << 4) - 1;

      for (int z = 0; z < 16; z++) {
         for (int x = 0; x < 16; x++) {
            boolean underRoof = false;

            for (int y = topY; y >= this.lo; ) {
               if (underRoof && y > this.hi) {
                  y = this.hi;
               }

               PalettedContainer<BlockState> section = this.X[(y >> 4) - this.k];
               if (section == null) {
                  int secBottom = Math.max(this.lo, y & -16);
                  int fillTop = Math.min(y, this.hi);
                  int fillType = underRoof ? AIR : SKY;

                  for (int fy = fillTop; fy >= secBottom; fy--) {
                     k(out, index(x, fy, z, this.lo), fillType);
                  }

                  y = secBottom - 1;
               } else {
                  BlockState state = section.get(x, y & 15, z);
                  int kind;
                  if (state.isOpaqueFullCube()) {
                     kind = ROCK;
                     if (!underRoof && !state.isIn(BlockTags.LOGS)) {
                        underRoof = true;
                     }
                  } else if (!underRoof) {
                     kind = SKY;
                  } else if (state.isAir()) {
                     kind = AIR;
                  } else {
                     FluidState fluid = state.getFluidState();
                     if (fluid.isIn(FluidTags.LAVA)) {
                        kind = LAVA;
                     } else if (fluid.isIn(FluidTags.WATER)) {
                        kind = WATER;
                     } else {
                        kind = AIR;
                     }
                  }

                  if (y <= this.hi) {
                     k(out, index(x, y, z, this.lo), kind);
                  }

                  y--;
               }
            }
         }
      }

      return out;
   }

   static boolean open(int var0) {
      return var0 == 1 || var0 == 2 || var0 == 3;
   }

   static byte[] m$3(byte[] var0, byte[] var1) {
      byte[] var2 = (byte[])var0.clone();
      int var3 = Math.min(var0.length, var1.length) * 2;

      for (int var4 = 0; var4 < var3; var4++) {
         if (open(m$4(var0, var4)) && m$4(var1, var4) != 0) {
            k(var2, var4, 4);
         }
      }

      return var2;
   }

   static int[] m$0(byte[] var0, byte[] var1) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int var6 = Math.min(var0.length, var1.length) * 2;

      for (int var7 = 0; var7 < var6; var7++) {
         int var8 = m$4(var1, var7);
         int var9 = m$4(var0, var7);
         if (var8 == 1) {
            var2++;
            if (open(var9)) {
               var3++;
            }
         }

         if (open(var9)) {
            var4++;
            if (var8 != 0) {
               var5++;
            }
         }
      }

      return new int[]{var2, var3, var4, var5};
   }

   private static void k(byte[] var0, int var1, int var2) {
      int var3 = (var1 & 1) << 2;
      var0[var1 >> 1] = (byte)(var0[var1 >> 1] & ~(15 << var3) | var2 << var3);
   }
}
