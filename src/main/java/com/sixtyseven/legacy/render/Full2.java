package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.BlockESPModule;
import com.sixtyseven.legacy.setting.SettingHelper4;
import com.sixtyseven.loader.contracts.BlockEspContract;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class Full2 {
   private static final int k = 12;
   private static final int r = 8000;
   private static final double b = 0.002;
   private static final RenderHelper6<Full2.DataLA> X = new RenderHelper6<>(48, 80000, 20, 8000);
   private static Set<Block> B = Set.of();
   private static final Map<Block, Integer> l = new HashMap<>();
   private static int O;
   private static int q = Integer.MIN_VALUE;
   private static int a = Integer.MIN_VALUE;

   private Full2() {
   }

   public static void clear() {
      X.clear();
      B = Set.of();
      l.clear();
      q = Integer.MIN_VALUE;
      a = Integer.MIN_VALUE;
   }

   public static int m$0() {
      return X.m$0().size();
   }

   public static void m$1(BlockESPModule var0) {
      HashSet var2 = new HashSet();

      for (SettingHelper4.NestedLA var4 : var0.targets.m$1d()) {
         if (var4.enabled.get() && var4.block() != null) {
            var2.add(var4.block());
         }
      }

      if (var2.isEmpty()) {
         X.clear();
         B = Set.of();
      } else {
         int var8 = var0.maxYLevel.m$g();
         MinecraftClient var9 = MinecraftClient.getInstance();
         if (var9.player != null) {
            int var5 = Math.min(var8, var9.player.getBlockY()) >> 4;
            if (!var2.equals(B) || q != var8 || a != var5) {
               B = Set.copyOf(var2);
               q = var8;
               a = var5;
               X.m$1();
            }

            int var6 = var0.rangeExtraChunks.m$g();
            int var7 = Math.min(12, MinecraftClient.getInstance().options.getViewDistance().getValue() + var6);
            X.m$2(var7, (var2x, var3, var4x) -> k(var2x, var8, var5, var3, var4x), Full2::k);
         }
      }
   }

   private static void k() {
      int var1 = Math.max(1, 8000 / (2 * B.size()));
      l.clear();
      Iterator var2 = B.iterator();

      while (true) {
         if (var2.hasNext()) {
            Block var3 = (Block)var2.next();
            l.put(var3, var1);
            if (true) {
               continue;
            }
            break;
         }

         O = Math.max(0, 8000 - var1 * B.size());
         break;
      }
   }

   private static boolean k(Block var0) {
      return O > 0 ? B.contains(var0) : l.containsKey(var0);
   }

   private static int k(WorldChunk var0, int var1, int var2, List<Full2.DataLA> var3, int var4) {
      if (var3.size() >= var4) {
         return 0;
      } else {
         ChunkSection[] var6 = var0.getSectionArray();
         int var7 = var0.getBottomSectionCoord();
         int var8 = var0.getPos().getStartX();
         int var9 = var0.getPos().getStartZ();
         int var10 = 0;
         int var11 = Math.clamp((long)(var2 - var7), 0, var6.length - 1);
         int var12 = Math.max(var11, var6.length - 1 - var11);

         for (int var13 = 0; var13 <= var12 * 2; var13++) {
            int var14 = (var13 & 1) == 0 ? var11 + var13 / 2 : var11 - (var13 + 1) / 2;
            if (var14 >= 0 && var14 < var6.length) {
               int var15 = var7 + var14 << 4;
               if (var15 <= var1) {
                  ChunkSection var16 = var6[var14];
                  if (!var16.isEmpty() && var16.hasAny(var0x -> k(var0x.getBlock()))) {
                     int var17 = Math.min(15, var1 - var15);
                     var10 += (var17 + 1) * 256;

                     for (int var18 = 0; var18 <= var17; var18++) {
                        for (int var19 = 0; var19 < 16; var19++) {
                           for (int var20 = 0; var20 < 16; var20++) {
                              Block var21 = var16.getBlockState(var20, var18, var19).getBlock();
                              if (k(var21)) {
                                 Integer var22 = l.get(var21);
                                 if (var22 == null) {
                                    O--;
                                 } else if (var22 == 1) {
                                    l.remove(var21);
                                 } else {
                                    l.put(var21, var22 - 1);
                                 }

                                 var3.add(new Full2.DataLA(var8 + var20, var15 + var18, var9 + var19, var21));
                                 if (var3.size() >= var4) {
                                    return var10;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var10;
      }
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, BlockESPModule var3, BlockEspContract var4) {
      var var6 = X.m$0();
      if (!var6.isEmpty()) {
         MinecraftClient var7 = MinecraftClient.getInstance();
         ClientWorld var8 = var7.world;
         if (var8 != null) {
            HashMap var9 = new HashMap();

            for (SettingHelper4.NestedLA var11 : var3.targets.m$1d()) {
               if (var11.enabled.get() && var11.block() != null) {
                  var9.put(var11.block(), var11.color.get());
               }
            }

            if (!var9.isEmpty()) {
               int var26 = Math.clamp((long)var3.highlightAlpha.m$g(), 0, 255);
               boolean var27 = var3.mode.is("Full");
               boolean var12 = var3.tracers.get();
               int var13 = var3.maxYLevel.m$g();
               float var14 = (var7.options.getViewDistance().getValue() + var3.rangeExtraChunks.m$g()) * 16.0F;
               Mutable var15 = new Mutable();
               long var16 = Long.MIN_VALUE;
               boolean var18 = false;

               for (Full2.DataLA var20 : var6) {
                  if (var20.y() <= var13) {
                     Integer var21 = (Integer)var9.get(var20.block());
                     if (var21 != null) {
                        long var22 = ChunkPos.toLong(var20.x() >> 4, var20.z() >> 4);
                        if (var22 != var16) {
                           var16 = var22;
                           var18 = var8.getChunkManager().isChunkLoaded(var20.x() >> 4, var20.z() >> 4);
                        }

                        if (var18) {
                           BlockState var24 = var8.getBlockState(var15.set(var20.x(), var20.y(), var20.z()));
                           if (var24.getBlock() != var20.block()) {
                              continue;
                           }
                        }

                        int var28 = var21 & 16777215;
                        int var25 = var4.tint(var21, var26);
                        if (var27) {
                           RenderHelper3.m$0(
                              var0,
                              var1,
                              var2,
                              var20.x() - 0.002,
                              var20.y() - 0.002,
                              var20.z() - 0.002,
                              var20.x() + 1 + 0.002,
                              var20.y() + 1 + 0.002,
                              var20.z() + 1 + 0.002,
                              var25
                           );
                        } else {
                           RenderHelper3.m$4(
                              var0,
                              var1,
                              var2,
                              var20.x(),
                              var20.y(),
                              var20.z(),
                              var20.x() + 1,
                              var20.y() + 1,
                              var20.z() + 1,
                              var25,
                              1.0F
                           );
                        }

                        if (var12) {
                           RenderHelper10.add(
                              var20.x() + 0.5, var20.y() + 0.5, var20.z() + 0.5, -1275068416 | var28, 1.0F, var14
                           );
                        }
                     }
                  }
               }

               RenderHelper3.m$1(var0);
            }
         }
      }
   }

   private record DataLA(int x, int y, int z, Block block) {
   }
}
