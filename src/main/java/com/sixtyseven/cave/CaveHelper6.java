package com.sixtyseven.cave;

import net.minecraft.block.BlockState;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;

public final class CaveHelper6 {
   final int minX;
   final int minY;
   final int minZ;
   final int sizeX;
   final int sizeY;
   final int sizeZ;
   final int chunkMinX;
   final int chunkMinZ;
   final int chunksX;
   final int chunksZ;
   final int sectionMinY;
   final int sectionsY;
   final PalettedContainer<BlockState>[] sections;
   final boolean[] loaded;
   final int[] surface;
   final boolean worldFloor;
   final boolean worldRoof;
   final int[] anchors;
   final int tunnelLength;

   private CaveHelper6(
      int var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8, int[] var9, int var10
   ) {
      this.minX = var1;
      this.minY = var2;
      this.minZ = var3;
      this.sizeX = var4;
      this.sizeY = var5;
      this.sizeZ = var6;
      this.chunkMinX = var1 >> 4;
      this.chunkMinZ = var3 >> 4;
      this.chunksX = (var1 + var4 - 1 >> 4) - this.chunkMinX + 1;
      this.chunksZ = (var3 + var6 - 1 >> 4) - this.chunkMinZ + 1;
      this.sectionMinY = var2 >> 4;
      this.sectionsY = (var2 + var5 - 1 >> 4) - this.sectionMinY + 1;
      this.sections = new PalettedContainer[this.chunksX * this.chunksZ * this.sectionsY];
      this.loaded = new boolean[this.chunksX * this.chunksZ];
      this.surface = new int[var4 * var6];
      this.worldFloor = var7;
      this.worldRoof = var8;
      this.anchors = var9;
      this.tunnelLength = var10;
   }

   public static CaveHelper6 m$0(
      World var0, int var1, int var2, int var3, int var4, int var5, int var6, int[] var7, int var8
   ) {
      int var10 = var0.getBottomY();
      int var11 = var0.getTopYInclusive();
      int var12 = Math.max(var10, var2 - var5);
      int var13 = Math.min(var11, var2 + var6);
      CaveHelper6 var14 = new CaveHelper6(
         var1 - var4,
         var12,
         var3 - var4,
         var4 * 2 + 1,
         var13 - var12 + 1,
         var4 * 2 + 1,
         var12 == var10,
         var13 == var11,
         var7,
         var8
      );

      for (int var15 = 0; var15 < var14.chunksZ; var15++) {
         for (int var16 = 0; var16 < var14.chunksX; var16++) {
            int var17 = var14.chunkMinX + var16;
            int var18 = var14.chunkMinZ + var15;
            WorldChunk var19 = var0.getChunkManager().getWorldChunk(var17, var18);
            if (var19 != null) {
               var14.k(var19, var15 * var14.chunksX + var16, var17, var18);
            }
         }
      }

      return var14;
   }

   private void k(WorldChunk var1, int var2, int var3, int var4) {
      this.loaded[var2] = true;
      ChunkSection[] var6 = var1.getSectionArray();

      for (int var7 = 0; var7 < this.sectionsY; var7++) {
         int var8 = var1.sectionCoordToIndex(this.sectionMinY + var7);
         if (var8 >= 0 && var8 < var6.length) {
            ChunkSection var9 = var6[var8];
            if (var9 != null && !var9.isEmpty()) {
               this.sections[var2 * this.sectionsY + var7] = var9.getBlockStateContainer().copy();
            }
         }
      }

      int var13 = Math.max(var3 << 4, this.minX);
      int var14 = Math.min((var3 << 4) + 15, this.minX + this.sizeX - 1);
      int var15 = Math.max(var4 << 4, this.minZ);
      int var10 = Math.min((var4 << 4) + 15, this.minZ + this.sizeZ - 1);

      for (int var11 = var15; var11 <= var10; var11++) {
         for (int var12 = var13; var12 <= var14; var12++) {
            this.surface[(var11 - this.minZ) * this.sizeX + (var12 - this.minX)] = var1.sampleHeightmap(
               Type.WORLD_SURFACE, var12, var11
            );
         }
      }
   }
}
