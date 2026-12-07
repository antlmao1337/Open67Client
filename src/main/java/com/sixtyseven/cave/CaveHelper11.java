package com.sixtyseven.cave;

import com.sixtyseven.module.Keybind;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EmptyBlockView;
import net.minecraft.world.chunk.PalettedContainer;

public final class CaveHelper11 {
   public static final int MAX_RATING = 7;
   static final int[] RATING_CELLS = new int[]{2500, 3800, 5700, 8700, 13000, 20000, 30000};
   private static final int K = 64;
   private static final byte A = 1;
   private static final byte k = 2;
   private static final byte F = 4;
   private static final byte o = 8;
   private static final byte E = 16;
   private static final byte r = 32;
   private static final byte h = 64;
   private static final byte X = -128;
   private static final byte l = 1;
   private static final byte L = 2;
   private static final byte B = 3;
   private static final byte x = 4;
   private static byte[] D = new byte[0];
   private final CaveHelper5 u = new CaveHelper5();
   private byte[] m = new byte[0];
   private byte[] b = new byte[0];
   private byte[] n = new byte[0];
   private int a;
   private int I;
   private int q;
   private int O;
   private int t;

   public static int m$0(int var0) {
      int var2 = 0;

      for (int var6 : RATING_CELLS) {
         if (var0 >= var6) {
            var2++;
         }
      }

      return var2;
   }

   public CaveHelper11.CavesData m$1(CaveHelper6 var1) {
      long var4;
      label27: {
         var4 = System.nanoTime();
         this.a = var1.sizeX;
         this.I = var1.sizeY;
         this.q = var1.sizeZ;
         this.O = this.a * this.q;
         this.t = this.O * this.I;
         if (this.m.length < this.t) {
            this.m = new byte[this.t];
            this.b = new byte[this.t];
            this.n = new byte[this.t];
            if (true) {
               break label27;
            }

            int var3 = 0;
            Keybind.r = ++var3;
         }

         Arrays.fill(this.m, 0, this.t, (byte)0);
      }

      this.k(var1);
      ArrayList var6 = new ArrayList();
      if (var1.tunnelLength > 0) {
         this.u.m$0(var1, this.m, this.a, this.I, this.q, var1.tunnelLength, var6);
      }

      this.k();
      this.X();
      int[] var7 = this.k_arr(var1);
      boolean[] var8 = this.k(var7);
      ArrayList var9 = new ArrayList();

      for (IntArrayList var11 : this.k_list()) {
         var9.add(this.k(var1, var11, var7));
         if (false) {
            break;
         }
      }

      return new CaveHelper11.CavesData(
         List.copyOf(var9),
         var8,
         List.copyOf(var6),
         var1.minX,
         var1.minY,
         var1.minZ,
         var1.minX + this.a - 1,
         var1.minY + this.I - 1,
         var1.minZ + this.q - 1,
         System.nanoTime() - var4
      );
   }

