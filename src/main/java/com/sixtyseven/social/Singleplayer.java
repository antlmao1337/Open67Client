package com.sixtyseven.social;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Config;
import com.sixtyseven.config.Pink;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public final class Singleplayer {
   private static final Pattern MINECRAFT_NAME = Pattern.compile("[A-Za-z0-9_]{2,16}");
   private static final Pattern ACCOUNT_NAME = Pattern.compile("[A-Za-z0-9_. \\-]{3,24}");
   private static final List<SocialHelper2> LIST = new ArrayList<>();
   private static final Set<String> NAMES = new HashSet<>();
   private static final Set<String> IDS = new HashSet<>();
   private static SocialInterface accounts = SocialInterface.OFFLINE;
   private static int ticks;
   private static boolean skinsRequested;

   private Singleplayer() {
   }

   public static List<SocialHelper2> m$1() {
      return Collections.unmodifiableList(LIST);
   }

   public static int m$3() {
      return LIST.size();
   }

   public static int m$7() {
      int var1 = 0;

      for (SocialHelper2 var3 : LIST) {
         if (var3.online) {
            var1++;
         }
      }

      return var1;
   }

   public static SocialInterface accounts() {
      return accounts;
   }

   public static void m$c(SocialInterface var0) {
      accounts = var0 == null ? SocialInterface.OFFLINE : var0;
   }

   public static int color() {
      return Pink.m$0().friendColor | 0xFF000000;
   }

   public static @Nullable SocialHelper2 find(String var0) {
      for (SocialHelper2 var3 : LIST) {
         if (var3.name.equalsIgnoreCase(var0)) {
            return var3;
         }
      }

      return null;
   }

   public static @Nullable SocialHelper2 find(String var0, SocialHelper2.EnumLA var1) {
      for (SocialHelper2 var4 : LIST) {
         if (var4.kind == var1 && var4.name.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return null;
   }

   private static @Nullable SocialHelper2 k(GameProfile var0) {
      String var2 = var0.id().toString();

      for (SocialHelper2 var4 : LIST) {
         if (var2.equals(var4.uuid)) {
            return var4;
         }
      }

      return find(var0.name(), SocialHelper2.EnumLA.MINECRAFT);
   }

   public static boolean m$4(String var0) {
      return var0 != null && NAMES.contains(var0.toLowerCase(Locale.ROOT));
   }

   public static boolean m$4(UUID var0) {
      return var0 != null && IDS.contains(var0.toString());
   }

   public static boolean m$4(Entity var0) {
      return !(var0 instanceof PlayerEntity var1) ? false : m$4(var1.getUuid()) || m$4(var1.getGameProfile().name());
   }

   public static boolean m$9(Entity var0) {
      return Pink.m$0().friendProtect && m$4(var0);
   }

   public static Text highlight(GameProfile var0, Text var1) {
      return (Text)(!Pink.m$0().friendHighlight || !m$4(var0.id()) && !m$4(var0.name())
         ? var1
         : Text.literal("★ ").withColor(color() & 16777215).append(var1));
   }

   public static boolean m$f(String var0, SocialHelper2.EnumLA var1) {
      return (var1 == SocialHelper2.EnumLA.ACCOUNT ? ACCOUNT_NAME : MINECRAFT_NAME).matcher(var0).matches();
   }

   public static Singleplayer.EnumLA add(String var0, SocialHelper2.EnumLA var1) {
      String var2 = var0.trim();
      if (!m$f(var2, var1)) {
         return Singleplayer.EnumLA.INVALID;
      } else if (find(var2, var1) != null) {
         return Singleplayer.EnumLA.ALREADY;
      } else {
         SocialHelper2 var3 = new SocialHelper2(var2, var1);
         LIST.add(0, var3);
         X();
         accounts.friendAdded(var3);
         if (var1 == SocialHelper2.EnumLA.MINECRAFT) {
            k(var3);
         }

         return Singleplayer.EnumLA.ADDED;
      }
   }

   public static SocialHelper2 m$0(GameProfile var0) {
      SocialHelper2 var1 = k(var0);
      if (var1 != null) {
         return var1;
      } else {
         SocialHelper2 var2 = new SocialHelper2(var0.name(), SocialHelper2.EnumLA.MINECRAFT);
         var2.uuid = var0.id().toString();
         var2.profile = var0;
         var2.lookup = SocialHelper2.EnumLC.FOUND;
         var2.online = true;
         var2.lastSeen = System.currentTimeMillis();
         LIST.add(0, var2);
         X();
         accounts.friendAdded(var2);
         return var2;
      }
   }

   public static void link(SocialHelper2 var0, @Nullable UUID var1) {
      String var2 = var1 == null ? null : var1.toString();
      if (var0.kind == SocialHelper2.EnumLA.ACCOUNT && LIST.contains(var0) && !Objects.equals(var0.uuid, var2)) {
         var0.uuid = var2;
         var0.profile = null;
         X();
      }
   }

   public static void m$a(SocialHelper2 var0) {
      if (LIST.remove(var0)) {
         X();
         accounts.friendRemoved(var0);
      }
   }

   public static void m$2(SocialHelper2 var0, String var1) {
      if (LIST.contains(var0)) {
         var0.name = var1;
         var0.synced = true;
         X();
      }
   }

   public static void m$6(List<String> var0) {
      HashSet var2 = new HashSet();

      for (String var4 : var0) {
         var2.add(var4.toLowerCase(Locale.ROOT));
      }

      boolean var7 = LIST.removeIf(
         var1 -> var1.kind == SocialHelper2.EnumLA.ACCOUNT
            && var1.synced
            && !var2.contains(var1.name.toLowerCase(Locale.ROOT))
      );

      for (String var5 : var0) {
         SocialHelper2 var6 = find(var5, SocialHelper2.EnumLA.ACCOUNT);
         if (var6 == null) {
            var6 = new SocialHelper2(var5, SocialHelper2.EnumLA.ACCOUNT);
            LIST.add(var6);
            var7 = true;
         }

         if (!var6.synced || !var6.name.equals(var5)) {
            var6.name = var5;
            var6.synced = true;
            var7 = true;
         }
      }

      if (var7) {
         X();
      }
   }

   public static boolean m$e(PlayerEntity var0) {
      GameProfile var1 = var0.getGameProfile();
      SocialHelper2 var2 = k(var1);
      if (var2 != null) {
         m$a(var2);
         return false;
      } else {
         m$0(var1);
         return true;
      }
   }

   private static void X() {
      k();
      Config.m$m();
   }

   private static void k() {
      NAMES.clear();
      IDS.clear();

      for (SocialHelper2 var2 : LIST) {
         if (var2.kind == SocialHelper2.EnumLA.MINECRAFT) {
            NAMES.add(var2.name.toLowerCase(Locale.ROOT));
         }

         if (var2.uuid != null) {
            IDS.add(var2.uuid);
         }
      }
   }

   public static void m$5(@Nullable List<SocialHelper2> var0) {
      LIST.clear();
      if (var0 != null) {
         for (SocialHelper2 var3 : var0) {
            if (var3 != null && var3.name != null && !var3.name.isBlank()) {
               if (var3.kind == null) {
                  var3.kind = SocialHelper2.EnumLA.MINECRAFT;
               }

               if (find(var3.name, var3.kind) == null) {
                  if (var3.lastPlace == null) {
                     var3.lastPlace = "";
                  }

                  var3.distance = -1.0F;
                  var3.lookup = var3.uuid != null ? SocialHelper2.EnumLC.FOUND : SocialHelper2.EnumLC.NONE;
                  LIST.add(var3);
               }
            }
         }
      }

      k();
   }

   public static GameProfile m$8(SocialHelper2 var0) {
      if (var0.profile != null) {
         return var0.profile;
      } else {
         UUID var1 = k(var0.uuid);
         return new GameProfile(
            var1 != null
               ? var1
               : UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0.name).getBytes(StandardCharsets.UTF_8)),
            var0.name
         );
      }
   }

   public static void m$b() {
      if (!skinsRequested) {
         skinsRequested = true;

         for (SocialHelper2 var2 : List.copyOf(LIST)) {
            if (var2.kind == SocialHelper2.EnumLA.MINECRAFT && var2.profile == null) {
               k(var2);
            }
         }
      }
   }

   private static void k(SocialHelper2 var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      var0.lookup = SocialHelper2.EnumLC.PENDING;
      UUID var2 = k(var0.uuid);
      String var3 = var0.name;
      CompletableFuture.<GameProfile>supplyAsync(
            () -> {
               try {
                  Optional var3x = var2 != null
                     ? var1.getApiServices().profileResolver().getProfileById(var2)
                     : var1.getApiServices().profileResolver().getProfileByName(var3);
                  return (GameProfile)var3x.orElse(null);
               } catch (RuntimeException var4) {
                  SixtysevenHelper.LOG.debug("Could not look up {}: {}", var3, var4.toString());
                  return null;
               }
            },
            Util.getDownloadWorkerExecutor()
         )
         .thenAcceptAsync(var2x -> {
            if (LIST.contains(var0)) {
               if (var2x == null) {
                  var0.lookup = var2 != null ? SocialHelper2.EnumLC.FOUND : SocialHelper2.EnumLC.NOT_FOUND;
               } else {
                  var0.profile = var2x;
                  var0.lookup = SocialHelper2.EnumLC.FOUND;
                  SocialHelper2 var3x = find(var2x.name(), SocialHelper2.EnumLA.MINECRAFT);
                  boolean var4 = !var2x.name().equals(var0.name) && (var3x == null || var3x == var0);
                  if (var4) {
                     var0.name = var2x.name();
                  }

                  if (var0.uuid == null || var4) {
                     var0.uuid = var2x.id().toString();
                     X();
                  }
               }
            }
         }, var1);
   }

   private static @Nullable UUID k(@Nullable String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return UUID.fromString(var0);
         } catch (IllegalArgumentException var2) {
            return null;
         }
      }
   }

   public static void m$d(MinecraftClient var0) {
      if (++ticks % 10 == 0 && !LIST.isEmpty()) {
         for (SocialHelper2 var3 : LIST) {
            var3.online = false;
            var3.distance = -1.0F;
            if (false) {
               break;
            }
         }

         String var10 = k(var0);
         boolean var11 = false;
         long var4 = System.currentTimeMillis();
         if (var0.getNetworkHandler() != null && var0.player != null) {
            for (PlayerListEntry var7 : var0.getNetworkHandler().getListedPlayerListEntries()) {
               GameProfile var8 = var7.getProfile();
               SocialHelper2 var9 = var8.id().equals(var0.player.getUuid()) ? null : k(var8);
               if (var9 != null) {
                  var9.online = true;
                  if (var4 - var9.lastSeen > 60000L || !var10.equals(var9.lastPlace)) {
                     var11 = true;
                  }

                  var9.lastSeen = var4;
                  var9.lastPlace = var10;
                  if (var9.kind == SocialHelper2.EnumLA.MINECRAFT && var9.profile == null) {
                     var9.profile = var8;
                     if (var9.uuid == null) {
                        var9.uuid = var8.id().toString();
                        k();
                        var11 = true;
                     }
                  }
               }
            }
         }

         if (var0.world != null && var0.player != null) {
            for (PlayerEntity var13 : var0.world.getPlayers()) {
               if (var13 != var0.player) {
                  SocialHelper2 var14 = k(var13.getGameProfile());
                  if (var14 != null) {
                     var14.distance = var0.player.distanceTo(var13);
                  }
               }
            }
         }

         if (var11) {
            Config.m$e();
         }
      }
   }

   private static String k(MinecraftClient var0) {
      return !var0.isInSingleplayer() && var0.getCurrentServerEntry() != null
         ? var0.getCurrentServerEntry().address
         : "Singleplayer";
   }

   public static enum EnumLA {
      ADDED,
      ALREADY,
      INVALID;
   }
}
