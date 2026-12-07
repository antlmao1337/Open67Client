package com.sixtyseven.audio.effects;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import net.minecraft.block.BeehiveBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;

public final class EffectsHelper {
   private EffectsHelper() {
   }

   public static boolean m$2(BlockState var0, int var1) {
      int var2 = m$0(var0);
      return var2 >= 0 && (var1 & 1 << var2) != 0;
   }

   public static int m$0(BlockState var0) {
      Block var1 = var0.getBlock();
      if (var1 == Blocks.AMETHYST_CLUSTER || m$1(var0)) {
         return 0;
      } else if (var1 == Blocks.KELP) {
         return 1;
      } else if (var1 == Blocks.CAVE_VINES) {
         return 2;
      } else if (var1 == Blocks.VINE) {
         return 3;
      } else if (var1 == Blocks.BAMBOO) {
         return 4;
      } else if (var1 == Blocks.COCOA) {
         return 5;
      } else {
         return var1 == Blocks.BEE_NEST ? 6 : -1;
      }
   }

   public static int m$4(ClientWorld var0, Mutable var1, BlockState var2, int var3) {
      return switch (var3) {
         case 0 -> {
            if (var2.isOf(Blocks.AMETHYST_CLUSTER)) {
               yield 1;
            } else if (!var2.contains(Properties.FACING)) {
               yield 0;
            } else {
               Direction var7 = var2.get(Properties.FACING);
               yield var0.getBlockState(var1.move(var7.getOpposite())).isOf(Blocks.BUDDING_AMETHYST) ? -1 : 1;
            }
         }
         case 1 -> var2.get(Properties.AGE_25) != 25 && var0.getBlockState(var1.move(Direction.UP)).isOf(Blocks.WATER)
            ? -1
            : 1;
         case 2 -> var2.get(Properties.AGE_25) != 25 && var0.getBlockState(var1.move(Direction.DOWN)).isAir() ? -1 : 1;
         case 3 -> {
            BlockState var6 = var0.getBlockState(var1.move(Direction.DOWN));
            yield var6.isOf(Blocks.VINE) ? 0 : (!var6.isAir() ? 1 : (k(var2) ? -1 : 1));
         }
         case 4 -> k(var0, var1, var2);
         case 5 -> var2.get(Properties.AGE_2) == 2 ? 1 : -1;
         case 6 -> var2.get(BeehiveBlock.HONEY_LEVEL) == 5 ? 1 : -1;
         default -> 0;
      };
   }

   private static boolean k(BlockState var0) {
      return var0.get(Properties.NORTH)
         || var0.get(Properties.EAST)
         || var0.get(Properties.SOUTH)
         || var0.get(Properties.WEST);
   }

   private static int k(ClientWorld var0, Mutable var1, BlockState var2) {
      int var4 = var1.getX();
      int var5 = var1.getY();
      int var6 = var1.getZ();
      BlockState var7 = var0.getBlockState(var1.move(Direction.UP));
      if (var7.isOf(Blocks.BAMBOO)) {
         return 0;
      } else if (var2.get(Properties.STAGE) == 1) {
         return 1;
      } else if (var7.isAir() && var0.getBaseLightLevel(var1, 0) >= 9) {
         int var8 = 1;

         while (var8 < 16 && var0.getBlockState(var1.set(var4, var5 - var8, var6)).isOf(Blocks.BAMBOO)) {
            var8++;
         }

         return var8 < 16 ? -1 : 0;
      } else {
         return 0;
      }
   }

   public static boolean m$1(BlockState var0) {
      Block var1 = var0.getBlock();
      return var1 == Blocks.SMALL_AMETHYST_BUD
         || var1 == Blocks.MEDIUM_AMETHYST_BUD
         || var1 == Blocks.LARGE_AMETHYST_BUD;
   }

   public static boolean m$3(Long2IntOpenHashMap var0, long var1, int var3, int var4) {
      int var6 = ChunkPos.getPackedX(var1);
      int var7 = ChunkPos.getPackedZ(var1);
      int var8 = -var4;
      boolean var5 = false;

      int var10000;
      while (true) {
         if (var8 <= var4) {
            var10000 = var4;
            if (var5) {
               break;
            }

            int var9 = -var4;

            label37: {
               while (var9 <= var4) {
                  if (var5) {
                     break label37;
                  }

                  if ((var8 != 0 || var9 != 0) && var0.get(ChunkPos.toLong(var6 + var8, var7 + var9)) > var3) {
                     return false;
                  }

                  var9++;
                  if (var5) {
                     break;
                  }
               }

               var8++;
            }

            if (!var5) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return var10000 != 0;
   }
}
