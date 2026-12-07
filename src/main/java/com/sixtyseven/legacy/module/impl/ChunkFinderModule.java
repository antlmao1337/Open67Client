package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper8;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkFinderModule extends Keybind {
   private static final int m = 200;
   private static final int t = 8;
   public final SettingHelper3 mergeRadius = this.m$5(
      new SettingHelper3(
         "Merge Radius",
         "Hives within this many chunks of each other merge to one middle flag",
         4.0,
         1.0,
         8.0,
         1.0,
         " ch"
      )
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Thin lines from the crosshair to each flagged chunk", true)
   );
   private final Set<Long> o = ConcurrentHashMap.newKeySet();
   private final Set<Long> E = ConcurrentHashMap.newKeySet();
   private final Map<Long, Integer> x = new ConcurrentHashMap<>();
   private volatile Set<Long> u = Set.of();
   private int I;
   private int A;
   private boolean s;
   private int D;

   public ChunkFinderModule() {
      super(
         "Chunk Finder",
         "Highlights Donut SMP chunks that match a rare world signal worth checking.",
         LegacyCategory.RENDER
      );
   }

   @Override
   protected void m$42() {
      this.clear();
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world != null && var2.player != null) {
         this.A++;
         int var3 = var2.options.getViewDistance().getValue();
         ChunkPos var4 = var2.player.getChunkPos();
         int var5 = var3 * 2 + 1;
         int var6 = var5 * var5;
         if (var6 > 0) {
            for (int var7 = 0; var7 < 8; var7++) {
               int var8 = this.I % var6;
               this.I = (this.I + 1) % var6;
               int var9 = var8 % var5 - var3;
               int var10 = var8 / var5 - var3;
               int var11 = var4.x + var9;
               int var12 = var4.z + var10;
               WorldChunk var13 = var2.world.getChunkManager().getWorldChunk(var11, var12, false);
               if (var13 != null && !var13.isEmpty()) {
                  long var14 = ChunkPos.toLong(var11, var12);
                  this.x.putIfAbsent(var14, this.A);
                  boolean var16 = this.A - this.x.get(var14) >= 200;
                  if (var16 && k(var13)) {
                     if (this.o.add(var14)) {
                        this.s = true;
                     }

                     if (this.E.add(var14)) {
                        this.k(new ChunkPos(var11, var12));
                     }
                  } else if (this.o.remove(var14)) {
                     this.s = true;
                  }
               }
            }

            if (this.o.removeIf(var2x -> k(var2x, var4, var3))) {
               this.s = true;
            }

            this.x.keySet().removeIf(var2x -> k(var2x, var4, var3));
            if (this.s || this.mergeRadius.m$g() != this.D) {
               this.k();
            }
         }
      }
   }

   private void k() {
      this.s = false;
      this.D = this.mergeRadius.m$g();
      var var2 = new HashSet<>(this.o);
      if (var2.size() < 2) {
         this.u = Set.copyOf(var2);
      } else {
         int var3 = Math.max(1, this.D);
         HashSet var4 = new HashSet();
         HashSet var5 = new HashSet();

         for (long var7 : var2) {
            if (var5.add(var7)) {
               ArrayList var9 = new ArrayList();
               ArrayDeque var10 = new ArrayDeque();
               var10.add(var7);

               while (!var10.isEmpty()) {
                  long var11 = (Long)var10.poll();
                  var9.add(var11);
                  int var13 = ChunkPos.getPackedX(var11);
                  int var14 = ChunkPos.getPackedZ(var11);

                  for (int var15 = -var3; var15 <= var3; var15++) {
                     for (int var16 = -var3; var16 <= var3; var16++) {
                        if (var15 != 0 || var16 != 0) {
                           long var17 = ChunkPos.toLong(var13 + var15, var14 + var16);
                           if (var2.contains(var17) && var5.add(var17)) {
                              var10.add(var17);
                           }
                        }
                     }
                  }
               }

               var4.add(var9.size() == 1 ? (Long)var9.get(0) : this.k(var9));
            }
         }

         this.u = Set.copyOf(var4);
      }
   }

   protected int m$3n(long var1, int var3) {
      return (int)Math.round((double)var1 / var3);
   }

   private long k(List<Long> var1) {
      long var3 = 0L;
      long var5 = 0L;

      for (long var8 : var1) {
         var3 += ChunkPos.getPackedX(var8);
         var5 += ChunkPos.getPackedZ(var8);
         if (false) {
            break;
         }
      }

      int var10 = this.m$3n(var3, var1.size());
      int var11 = this.m$3n(var5, var1.size());
      return ChunkPos.toLong(var10, var11);
   }

   private static boolean k(WorldChunk var0) {
      for (ChunkSection var5 : var0.getSectionArray()) {
         if (var5 != null && !var5.isEmpty() && var5.getBlockStateContainer().hasAny(ChunkFinderModule::k)) {
            for (int var6 = 0; var6 < 16; var6++) {
               for (int var7 = 0; var7 < 16; var7++) {
                  for (int var8 = 0; var8 < 16; var8++) {
                     if (k(var5.getBlockState(var6, var8, var7))) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean k(BlockState var0) {
      return (var0.isOf(Blocks.BEEHIVE) || var0.isOf(Blocks.BEE_NEST))
         && var0.contains(Properties.HONEY_LEVEL)
         && var0.get(Properties.HONEY_LEVEL) == 5;
   }

   private static boolean k(long var0, ChunkPos var2, int var3) {
      return Math.abs(ChunkPos.getPackedX(var0) - var2.x) > var3 || Math.abs(ChunkPos.getPackedZ(var0) - var2.z) > var3;
   }

   private void k(ChunkPos var1) {
      ComponentsHelper5.m$1(
         ComponentsHelper5.EnumLB.INFO,
         57593,
         "67client",
         "Chunk Finder · X " + var1.getCenterX() + " Z " + var1.getCenterZ()
      );
   }

   public Set<Long> m$1x() {
      return this.u;
   }

   public void clear() {
      this.o.clear();
      this.E.clear();
      this.x.clear();
      this.u = Set.of();
      this.I = 0;
      this.A = 0;
      this.s = false;
      this.D = this.mergeRadius.m$g();
   }
}
