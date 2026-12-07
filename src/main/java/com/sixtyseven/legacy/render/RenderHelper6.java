package com.sixtyseven.legacy.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public final class RenderHelper6<H> {
   private final int q;
   private final int B;
   private final int F;
   private final int r;
   private volatile List<H> x = List.of();
   private Map<Long, List<H>> X = new LinkedHashMap<>();
   private Map<Long, List<H>> l = new LinkedHashMap<>();
   private Set<Long> h = new HashSet<>();
   private int n;
   private int O;
   private int[] b = new int[0];
   private int E = -1;
   private int k = Integer.MIN_VALUE;
   private int K = Integer.MIN_VALUE;
   private int u;
   private boolean a;
   private boolean m;
   private ClientWorld D;

   public RenderHelper6(int var1, int var2, int var3, int var4) {
      this.q = var1;
      this.B = var2;
      this.F = var3;
      this.r = var4;
   }

   public List<H> m$0() {
      return this.x;
   }

   public void m$1() {
      this.a = true;
   }

   public void clear() {
      this.x = List.of();
      this.X = new LinkedHashMap<>();
      this.l = new LinkedHashMap<>();
      this.h = new HashSet<>();
      this.n = 0;
      this.O = 0;
      this.u = 0;
      this.a = false;
      this.m = false;
      this.k = this.K = Integer.MIN_VALUE;
      this.D = null;
   }

   public void m$2(int var1, RenderHelper6.CallbackLA<H> var2) {
      this.m$2(var1, var2, () -> {});
   }

   public void m$2(int var1, RenderHelper6.CallbackLA<H> var2, Runnable var3) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      ClientWorld var6 = var5.world;
      ClientPlayerEntity var7 = var5.player;
      if (var6 != null && var7 != null) {
         if (this.D != var6) {
            this.clear();
            this.D = var6;
            this.a = true;
         }

         if (this.E != var1) {
            this.k(var1);
            this.a = true;
         }

         int var8 = var7.getChunkPos().x;
         int var9 = var7.getChunkPos().z;
         boolean var10 = var8 != this.k || var9 != this.K;
         if (!this.m && !this.a && !var10 && this.u > 0) {
            this.u--;
         } else {
            if (!this.m || this.a || var10) {
               this.k(var8, var9);
               var3.run();
            }

            int var11 = 0;

            for (int var12 = 0; this.O < this.b.length && var11 < this.q && var12 < this.B; var11++) {
               int var13 = this.b[this.O++];
               short var14 = (short)(var13 >> 16);
               short var15 = (short)(var13 & 65535);
               int var16 = this.k + var14;
               int var17 = this.K + var15;
               long var18 = ChunkPos.toLong(var16, var17);
               int var20 = this.r - this.n;
               if (var20 <= 0) {
                  this.h.add(var18);
               } else if (var6.getChunkManager().isChunkLoaded(var16, var17)) {
                  this.h.add(var18);
                  ArrayList var21 = new ArrayList();
                  var12 += var2.scan(var6.getChunk(var16, var17), var21, var20);
                  if (!var21.isEmpty()) {
                     var var22 = List.copyOf(var21);
                     this.l.put(var18, var22);
                     this.n = this.n + var22.size();
                  }
               }
            }

            this.b();
            if (this.O >= this.b.length) {
               this.l();
               this.k();
               this.X();
               this.l = new LinkedHashMap<>();
               this.h = new HashSet<>();
               this.n = 0;
               this.m = false;
               this.u = this.F;
            }
         }
      }
   }

   private void k(int var1, int var2) {
      if (this.m) {
         this.l();
      }

      this.k = var1;
      this.K = var2;
      this.k();
      this.O = 0;
      this.l = new LinkedHashMap<>();
      this.h = new HashSet<>();
      this.n = 0;
      this.u = 0;
      this.a = false;
      this.m = true;
   }

   private void l() {
      Iterator var2 = this.h.iterator();

      while (true) {
         if (var2.hasNext()) {
            long var3 = (Long)var2.next();
            this.X.remove(var3);
            if (true) {
               continue;
            }
            break;
         }

         this.X.putAll(this.l);
         break;
      }
   }

   private void k() {
      if (!this.X.isEmpty()) {
         LinkedHashMap var2 = new LinkedHashMap();
         int var3 = 0;

         for (int var7 : this.b) {
            short var8 = (short)(var7 >> 16);
            short var9 = (short)(var7 & 65535);
            long var10 = ChunkPos.toLong(this.k + var8, this.K + var9);
            var var12 = this.X.get(var10);
            if (var12 != null && !var12.isEmpty()) {
               int var13 = this.r - var3;
               if (var13 <= 0) {
                  break;
               }

               var var14 = var12.size() <= var13 ? var12 : List.copyOf(var12.subList(0, var13));
               var2.put(var10, var14);
               var3 += var14.size();
            }
         }

         this.X = var2;
      }
   }

   private void b() {
      ArrayList<H> var2 = new ArrayList<>(Math.min(this.r, this.n + this.x.size()));
      this.k(var2, this.l.values());
      if (var2.size() < this.r) {
         for (Entry var4 : this.X.entrySet()) {
            long var5 = (Long)var4.getKey();
            if (!this.h.contains(var5) && this.k(var5)) {
               this.k(var2, (List<H>)var4.getValue());
               if (var2.size() >= this.r) {
                  break;
               }
            }
         }
      }

      this.x = var2.isEmpty() ? List.of() : List.copyOf(var2);
   }

   private void X() {
      ArrayList var1 = new ArrayList(Math.min(this.r, this.x.size()));
      this.k(var1, this.X.values());
      this.x = var1.isEmpty() ? List.of() : List.copyOf(var1);
   }

   private void k(List<H> var1, Iterable<? extends List<H>> var2) {
      for (List<H> var5 : var2) {
         this.k(var1, var5);
         if (var1.size() >= this.r) {
            return;
         }
      }
   }

   private void k(List<H> var1, List<H> var2) {
      int var4 = this.r - var1.size();
      if (var4 > 0) {
         if (var2.size() <= var4) {
            var1.addAll(var2);
         } else {
            var1.addAll(var2.subList(0, var4));
         }
      }
   }

   private boolean k(long var1) {
      int var3 = (int)var1;
      int var4 = (int)(var1 >>> 32);
      return Math.abs(var3 - this.k) <= this.E && Math.abs(var4 - this.K) <= this.E;
   }

   private void k(int var1) {
      if (this.E != var1) {
         int var3 = 2 * var1 + 1;
         Integer[] var4 = new Integer[var3 * var3];
         int var5 = 0;

         for (int var6 = -var1; var6 <= var1; var6++) {
            int var7 = -var1;

            while (var7 <= var1) {
               var4[var5++] = (var6 & 65535) << 16 | var7 & 65535;
               var7++;
               if (false) {
                  break;
               }
            }
         }

         Arrays.sort(var4, (var0, var1x) -> {
            short var2 = (short)(var0 >> 16);
            short var3x = (short)(var0 & 65535);
            short var4x = (short)(var1x >> 16);
            short var5x = (short)(var1x & 65535);
            return Integer.compare(var2 * var2 + var3x * var3x, var4x * var4x + var5x * var5x);
         });
         int[] var8 = new int[var4.length];

         for (int var9 = 0; var9 < var4.length; var9++) {
            var8[var9] = var4[var9];
         }

         this.b = var8;
         this.E = var1;
      }
   }

   public interface CallbackLA<H> {
      int scan(WorldChunk var1, List<H> var2, int var3);
   }
}
