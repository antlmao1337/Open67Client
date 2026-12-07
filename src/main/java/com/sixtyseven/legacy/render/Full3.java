package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.StorageESPModule;
import com.sixtyseven.loader.contracts.StorageEspContract;
import java.util.List;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.block.TrappedChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class Full3 {
   private static final int O = 16;
   private static final int l = 6000;
   private static final float X = 0.002F;
   private static final RenderHelper6<Full3.DataLB> B = new RenderHelper6<>(48, 80000, 20, 6000);
   private static int k = -1;
   private static double a = Double.NaN;
   private static int b = Integer.MIN_VALUE;

   private Full3() {
   }

   public static void clear() {
      B.clear();
      k = -1;
      a = Double.NaN;
      b = Integer.MIN_VALUE;
   }

   public static int m$0() {
      return B.m$0().size();
   }

   public static long m$1() {
      return B.m$0().stream().filter(var0 -> var0.type() == StorageESPModule.EnumLA.SHULKER).count();
   }

   public static void m$2(StorageESPModule var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ClientWorld var2 = var1.world;
      double var3 = var0.range.get();
      double var5 = var3 * var3;
      int var7 = var0.maxYLevel.m$g();
      int var8 = (int)Math.ceil(var3 / 16.0) + 1;
      int var9 = Math.min(Math.min(16, var8), var1.options.getViewDistance().getValue());
      if (var2 != null && var1.player != null) {
         if (k != var9 || Double.compare(a, var3) != 0 || b != var7) {
            k = var9;
            a = var3;
            b = var7;
            B.m$1();
         }

         B.m$2(var9, (var3x, var4, var5x) -> k(var3x, var5, var7, var4, var5x));
      }
   }

   private static int k(WorldChunk var0, double var1, int var3, List<Full3.DataLB> var4, int var5) {
      ClientPlayerEntity var7 = MinecraftClient.getInstance().player;
      if (var7 != null && var4.size() < var5) {
         ChunkSection[] var8 = var0.getSectionArray();
         int var9 = var0.getBottomSectionCoord();
         int var10 = var0.getPos().getStartX();
         int var11 = var0.getPos().getStartZ();
         int var12 = 0;

         for (int var13 = 0; var13 < var8.length; var13++) {
            int var14 = var9 + var13 << 4;
            if (var14 <= var3) {
               ChunkSection var15 = var8[var13];
               if (!var15.isEmpty() && var15.hasAny(Full3::k)) {
                  int var16 = Math.min(15, var3 - var14);
                  var12 += (var16 + 1) * 256;

                  for (int var17 = 0; var17 <= var16; var17++) {
                     for (int var18 = 0; var18 < 16; var18++) {
                        for (int var19 = 0; var19 < 16; var19++) {
                           StorageESPModule.EnumLA var20 = k(var15.getBlockState(var19, var17, var18).getBlock());
                           if (var20 != null) {
                              int var21 = var10 + var19;
                              int var22 = var14 + var17;
                              int var23 = var11 + var18;
                              if (!(var7.squaredDistanceTo(var21 + 0.5, var22 + 0.5, var23 + 0.5) > var1)) {
                                 var4.add(new Full3.DataLB(var21, var22, var23, var20));
                                 if (var4.size() >= var5) {
                                    return var12;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var12;
      } else {
         return 0;
      }
   }

   public static void render(
      Immediate var0, MatrixStack var1, Vec3d var2, StorageESPModule var3, StorageEspContract var4
   ) {
      var var6 = B.m$0();
      if (!var6.isEmpty()) {
         MinecraftClient var7 = MinecraftClient.getInstance();
         ClientWorld var8 = var7.world;
         ClientPlayerEntity var9 = var7.player;
         if (var8 != null && var9 != null) {
            boolean var10 = var3.mode.is("Full");
            int var11 = Math.max(0, Math.min(255, var3.highlightAlpha.m$g()));
            boolean var12 = var3.m$2s();
            double var13 = var3.range.get();
            double var15 = var13 * var13;
            int var17 = var3.maxYLevel.m$g();
            boolean var18 = var3.tracers.get();
            Mutable var19 = new Mutable();
            long var20 = Long.MIN_VALUE;
            boolean var22 = false;

            for (Full3.DataLB var24 : var6) {
               if (var24.y() <= var17
                  && !(var9.squaredDistanceTo(var24.x() + 0.5, var24.y() + 0.5, var24.z() + 0.5) > var15)) {
                  long var25 = ChunkPos.toLong(var24.x() >> 4, var24.z() >> 4);
                  if (var25 != var20) {
                     var20 = var25;
                     var22 = var8.getChunkManager().isChunkLoaded(var24.x() >> 4, var24.z() >> 4);
                  }

                  BlockState var27 = null;
                  StorageESPModule.EnumLA var28 = var24.type();
                  if (var22) {
                     var27 = var8.getBlockState(var19.set(var24.x(), var24.y(), var24.z()));
                     var28 = k(var27.getBlock());
                     if (var28 == null) {
                        continue;
                     }
                  }

                  if (var3.m$39(var28)) {
                     boolean var29 = var3.m$34(var24.x(), var24.y(), var24.z());
                     if (!var29 || !var12) {
                        int var30 = var4.tint(var3.m$17(var28), var29, var11);
                        int var31 = var30 & 16777215;
                        double var32 = var24.x();
                        double var34 = var24.y();
                        double var36 = var24.z();
                        double var38 = var32 + 1.0;
                        double var40 = var34 + 1.0;
                        double var42 = var36 + 1.0;
                        double var44 = var24.x() + 0.5;
                        double var46 = var24.z() + 0.5;
                        boolean var48 = false;
                        if (var28 == StorageESPModule.EnumLA.CHEST
                           || var28 == StorageESPModule.EnumLA.TRAPPED
                           || var28 == StorageESPModule.EnumLA.ENDER) {
                           double var49 = 0.0625;
                           var32 += var49;
                           var36 += var49;
                           var38 -= var49;
                           var40 -= var49 * 2.0;
                           var42 -= var49;
                           if (var27 != null
                              && (var28 == StorageESPModule.EnumLA.CHEST || var28 == StorageESPModule.EnumLA.TRAPPED)
                              && var27.getBlock() instanceof ChestBlock
                              && var27.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
                              Direction var51 = var27.get(ChestBlock.FACING);
                              ChestType var52 = var27.get(ChestBlock.CHEST_TYPE);
                              Direction var53 = var52 == ChestType.LEFT
                                 ? var51.rotateYClockwise()
                                 : var51.rotateYCounterclockwise();
                              switch (var53) {
                                 case WEST:
                                    var32 = var24.x();
                                    break;
                                 case EAST:
                                    var38 = var24.x() + 1;
                                    break;
                                 case NORTH:
                                    var36 = var24.z();
                                    break;
                                 case SOUTH:
                                    var42 = var24.z() + 1;
                              }

                              var48 = var52 == ChestType.RIGHT;
                              switch (var53) {
                                 case WEST:
                                    var44 = var32;
                                    break;
                                 case EAST:
                                    var44 = var38;
                                    break;
                                 case NORTH:
                                    var46 = var36;
                                    break;
                                 case SOUTH:
                                    var46 = var42;
                              }
                           }
                        }

                        if (var10) {
                           RenderHelper3.m$0(
                              var0,
                              var1,
                              var2,
                              var32 - 0.002F,
                              var34 - 0.002F,
                              var36 - 0.002F,
                              var38 + 0.002F,
                              var40 + 0.002F,
                              var42 + 0.002F,
                              var30
                           );
                        } else {
                           RenderHelper3.m$4(var0, var1, var2, var32, var34, var36, var38, var40, var42, var30, 1.0F);
                        }

                        if (var18 && !var48) {
                           RenderHelper10.add(
                              var44, (var34 + var40) * 0.5, var46, -1275068416 | var31, 1.0F, (float)var13
                           );
                        }
                     }
                  }
               }
            }

            RenderHelper3.m$1(var0);
         }
      }
   }

   private static boolean k(BlockState var0) {
      return k(var0.getBlock()) != null;
   }

   private static StorageESPModule.EnumLA k(Block var0) {
      if (var0 instanceof TrappedChestBlock) {
         return StorageESPModule.EnumLA.TRAPPED;
      } else if (var0 instanceof ChestBlock) {
         return StorageESPModule.EnumLA.CHEST;
      } else if (var0 instanceof EnderChestBlock) {
         return StorageESPModule.EnumLA.ENDER;
      } else if (var0 instanceof ShulkerBoxBlock) {
         return StorageESPModule.EnumLA.SHULKER;
      } else if (var0 instanceof BarrelBlock) {
         return StorageESPModule.EnumLA.BARREL;
      } else if (var0 instanceof SpawnerBlock) {
         return StorageESPModule.EnumLA.SPAWNER;
      } else if (var0 instanceof HopperBlock) {
         return StorageESPModule.EnumLA.HOPPER;
      } else if (var0 instanceof AbstractFurnaceBlock) {
         return StorageESPModule.EnumLA.FURNACE;
      } else if (var0 instanceof BrewingStandBlock) {
         return StorageESPModule.EnumLA.FURNACE;
      } else {
         return var0 instanceof DispenserBlock ? StorageESPModule.EnumLA.HOPPER : null;
      }
   }

   private record DataLB(int x, int y, int z, StorageESPModule.EnumLA type) {
   }
}
