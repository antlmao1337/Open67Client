package com.sixtyseven.audio.effects;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public final class EffectsHelper4 {
   private static final float D = 7.0F;
   private static final float h = 0.25F;
   private static final double b = 128.0;
   private final DoubleArrayList a = new DoubleArrayList();
   private final DoubleArrayList k = new DoubleArrayList();
   private int r = -1;
   private int K;
   private boolean B;
   private final LongOpenHashSet l = new LongOpenHashSet();
   private final LongArrayFIFOQueue O = new LongArrayFIFOQueue();
   private final LongArrayList F = new LongArrayList();
   private final List<EffectsHelper4.NestedLB> q = new ArrayList<>();
   private long n;

   public void m$0(LongSet var1, double var2, int var4) {
      this.k(var1);
      if (this.B) {
         this.B = false;
         this.k();
      }

      long var7 = System.nanoTime();
      float var9 = this.n == 0L ? 0.0F : Math.min(0.1F, (float)(var7 - this.n) / 1.0E9F);
      this.n = var7;
      float var10 = 1.0F - (float)Math.exp(-var9 * 7.0F);
      int var11 = var4 & 16777215;
      int var12 = var4 >>> 24;
      Iterator var13 = this.q.iterator();

      while (var13.hasNext()) {
         EffectsHelper4.NestedLB var14 = (EffectsHelper4.NestedLB)var13.next();
         var14.alpha = Math.max(0.0F, Math.min(1.0F, var14.alpha + (var14.alive ? var9 : -var9) / 0.25F));
         if (!var14.alive && var14.alpha <= 0.0F) {
            var13.remove();
         } else {
            var14.x = var14.x + (var14.targetX - var14.x) * var10;
            var14.z = var14.z + (var14.targetZ - var14.z) * var10;
            EffectsHelper3.m$1(new Vec3d(var14.x, var2, var14.z), Math.round(var12 * var14.alpha) << 24 | var11);
         }
      }
   }

   public void clear() {
      this.q.clear();
      this.a.clear();
      this.k.clear();
      this.r = -1;
      this.B = false;
      this.n = 0L;
   }

   private void k() {
      int var2 = this.a.size();
      boolean[] var3 = new boolean[var2];

      for (EffectsHelper4.NestedLB var5 : this.q) {
         var5.alive = false;
         if (false) {
            break;
         }
      }

      while (true) {
         EffectsHelper4.NestedLB var17 = null;
         int var18 = -1;
         double var6 = 16384.0;

         for (EffectsHelper4.NestedLB var9 : this.q) {
            if (!var9.alive) {
               for (int var10 = 0; var10 < var2; var10++) {
                  if (!var3[var10]) {
                     double var11 = this.a.getDouble(var10) - var9.x;
                     double var13 = this.k.getDouble(var10) - var9.z;
                     double var15 = var11 * var11 + var13 * var13;
                     if (var15 < var6) {
                        var6 = var15;
                        var17 = var9;
                        var18 = var10;
                     }
                  }
               }
            }
         }

         if (var17 == null) {
            for (int var19 = 0; var19 < var2; var19++) {
               if (!var3[var19]) {
                  this.q.add(new EffectsHelper4.NestedLB(this.a.getDouble(var19), this.k.getDouble(var19)));
               }
            }

            return;
         }

         var3[var18] = true;
         var17.alive = true;
         var17.targetX = this.a.getDouble(var18);
         var17.targetZ = this.k.getDouble(var18);
      }
   }

   private void k(LongSet var1) {
      int var3 = var1.hashCode();
      if (var1.size() != this.r || var3 != this.K) {
         this.B = true;
         this.r = var1.size();
         this.K = var3;
         this.a.clear();
         this.k.clear();
         this.l.clear();
         LongIterator var4 = var1.iterator();

         while (var4.hasNext()) {
            long var5 = var4.next();
            if (this.l.add(var5)) {
               this.F.clear();
               this.O.enqueue(var5);
               double var7 = 0.0;
               double var9 = 0.0;

               while (!this.O.isEmpty()) {
                  long var11 = this.O.dequeueLong();
                  this.F.add(var11);
                  int var13 = ChunkPos.getPackedX(var11);
                  int var14 = ChunkPos.getPackedZ(var11);
                  var7 += (var13 << 4) + 8.0;
                  var9 += (var14 << 4) + 8.0;

                  for (int var15 = -1; var15 <= 1; var15++) {
                     for (int var16 = -1; var16 <= 1; var16++) {
                        long var17 = ChunkPos.toLong(var13 + var15, var14 + var16);
                        if (var1.contains(var17) && this.l.add(var17)) {
                           this.O.enqueue(var17);
                        }
                     }
                  }
               }

               double var30 = var7 / this.F.size();
               double var31 = var9 / this.F.size();
               if (!var1.contains(ChunkPos.toLong((int)Math.floor(var30) >> 4, (int)Math.floor(var31) >> 4))) {
                  double var32 = Double.MAX_VALUE;
                  double var33 = var30;
                  double var19 = var31;

                  for (int var21 = 0; var21 < this.F.size(); var21++) {
                     long var22 = this.F.getLong(var21);
                     double var24 = (ChunkPos.getPackedX(var22) << 4) + 8.0;
                     double var26 = (ChunkPos.getPackedZ(var22) << 4) + 8.0;
                     double var28 = (var24 - var30) * (var24 - var30) + (var26 - var31) * (var26 - var31);
                     if (var28 < var32) {
                        var32 = var28;
                        var33 = var24;
                        var19 = var26;
                     }
                  }

                  var30 = var33;
                  var31 = var19;
               }

               this.a.add(var30);
               this.k.add(var31);
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class NestedLB {
      double x;
      double z;
      double targetX;
      double targetZ;
      float alpha;
      boolean alive = true;

      NestedLB(double var1, double var3) {
         this.x = var1;
         this.z = var3;
         this.targetX = var1;
         this.targetZ = var3;
      }
   }
}
