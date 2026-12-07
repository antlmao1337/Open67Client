package com.sixtyseven.playtime;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import org.jspecify.annotations.Nullable;

public final class PlaytimeHelper {
   private static final int l = 4096;
   private static final Map<EnderPearlEntity, Integer> k = new WeakHashMap<>();
   private static final Map<Integer, PlaytimeHelper.UuidData2> a = new LinkedHashMap<Integer, PlaytimeHelper.UuidData2>(
      256, 0.75F, true
   ) {
      @Override
      protected boolean removeEldestEntry(Entry<Integer, PlaytimeHelper.UuidData2> var1) {
         return this.size() > 4096;
      }
   };
   private static boolean b;

   private PlaytimeHelper() {
   }

   public static void m$0() {
      if (!b) {
         b = true;
         ClientEntityEvents.ENTITY_LOAD.register((var0, var1) -> {
            if (var0 instanceof PlayerEntity var2) {
               k(var2);
            }
         });
         ClientPlayConnectionEvents.INIT.register((var0, var1) -> k());
         ClientPlayConnectionEvents.DISCONNECT.register((var0, var1) -> k());
      }
   }

   public static void m$2(EnderPearlEntity var0, int var1) {
      k.put(var0, var1);
   }

   public static int m$3(EnderPearlEntity var0) {
      Integer var1 = k.get(var0);
      return var1 == null ? 0 : var1;
   }

   public static PlaytimeHelper.@Nullable UuidData m$1(EnderPearlEntity var0) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      ClientPlayerEntity var4 = var3.player;
      if (var0.getOwner() instanceof PlayerEntity var8) {
         return k(var8.getUuid(), var8.getGameProfile().name(), var4);
      } else {
         int var5 = m$3(var0);
         if (var5 == 0) {
            return null;
         } else if (var4 != null && var5 == var4.getId()) {
            return k(var4.getUuid(), var4.getGameProfile().name(), var4);
         } else if ((var3.world == null ? null : var3.world.getEntityById(var5)) instanceof PlayerEntity var10) {
            k(var10);
            return k(var10.getUuid(), var10.getGameProfile().name(), var4);
         } else {
            PlaytimeHelper.UuidData2 var7 = a.get(var5);
            return var7 == null ? null : k(var7.uuid(), var7.name(), var4);
         }
      }
   }

   private static void k(PlayerEntity var0) {
      a.put(var0.getId(), new PlaytimeHelper.UuidData2(var0.getUuid(), var0.getGameProfile().name()));
   }

   private static PlaytimeHelper.UuidData k(UUID var0, String var1, @Nullable ClientPlayerEntity var2) {
      ClientPlayNetworkHandler var3 = MinecraftClient.getInstance().getNetworkHandler();
      PlayerListEntry var4 = var3 == null ? null : var3.getPlayerListEntry(var0);
      String var5 = var4 != null ? var4.getProfile().name() : var1;
      return new PlaytimeHelper.UuidData(var0, var5, var2 != null && var2.getUuid().equals(var0));
   }

   private static void k() {
      k.clear();
      a.clear();
   }

   public record UuidData(UUID uuid, String name, boolean self) {
   }

   private record UuidData2(UUID uuid, String name) {
   }
}
