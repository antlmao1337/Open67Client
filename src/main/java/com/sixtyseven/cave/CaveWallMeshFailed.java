package com.sixtyseven.cave;

import com.sixtyseven.SixtysevenHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.OptionalLong;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ProtoChunk;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;

public final class CaveWallMeshFailed {
   public static final int MAX_RANGE = 32;
   private static final int b = 6;
   private final Map<Long, WorldChunk> r = new HashMap<>();
   private List<Long> K = List.of();
   private int O;
   private int a;
   private int D;
   private int X;
   private int k;
   private int F;
   private ClientWorld x;
   private OptionalLong h = OptionalLong.empty();
   private final Set<Long> q = new HashSet<>();
   private CaveWallMeshFailed.NestedLA B = new CaveWallMeshFailed.NestedLA();
   private ExecutorService n;
   private CompletableFuture<Void> l;

   public Map<Long, CaveHelper4> m$0() {
      return this.B.meshes;
   }

   public void clear() {
      if (this.n != null) {
         this.n.shutdownNow();
      }

      this.n = null;
      this.l = null;
      if (this.B.shape != null) {
         this.B = new CaveWallMeshFailed.NestedLA();
      }

      this.r.clear();
      this.K = List.of();
      this.x = null;
      this.h = OptionalLong.empty();
      this.q.clear();
      this.X = 0;
   }

   public void m$1(
      ClientWorld var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      boolean var7,
      int var8,
      int var9,
      boolean var10,
      String var11
   ) {
      IntegratedServer var13 = MinecraftClient.getInstance().getServer();
      OptionalLong var14 = OptionalLong.empty();
      if (var10 && var1.getRegistryKey() == World.OVERWORLD) {
         if (!var11.isBlank()) {
            var14 = GeneratorOptions.parseSeed(var11.trim());
         } else if (var13 != null
            && var13.getOverworld().getChunkManager().getChunkGenerator() instanceof NoiseChunkGenerator var15
            && var15.getSettings().matchesKey(ChunkGeneratorSettings.OVERWORLD)) {
            var14 = OptionalLong.of(var13.getOverworld().getSeed());
         }
      }

      if (this.x != var1 || !this.h.equals(var14)) {
         this.clear();
         this.x = var1;
         this.h = var14;
      }

      this.F++;
      int var28 = Math.clamp((long)Math.min(var4, var5), var1.getBottomY(), var1.getTopYInclusive());
      int var29 = Math.clamp((long)Math.max(var4, var5), var1.getBottomY(), var1.getTopYInclusive());
      if (this.l != null) {
         if (!this.l.isDone()) {
            return;
         }

         try {
            this.l.join();
         } catch (CompletionException var27) {
            SixtysevenHelper.LOG.error("Cave wall mesh failed", var27.getCause());
            this.clear();
         }

         this.l = null;
      }

      if (this.B.shape == null || this.B.shape.bottom() != var28 || this.B.shape.top() != var29) {
         this.B = new CaveWallMeshFailed.NestedLA();
         this.B.shape = new CaveHelper12.DataLB(
            0, var28, var29, Math.max(var1.getBottomY(), var28 - 1), Math.min(var1.getTopYInclusive(), var29 + 1)
         );
         this.r.clear();
         this.q.clear();
         this.X = 0;
      }

      if (this.K.isEmpty() || var2 != this.O || var3 != this.a || var6 != this.D) {
         this.O = var2;
         this.a = var3;
         this.D = var6;
         this.K = new ArrayList<>();

         for (int var17 = 0; var17 <= var6; var17++) {
            for (int var18 = -var17; var18 <= var17; var18++) {
               this.K.add(ChunkPos.toLong(var2 + var18, var3 - var17));
               if (var17 > 0) {
                  this.K.add(ChunkPos.toLong(var2 + var18, var3 + var17));
               }
            }

            int var31 = 1 - var17;

            while (var31 < var17) {
               this.K.add(ChunkPos.toLong(var2 - var17, var3 + var31));
               this.K.add(ChunkPos.toLong(var2 + var17, var3 + var31));
               var31++;
               if (false) {
                  break;
               }
            }
         }

         this.X = 0;
         this.k = 0;
      }

      ArrayList var30 = new ArrayList();
      ArrayList var32 = new ArrayList(6);
      Long var19 = null;
      if (this.h.isPresent()) {
         this.q
            .removeIf(
               var4x -> {
                  boolean var5x = Math.abs(ChunkPos.getPackedX(var4x) - var2) > var6
                     || Math.abs(ChunkPos.getPackedZ(var4x) - var3) > var6;
                  if (var5x) {
                     var30.add(var4x);
                  }

                  return var5x;
               }
            );

         for (long var21 : this.K) {
            if (this.q.add(var21)) {
               var19 = var21;
               break;
            }
         }
      } else {
         this.r
            .keySet()
            .removeIf(
               var5x -> {
                  int var6x = ChunkPos.getPackedX(var5x);
                  int var7x = ChunkPos.getPackedZ(var5x);
                  if (Math.abs(var6x - var2) <= var6
                     && Math.abs(var7x - var3) <= var6
                     && var1.getChunkManager().getWorldChunk(var6x, var7x) != null) {
                     return false;
                  } else {
                     var30.add(var5x);
                     return true;
                  }
               }
            );

         for (int var33 = 0; var33 < this.K.size() && var32.size() < 6; var33++) {
            long var37 = this.K.get(this.X);
            this.X = (this.X + 1) % this.K.size();
            WorldChunk var23 = var1.getChunkManager()
               .getWorldChunk(ChunkPos.getPackedX(var37), ChunkPos.getPackedZ(var37));
            if (var23 != null && this.r.get(var37) != var23) {
               this.r.put(var37, var23);
               var32.add(CaveHelper7.m$2(var23, var37, 0, this.B.shape.lo(), this.B.shape.hi()));
            }
         }

         if (var32.size() < 6 && this.F % 10 == 0) {
            for (int var34 = 0; var34 < Math.min(25, this.K.size()); var34++) {
               long var38 = this.K.get(var34);
               WorldChunk var41 = this.r.get(var38);
               if (var41 != null) {
                  var32.add(CaveHelper7.m$2(var41, var38, 0, this.B.shape.lo(), this.B.shape.hi()));
               }
            }
         }

         for (int var35 = 0; var35 < 2 && var32.size() < 6; var35++) {
            long var39 = this.K.get(this.k);
            this.k = (this.k + 1) % this.K.size();
            WorldChunk var42 = this.r.get(var39);
            if (var42 != null) {
               var32.add(CaveHelper7.m$2(var42, var39, 0, this.B.shape.lo(), this.B.shape.hi()));
            }
         }
      }

      CaveWallMeshFailed.NestedLA var36 = this.B;
      CaveHelper12.FluidsData var40 = new CaveHelper12.FluidsData(var7, var8, var9, -12743681, -34278);
      if (this.n == null) {
         this.n = Executors.newSingleThreadExecutor(Thread.ofPlatform().daemon().name("67client cave walls").factory());
      }

      if (var19 != null || !var32.isEmpty() || !var30.isEmpty() || !var40.equals(var36.paint) || !var36.dirty.isEmpty()
         )
       {
         OptionalLong var22 = this.h;
         DynamicRegistryManager var43 = var1.getRegistryManager();
         int var24 = var1.getBottomY();
         int var25 = var1.getHeight();
         Long var26 = var19;
         this.l = CompletableFuture.runAsync(() -> {
            if (var26 != null) {
               if (var36.generator == null) {
                  var36.generator = new CaveHelper9(var22.getAsLong(), var43, var24, var25);
               }

               ProtoChunk var9x = var36.generator.m$0(ChunkPos.getPackedX(var26), ChunkPos.getPackedZ(var26));
               var32.add(CaveHelper7.m$5(var9x, var26, 0, var36.shape.lo(), var36.shape.hi()));
            }

            var36.m$1(var32, var30, var40);
         }, this.n);
      }
   }

