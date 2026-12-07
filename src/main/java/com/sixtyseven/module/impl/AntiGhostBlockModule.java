package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.AntiGhostBlockContract;
import com.sixtyseven.mixin.ClientWorldMixin2;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;

public abstract class AntiGhostBlockModule extends Keybind {
   private static final int K = 256;
   private static AntiGhostBlockModule n;
   private final Map<Long, AntiGhostBlockModule.SequenceData> F = new LinkedHashMap<>();
   private ClientWorld h;

   protected abstract AntiGhostBlockContract m$1s();

   protected AntiGhostBlockModule() {
      super(
         "Anti Ghost Block",
         ModuleCategory.WORLD,
         "Broken blocks stay until the server confirms the break: no invisible ghost blocks."
      );
      n = this;
   }

   @Override
   protected void m$42() {
      this.F.clear();
      this.h = MinecraftClient.getInstance().world;
   }

   @Override
   protected void m$41() {
      this.F.clear();
      this.h = null;
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      AntiGhostBlockModule var2 = k(var1.world);
      if (var2 != null && !var2.F.isEmpty()) {
         long var3 = System.nanoTime();
         long var5 = k(var1);
         var2.F.values().removeIf(var4 -> var3 - var4.since >= var5);
      }
   }

   private static AntiGhostBlockModule k(ClientWorld var0) {
      AntiGhostBlockModule var1 = n;
      if (var1 != null && var1.isEnabled()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var1.h != var2.world) {
            var1.F.clear();
            var1.h = var2.world;
         }

         return var0 != null
               && var0 == var2.world
               && var2.player != null
               && var2.getNetworkHandler() != null
               && !var2.isInSingleplayer()
            ? var1
            : null;
      } else {
         return null;
      }
   }

   private static long k(MinecraftClient var0) {
      PlayerListEntry var1 = var0.getNetworkHandler() != null && var0.player != null
         ? var0.getNetworkHandler().getPlayerListEntry(var0.player.getUuid())
         : null;
      long var2 = var1 == null ? 0L : Math.max(0, var1.getLatency());
      return n.m$1s().timeoutNanos(var2);
   }

   public static boolean m$2v(BlockPos var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      AntiGhostBlockModule var2 = k(var1.world);
      if (var2 != null && !var1.world.getBlockState(var0).isAir()) {
         int var3 = ((ClientWorldMixin2)var1.world).sixtyseven$antiGhostPredictions().getSequence();
         long var4 = var0.asLong();
         if (!var2.F.containsKey(var4)) {
            if (var2.F.size() >= 256) {
               Iterator var6 = var2.F.keySet().iterator();
               var6.next();
               var6.remove();
            }

            var2.F.put(var4, new AntiGhostBlockModule.SequenceData(var3, System.nanoTime()));
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean m$72(BlockPos var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      AntiGhostBlockModule var2 = k(var1.world);
      if (var2 == null) {
         return false;
      } else {
         AntiGhostBlockModule.SequenceData var3 = var2.F.get(var0.asLong());
         if (var3 == null) {
            return false;
         } else if (System.nanoTime() - var3.since < k(var1)) {
            return true;
         } else {
            var2.F.remove(var0.asLong());
            return false;
         }
      }
   }

   public static boolean m$5u(ClientWorld var0, BlockPos var1) {
      AntiGhostBlockModule var2 = k(var0);
      return var2 != null && var2.F.remove(var1.asLong()) != null;
   }

   public static int m$4u() {
      return n == null ? 0 : n.F.size();
   }

   public static void m$1(ClientWorld var0, int var1) {
      AntiGhostBlockModule var2 = k(var0);
      if (var2 != null) {
         var2.F.values().removeIf(var1x -> var1x.sequence <= var1);
      }
   }

   private record SequenceData(int sequence, long since) {
   }
}
