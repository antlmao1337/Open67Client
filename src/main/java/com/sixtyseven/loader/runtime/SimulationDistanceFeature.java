package com.sixtyseven.loader.runtime;

import com.sixtyseven.audio.effects.EffectsHelper;
import com.sixtyseven.audio.effects.EffectsHelper2;
import com.sixtyseven.audio.effects.EffectsHelper4;
import com.sixtyseven.audio.internal.InternalHelper;
import com.sixtyseven.legacy.render.RenderHelper3;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.StorageEspBypassContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.shader.ShaderHelper2;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class SimulationDistanceFeature extends Keybind {
   private static final String[] h = new String[]{
      "minecraft:amethyst_cluster",
      "minecraft:kelp",
      "minecraft:cave_vines",
      "minecraft:vine",
      "minecraft:bamboo",
      "minecraft:cocoa",
      "minecraft:bee_nest"
   };
   private final SimulationDistanceFeature.HeatData[] E = new SimulationDistanceFeature.HeatData[h.length];
   private final SettingHelper4 w = this.number("Simulation Distance", 5.0, 2.0, 16.0, 1.0, " chunks");
   private final SettingHelper4 D = this.number("Sensitivity", 6.0, 1.0, 20.0, 1.0, "");
   private final SettingHelper7[] t = new SettingHelper7[]{
      null,
      this.m$o("Kelp", true),
      this.m$o("Cave Vines", true),
      this.m$o("Vines", true),
      this.m$o("Bamboo", true),
      this.m$o("Cocoa", true),
      this.m$o("Bee Nests", true)
   };
   private final SettingHelper10 m = this.color("Chunk Color", 1627349944);
   private final SettingHelper7 Z = this.m$o("Tracers", true);
   private final EffectsHelper2 n = new EffectsHelper2();
   private final EffectsHelper4 s = new EffectsHelper4();
   private final LongLinkedOpenHashSet F = new LongLinkedOpenHashSet();
   private final Long2ObjectOpenHashMap<SimulationDistanceFeature.GrownData> f = new Long2ObjectOpenHashMap<>();
   private final LongOpenHashSet I = new LongOpenHashSet();
   private final LongOpenHashSet V = new LongOpenHashSet();
   private static SimulationDistanceFeature o;
   private ClientWorld K;
   private int x;
   private int y;
   private int L;
   private int u;
   private boolean A;

   SimulationDistanceFeature() {
      super(
         ModuleKey.SUS_CHUNK_FINDER_V2.label,
         ModuleCategory.WORLD,
         "Find areas with sustained growth in loaded chunks."
      );
      o = this;
      Arrays.setAll(this.E, var0 -> new SimulationDistanceFeature.HeatData());
      ClientChunkEvents.CHUNK_LOAD.register((var1, var2) -> {
         if (var1 == this.K) {
            this.F.add(var2.getPos().toLong());
         }
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((var1, var2) -> {
         if (var1 == this.K) {
            long var3 = var2.getPos().toLong();
            this.F.remove(var3);
            this.A = this.A | this.I.remove(var3);
            this.k(var3, null);
         }
      });
      ShaderHelper2.m$0(this::X);
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (this.isEnabled() && this.K != null && this.K == MinecraftClient.getInstance().world) {
            InternalHelper.m$0(var1, var2, var3);

            try {
               this.n.m$0(this.V, this.m.color(), 0.0F);
               if (this.Z.on()) {
                  this.s.m$0(this.V, 63.0, this.m.color() | 0xFF000000);
               }

               if (!this.V.isEmpty()) {
                  RenderHelper3.m$1(var1);
               }
            } finally {
               InternalHelper.m$2();
            }
         }
      });
   }

   public static void m$l(ClientWorld var0, BlockPos var1) {
      if (o != null && o.K == var0) {
         o.F.add(ChunkPos.toLong(var1));
      }
   }

   private void X() {
      this.K = null;
      this.F.clear();
      this.I.clear();
      this.f.clear();
      this.V.clear();
      this.s.clear();

      for (SimulationDistanceFeature.HeatData var5 : this.E) {
         var5.heat.clear();
         var5.vetoes.clear();
         if (false) {
            break;
         }
      }

      this.x = 0;
      this.A = true;
   }

   @Override
   protected void m$41() {
      this.X();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.K != var2.world) {
         this.X();
         this.K = var2.world;
      }

      if (this.K != null && var2.player != null) {
         if (SixtySevenClientMod.effect(ModuleKey.SUS_CHUNK_FINDER_V2) instanceof StorageEspBypassContract var3) {
            int var10 = 0;

            for (int var5 = 0; var5 < this.t.length; var5++) {
               if ((var5 == 0 || this.t[var5].on()) && var3.color(h[var5]) != 0) {
                  var10 |= 1 << var5;
               }
            }

            if (this.L != this.w.m$d()) {
               this.L = this.w.m$d();

               for (SimulationDistanceFeature.HeatData var8 : this.E) {
                  var8.heat.clear();
                  var8.vetoes.clear();
                  if (false) {
                     break;
                  }
               }

               ObjectIterator var12 = this.f.long2ObjectEntrySet().iterator();

               do {
                  if (!var12.hasNext()) {
                     this.A = true;
                     break;
                  }

                  Entry var15 = (Entry)var12.next();
                  this.k(var15.getLongKey(), null, (SimulationDistanceFeature.GrownData)var15.getValue());
               } while (true);
            }

            if (this.x % 1200 == 0 || this.y != var10) {
               ChunkPos var13 = var2.player.getChunkPos();
               int var16 = var2.options.getViewDistance().getValue() + 1;

               for (int var17 = -var16; var17 <= var16; var17++) {
                  for (int var19 = -var16; var19 <= var16; var19++) {
                     if (this.K.getChunkManager().isChunkLoaded(var13.x + var17, var13.z + var19)) {
                        this.F.add(ChunkPos.toLong(var13.x + var17, var13.z + var19));
                     }
                  }
               }

               this.y = var10;
            }

            long var14 = System.nanoTime() + 2000000L;

            while (!this.F.isEmpty() && System.nanoTime() < var14) {
               long var18 = this.F.removeFirstLong();
               WorldChunk var9 = this.K
                  .getChunkManager()
                  .getWorldChunk(ChunkPos.getPackedX(var18), ChunkPos.getPackedZ(var18));
               if (var9 != null) {
                  this.A = this.A | this.I.add(var18);
                  this.k(var18, this.k(var9, var10));
                  if (false) {
                     break;
                  }
               }
            }

            if (++this.x % 5 == 0 && (this.A || this.u != this.D.m$d())) {
               this.k();
            }
         }
      }
   }

   private SimulationDistanceFeature.GrownData k(WorldChunk var1, int var2) {
      int[] var4 = new int[7];
      int var5 = 0;
      boolean var6 = false;
      Mutable var7 = new Mutable();
      ChunkSection[] var8 = var1.getSectionArray();

      for (int var9 = 0; var9 < var8.length; var9++) {
         ChunkSection var10 = var8[var9];
         if (!var10.isEmpty() && var10.hasAny(var1x -> EffectsHelper.m$2(var1x, var2))) {
            for (int var11 = 0; var11 < 16; var11++) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     BlockState var14 = var10.getBlockState(var11, var12, var13);
                     int var15 = EffectsHelper.m$0(var14);
                     if (var15 >= 0 && (var2 & 1 << var15) != 0) {
                        var7.set(
                           var1.getPos().getStartX() + var11,
                           (var1.getBottomSectionCoord() + var9) * 16 + var12,
                           var1.getPos().getStartZ() + var13
                        );
                        int var16 = EffectsHelper.m$4(this.K, var7, var14, var15);
                        if (var16 > 0) {
                           var4[var15]++;
                        }

                        if (var16 < 0) {
                           var5 |= 1 << var15;
                        }

                        var6 |= var16 != 0;
                     }
                  }
               }
            }
         }
      }

      return var6 ? new SimulationDistanceFeature.GrownData(var4, var5) : null;
   }

   private void k(long var1, SimulationDistanceFeature.GrownData var3) {
      SimulationDistanceFeature.GrownData var5 = this.f.get(var1);
      if (var5 != var3
         && (var5 == null || var3 == null || var5.veto != var3.veto || !Arrays.equals(var5.grown, var3.grown))) {
         if (var3 == null) {
            this.f.remove(var1);
         } else {
            this.f.put(var1, var3);
         }

         this.k(var1, var5, var3);
         this.A = true;
      }
   }

   private void k(long var1, SimulationDistanceFeature.GrownData var3, SimulationDistanceFeature.GrownData var4) {
      int var6 = ChunkPos.getPackedX(var1);
      int var7 = ChunkPos.getPackedZ(var1);

      for (int var8 = 0; var8 < this.t.length; var8++) {
         int var9 = (var4 == null ? 0 : var4.grown[var8]) - (var3 == null ? 0 : var3.grown[var8]);
         int var10 = ((var4 == null ? 0 : var4.veto) >> var8 & 1) - ((var3 == null ? 0 : var3.veto) >> var8 & 1);
         if (var9 != 0 || var10 != 0) {
            for (int var11 = -this.L; var11 <= this.L; var11++) {
               int var12 = -this.L;

               while (var12 <= this.L) {
                  long var13 = ChunkPos.toLong(var6 + var11, var7 + var12);
                  k(this.E[var8].heat, var13, var9);
                  k(this.E[var8].vetoes, var13, var10);
                  var12++;
                  if (false) {
                     break;
                  }
               }
            }
         }
      }
   }

   private static void k(Long2IntOpenHashMap var0, long var1, int var3) {
      if (var3 != 0 && var0.addTo(var1, var3) == -var3) {
         var0.remove(var1);
      }
   }

   private void k() {
      this.A = false;
      this.u = this.D.m$d();
      this.V.clear();
      if (!this.f.isEmpty()) {
         Long2IntOpenHashMap var2 = new Long2IntOpenHashMap();

         for (long var4 : this.I) {
            int var6 = 0;

            for (SimulationDistanceFeature.HeatData var10 : this.E) {
               if (!var10.vetoes.containsKey(var4)) {
                  var6 += var10.heat.get(var4);
               }
            }

            if (var6 > 0 && this.k(var4) >= 3) {
               var2.put(var4, var6);
            }
         }

         for (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry var12 : var2.long2IntEntrySet()) {
            if (var12.getIntValue() >= this.u
               && EffectsHelper.m$3(var2, var12.getLongKey(), var12.getIntValue(), this.L)) {
               this.V.add(var12.getLongKey());
            }
         }
      }
   }

   private int k(long var1) {
      int var4 = ChunkPos.getPackedX(var1);
      int var5 = ChunkPos.getPackedZ(var1);
      int var6 = 0;

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            if ((var7 != 0 || var8 != 0) && this.I.contains(ChunkPos.toLong(var4 + var7, var5 + var8))) {
               var6++;
            }
         }
      }

      return var6;
   }

   @Override
   public String m$31() {
      return this.V.size() + " chunks";
   }

   private record GrownData(int[] grown, int veto) {
   }

   private record HeatData(Long2IntOpenHashMap heat, Long2IntOpenHashMap vetoes) {
      HeatData() {
         this(new Long2IntOpenHashMap(), new Long2IntOpenHashMap());
      }
   }
}