   private static final class NestedLA {
      final Map<Long, CaveHelper4> meshes = new ConcurrentHashMap<>();
      final Map<Long, byte[]> grids = new HashMap<>();
      final LinkedHashSet<Long> dirty = new LinkedHashSet<>();
      final CaveHelper12 mesher = new CaveHelper12();
      CaveHelper12.DataLB shape;
      CaveHelper12.FluidsData paint;
      CaveHelper9 generator;

      void m$0(long var1) {
         int var3 = ChunkPos.getPackedX(var1);
         int var4 = ChunkPos.getPackedZ(var1);
         this.dirty.add(var1);
         this.dirty.add(ChunkPos.toLong(var3 + 1, var4));
         this.dirty.add(ChunkPos.toLong(var3 - 1, var4));
         this.dirty.add(ChunkPos.toLong(var3, var4 + 1));
         this.dirty.add(ChunkPos.toLong(var3, var4 - 1));
      }

      void m$1(List<CaveHelper7> var1, List<Long> var2, CaveHelper12.FluidsData var3) {
         Iterator var5 = var2.iterator();

         while (true) {
            if (var5.hasNext()) {
               long var6 = (Long)var5.next();
               this.grids.remove(var6);
               this.meshes.remove(var6);
               this.m$0(var6);
               if (true) {
                  continue;
               }
               break;
            }

            var5 = var1.iterator();
            break;
         }

         while (true) {
            if (!var5.hasNext()) {
               if (!var3.equals(this.paint)) {
                  this.paint = var3;
                  this.dirty.addAll(this.grids.keySet());
               }

               var5 = this.dirty.iterator();
               break;
            }

            CaveHelper7 var13 = (CaveHelper7)var5.next();
            byte[] var7 = var13.m$1();
            if (false) {
               break;
            }

            if (!Arrays.equals(this.grids.put(var13.key, var7), var7)) {
               this.m$0(var13.key);
            }
         }

         int var14 = 0;

         while (var5.hasNext() && var14 < 18 && !Thread.currentThread().isInterrupted()) {
            long var15 = (Long)var5.next();
            var5.remove();
            byte[] var9 = this.grids.get(var15);
            if (var9 != null) {
               int var10 = ChunkPos.getPackedX(var15);
               int var11 = ChunkPos.getPackedZ(var15);
               CaveHelper4 var12 = this.mesher
                  .m$0(
                     var15,
                     var10,
                     var11,
                     var9,
                     this.grids.get(ChunkPos.toLong(var10 + 1, var11)),
                     this.grids.get(ChunkPos.toLong(var10 - 1, var11)),
                     this.grids.get(ChunkPos.toLong(var10, var11 + 1)),
                     this.grids.get(ChunkPos.toLong(var10, var11 - 1)),
                     this.shape,
                     this.paint
                  );
               if (var12.quads == 0) {
                  this.meshes.remove(var15);
               } else {
                  this.meshes.put(var15, var12);
               }

               var14++;
            }
         }
      }
   }
}