   private void k(CaveHelper6 var1) {
      for (int var3 = 0; var3 < var1.chunksZ; var3++) {
         for (int var4 = 0; var4 < var1.chunksX; var4++) {
            int var5 = var3 * var1.chunksX + var4;
            if (var1.loaded[var5]) {
               int var6 = var1.chunkMinX + var4 << 4;
               int var7 = var1.chunkMinZ + var3 << 4;
               int var8 = Math.max(var6, var1.minX);
               int var9 = Math.min(var6 + 15, var1.minX + this.a - 1);
               int var10 = Math.max(var7, var1.minZ);
               int var11 = Math.min(var7 + 15, var1.minZ + this.q - 1);

               for (int var12 = 0; var12 < var1.sectionsY; var12++) {
                  PalettedContainer var13 = var1.sections[var5 * var1.sectionsY + var12];
                  int var14 = var1.sectionMinY + var12 << 4;
                  int var15 = Math.max(var14, var1.minY);
                  int var16 = Math.min(var14 + 15, var1.minY + this.I - 1);

                  for (int var17 = var15; var17 <= var16; var17++) {
                     for (int var18 = var10; var18 <= var11; var18++) {
                        int var19 = ((var17 - var1.minY) * this.q + (var18 - var1.minZ)) * this.a - var1.minX;
                        int var20 = (var18 - var1.minZ) * this.a - var1.minX;
                        int var21 = var8;

                        while (var21 <= var9) {
                           byte var22 = 1;
                           byte var23 = var13 == null
                              ? 1
                              : k((BlockState)var13.get(var21 & 15, var17 & 15, var18 & 15));
                           if (var23 == 1 || var23 == 4) {
                              var22 = (byte)(var22 | (var17 > var1.surface[var20 + var21] ? 4 : 2));
                              if (var23 == 4) {
                                 var22 = (byte)(var22 | 64);
                              }
                           } else if (var23 == 3) {
                              var22 |= -128;
                           }

                           this.m[var19 + var21] = var22;
                           var21++;
                           if (false) {
                              break;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static byte k(BlockState var0) {
      int var2 = Block.STATE_IDS.getRawId(var0);
      if (var2 < 0) {
         return 2;
      } else {
         byte[] var3 = D;
         if (var2 >= var3.length) {
            D = var3 = Arrays.copyOf(var3, Math.max(var2 + 1, Block.STATE_IDS.size()));
         }

         int var4 = var3[var2];
         if (var4 == 0) {
            if (!k_bool(var0)) {
               var4 = X(var0) ? 3 : 2;
            } else {
               var4 = !var0.isIn(BlockTags.RAILS) && !var0.isOf(Blocks.COBWEB) ? 1 : 4;
            }

            var3[var2] = (byte)var4;
         }

         return (byte)var4;
      }
   }

   private static boolean X(BlockState var0) {
      if (!var0.isIn(BlockTags.PLANKS)
         && !var0.isIn(BlockTags.WOODEN_FENCES)
         && !var0.isIn(BlockTags.LOGS)
         && !var0.isIn(BlockTags.STONE_BRICKS)) {
         Block var1 = var0.getBlock();
         return var1 == Blocks.INFESTED_STONE_BRICKS
            || var1 == Blocks.INFESTED_MOSSY_STONE_BRICKS
            || var1 == Blocks.INFESTED_CRACKED_STONE_BRICKS
            || var1 == Blocks.INFESTED_CHISELED_STONE_BRICKS
            || var1 == Blocks.DEEPSLATE_BRICKS
            || var1 == Blocks.CRACKED_DEEPSLATE_BRICKS
            || var1 == Blocks.DEEPSLATE_TILES
            || var1 == Blocks.CRACKED_DEEPSLATE_TILES
            || var1 == Blocks.POLISHED_DEEPSLATE
            || var1 == Blocks.CHISELED_DEEPSLATE
            || var1 == Blocks.TUFF_BRICKS
            || var1 == Blocks.POLISHED_TUFF
            || var1 == Blocks.CHISELED_TUFF
            || var1 == Blocks.CHISELED_TUFF_BRICKS
            || var1 == Blocks.IRON_BARS;
      } else {
         return true;
      }
   }

   private static boolean k_bool(BlockState var0) {
      return var0.isAir()
         ? true
         : var0.getFluidState().isEmpty() && var0.getCollisionShape(EmptyBlockView.INSTANCE, BlockPos.ORIGIN).isEmpty();
   }

   private void k() {
      int var2 = 0;

      while (var2 < this.t) {
         this.b[var2] = (byte)((this.m[var2] & 2) != 0 ? 1 : 0);
         var2++;
         if (false) {
            break;
         }
      }

      this.k(this.b, this.n, 0);
      this.k(this.n, this.b, 1);
      this.k(this.b, this.n, 2);

      for (int var3 = 0; var3 < this.t; var3++) {
         if (this.n[var3] != 0) {
            this.m[var3] = (byte)(this.m[var3] | 8);
         }
      }
   }

   private void k(byte[] var1, byte[] var2, int var3) {
      int var5 = var3 == 0 ? 1 : (var3 == 1 ? this.a : this.O);
      int var6 = var3 == 0 ? this.a : (var3 == 1 ? this.q : this.I);
      int var7 = 0;

      for (int var8 = 0; var8 < this.I; var8++) {
         for (int var9 = 0; var9 < this.q; var9++) {
            int var10 = 0;

            while (var10 < this.a) {
               int var11 = var3 == 0 ? var10 : (var3 == 1 ? var9 : var8);
               var2[var7] = var11 != 0 && var11 != var6 - 1
                  ? (byte)(var1[var7 - var5] & var1[var7] & var1[var7 + var5])
                  : 0;
               var10++;
               var7++;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   private void X() {
      for (int var2 = 0; var2 < this.t; var2++) {
         if ((this.m[var2] & 8) != 0) {
            int var3 = this.n[var2 - 1]
               + this.n[var2 + 1]
               + this.n[var2 - this.a]
               + this.n[var2 + this.a]
               + this.n[var2 - this.O]
               + this.n[var2 + this.O];
            if (var3 <= 2) {
               this.m[var2] = (byte)(this.m[var2] & -9);
            }
         }
      }
   }

   private int[] k_arr(CaveHelper6 var1) {
      int[] var3 = new int[var1.anchors.length / 3];

      for (int var4 = 0; var4 < var3.length; var4++) {
         int var5 = var1.anchors[var4 * 3] - var1.minX;
         int var6 = var1.anchors[var4 * 3 + 1] - var1.minY;
         int var7 = var1.anchors[var4 * 3 + 2] - var1.minZ;
         if (var5 >= 0 && var5 < this.a && var6 >= 0 && var6 < this.I && var7 >= 0 && var7 < this.q) {
            int var8 = (var6 * this.q + var7) * this.a + var5;
            var3[var4] = var8;
            this.m[var8] = (byte)(this.m[var8] | 32);
         } else {
            var3[var4] = -1;
         }
      }

      return var3;
   }

   private boolean[] k(int[] var1) {
      boolean[] var3 = new boolean[var1.length];
      int var4 = 0;

      while (var4 < var3.length) {
         int var5 = var1[var4];
         var3[var4] = var5 >= 0 && (this.m[var5] & 8) == 0 && this.k(var5);
         var4++;
         if (false) {
            break;
         }
      }

      return var3;
   }

   private boolean k(int var1) {
      int var3 = var1 % this.a;
      int var4 = var1 / this.a % this.q;
      boolean var2 = false;
      int var5 = var1 / this.O;
      if (var3 != 0 && var3 != this.a - 1 && var4 != 0 && var4 != this.q - 1 && var5 != 0 && var5 != this.I - 1) {
         int var6 = -this.O;

         int var10000;
         while (true) {
            if (var6 <= this.O) {
               var10000 = this.a;
               if (var2) {
                  break;
               }

               int var7 = -this.a;

               label53: {
                  while (var7 <= this.a) {
                     if (var2) {
                        break label53;
                     }

                     int var8 = -1;

                     while (true) {
                        if (var8 <= 1) {
                           var10000 = this.m[var1 + var6 + var7 + var8];
                           if (var2) {
                              break;
                           }

                           if ((var10000 & 1) == 0) {
                              return false;
                           }

                           var8++;
                           if (!var2) {
                              continue;
                           }
                        }

                        var10000 = var7 + this.a;
                        break;
                     }

                     var7 = var10000;
                     if (var2) {
                        break;
                     }
                  }

                  var6 += this.O;
               }

               if (!var2) {
                  continue;
               }
            }

            var10000 = 1;
            break;
         }

         return var10000 != 0;
      } else {
         return false;
      }
   }

   private List<IntArrayList> k_list() {
      ArrayList<IntArrayList> var2 = new ArrayList<>();
      int[] var3 = new int[]{1, -1, this.a, -this.a, this.O, -this.O};

      for (int var4 = 0; var4 < this.t; var4++) {
         if ((this.m[var4] & 24) == 8) {
            IntArrayList var5 = new IntArrayList();
            this.m[var4] = (byte)(this.m[var4] | 16);
            var5.add(var4);
            int var6 = 0;

            label46:
            while (var6 < var5.size()) {
               int var7 = var5.getInt(var6);

               for (int var11 : var3) {
                  int var12 = var7 + var11;
                  if (false) {
                     continue label46;
                  }

                  if ((this.m[var12] & 24) == 8) {
                     this.m[var12] = (byte)(this.m[var12] | 16);
                     var5.add(var12);
                  }
               }

               var6++;
            }

            if (var5.size() >= RATING_CELLS[0]) {
               var2.add(var5);
            }
         }
      }

      var2.sort((var0, var1) -> Integer.compare(var1.size(), var0.size()));
      return (List<IntArrayList>)(var2.size() > 64 ? var2.subList(0, 64) : var2);
   }

   private CaveHelper11.CellsData k(CaveHelper6 var1, IntArrayList var2, int[] var3) {
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.0;
      int var11 = Integer.MAX_VALUE;
      int var12 = Integer.MAX_VALUE;
      int var13 = Integer.MAX_VALUE;
      int var14 = -1;
      int var15 = -1;
      int var16 = -1;
      int var17 = var2.size();
      boolean var18 = false;
      IntArrayList var19 = new IntArrayList();

      for (int var20 = 0; var20 < var17; var20++) {
         int var21 = var2.getInt(var20);
         int var22 = var21 % this.a;
         int var23 = var21 / this.a % this.q;
         int var24 = var21 / this.O;
         var5 += var22;
         var9 += var23;
         var7 += var24;
         var11 = Math.min(var11, var22);
         var12 = Math.min(var12, var24);
         var13 = Math.min(var13, var23);
         var14 = Math.max(var14, var22);
         var15 = Math.max(var15, var24);
         var16 = Math.max(var16, var23);
         var18 = var18 || this.k(var1, var21, var22, var24, var23);
         if ((this.m[var21] & 32) != 0) {
            for (int var25 = 0; var25 < var3.length; var25++) {
               if (var3[var25] == var21) {
                  var19.add(var25);
               }
            }
         }
      }

      var5 /= var17;
      var7 /= var17;
      var9 /= var17;
      int var36 = var2.getInt(0);
      double var37 = Double.MAX_VALUE;

      for (int var38 = 0; var38 < var17; var38++) {
         int var41 = var2.getInt(var38);
         double var42 = var41 % this.a - var5;
         double var27 = var41 / this.a % this.q - var9;
         double var29 = var41 / this.O - var7;
         double var31 = var42 * var42 + var29 * var29 + var27 * var27;
         if (var31 < var37) {
            var37 = var31;
            var36 = var41;
         }
      }

      int var39 = 0;

      while (var39 < 3 && var36 + this.O < this.t && (this.m[var36 + this.O] & 8) != 0) {
         var36 += this.O;
         var39++;
         if (false) {
            break;
         }
      }

      var39 = var36;

      while (var39 - this.O >= 0 && (this.m[var39 - this.O] & 2) != 0) {
         var39 -= this.O;
      }

      return new CaveHelper11.CellsData(
         var17,
         var18,
         var1.minX + var36 % this.a,
         var1.minY + var36 / this.O,
         var1.minZ + var36 / this.a % this.q,
         var1.minY + var39 / this.O,
         var1.minX + var11 - 1,
         var1.minY + var12 - 1,
         var1.minZ + var13 - 1,
         var1.minX + var14 + 1,
         var1.minY + var15 + 1,
         var1.minZ + var16 + 1,
         var19.toIntArray()
      );
   }

   private boolean k(CaveHelper6 var1, int var2, int var3, int var4, int var5) {
      if (var3 > 1 && var3 < this.a - 2 && var5 > 1 && var5 < this.q - 2) {
         return (var4 > 1 || var1.worldFloor) && (var4 < this.I - 2 || var1.worldRoof)
            ? (this.m[var2 - 2] & 1) == 0
               || (this.m[var2 + 2] & 1) == 0
               || (this.m[var2 - 2 * this.a] & 1) == 0
               || (this.m[var2 + 2 * this.a] & 1) == 0
            : true;
      } else {
         return true;
      }
   }

   public record CavesData(
      List<CaveHelper11.CellsData> caves,
      boolean[] blocked,
      List<CaveHelper11.DataLC> tunnels,
      int minX,
      int minY,
      int minZ,
      int maxX,
      int maxY,
      int maxZ,
      long nanos
   ) {
      public boolean covers(double var1, double var3, double var5, double var7) {
         return var1 >= this.minX + var7
            && var1 <= this.maxX + 1 - var7
            && var5 >= this.minZ + var7
            && var5 <= this.maxZ + 1 - var7
            && var3 >= this.minY + var7
            && var3 <= this.maxY + 1 - var7;
      }
   }

   public record CellsData(
      int cells,
      boolean cut,
      int x,
      int y,
      int z,
      int floorY,
      int minX,
      int minY,
      int minZ,
      int maxX,
      int maxY,
      int maxZ,
      int[] known
   ) {
   }

   public record DataLC(
      int y, double ax, double az, double bx, double bz, CaveHelper11.EnumLE endA, CaveHelper11.EnumLE endB
   ) {
      public double length() {
         return Math.hypot(this.bx - this.ax, this.bz - this.az);
      }
   }

   public static enum EnumLE {
      OPEN,
      DEAD,
      EDGE;
   }
}
