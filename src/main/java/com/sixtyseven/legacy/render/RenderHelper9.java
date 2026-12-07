package com.sixtyseven.legacy.render;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class RenderHelper9 {
   private static final int a = 16;
   private static final int b = 32768;
   private final Predicate<BlockState> k;
   private final int l;
   private final double B;
   private final RenderHelper6<BlockPos> X;

   public RenderHelper9(Predicate<BlockState> var1, int var2, int var3, int var4, double var5) {
      this.k = var1;
      this.l = var3;
      this.B = var5 * var5;
      this.X = new RenderHelper6<>(16, 32768, var2, var4);
   }

   public List<BlockPos> m$0() {
      return this.X.m$0();
   }

   public void clear() {
      this.X.clear();
   }

   public void m$1() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null && var1.player != null) {
         int var2 = Math.min(this.l, var1.options.getViewDistance().getValue());
         this.X.m$2(var2, this::k);
      }
   }

   private int k(WorldChunk var1, List<BlockPos> var2, int var3) {
      ClientPlayerEntity var5 = MinecraftClient.getInstance().player;
      if (var5 != null && var2.size() < var3) {
         ChunkSection[] var6 = var1.getSectionArray();
         int var7 = var1.getBottomSectionCoord();
         int var8 = var1.getPos().getStartX();
         int var9 = var1.getPos().getStartZ();
         short var10 = 0;

         for (int var11 = 0; var11 < var6.length; var11++) {
            ChunkSection var12 = var6[var11];
            if (!var12.isEmpty() && var12.hasAny(this.k)) {
               int var13 = var7 + var11 << 4;
               var10 += 4096;

               for (int var14 = 0; var14 < 16; var14++) {
                  for (int var15 = 0; var15 < 16; var15++) {
                     for (int var16 = 0; var16 < 16; var16++) {
                        if (this.k.test(var12.getBlockState(var16, var14, var15))) {
                           int var17 = var8 + var16;
                           int var18 = var13 + var14;
                           int var19 = var9 + var15;
                           if (!(var5.squaredDistanceTo(var17 + 0.5, var18 + 0.5, var19 + 0.5) > this.B)) {
                              var2.add(new BlockPos(var17, var18, var19));
                              if (var2.size() >= var3) {
                                 return var10;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var10;
      } else {
         return 0;
      }
   }
}
