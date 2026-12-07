package com.sixtyseven.roles;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.loader.contracts.RolesContract;
import com.sixtyseven.module.impl.RolesModule;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public final class RolesHelper2 {
   public static final int MEDIA_PINK = 16714660;
   public static final int PLUS_BLUE = 41727;
   public static final int STAR_GREEN = 5635925;
   private static final int X = 11184810;
   public static final int CAMERA = 128249;
   public static final String STAR = "★";
   private static final int B = 512;
   private static final Pattern h;
   private static Text a;
   private static @Nullable Object l;
   private static @Nullable Object r;
   private static @Nullable Object O;
   private static @Nullable Object b;
   private static final Map<RolesHelper2.NameData, Text> k;

   private RolesHelper2() {
   }

   public static Text m$1() {
      RolesModule var0 = RolesModule.m$25();
      if (var0 != null && var0.m$1s() != null) {
         if (var0.staff.get() != l || var0.media.get() != r || var0.donut.get() != O || var0.prefix.get() != b) {
            l = var0.staff.get();
            r = var0.media.get();
            O = var0.donut.get();
            b = var0.prefix.get();
            a = k(var0);
            k.clear();
         }

         return a;
      } else {
         return Text.empty();
      }
   }

   private static Text k(RolesModule var0) {
      MutableText var1 = Text.empty();
      if (var0.media.on()) {
         var1.append(Text.literal(Character.toString(128249)).withColor(16714660));
         var1.append(Text.literal("+").withColor(41727));
         var1.append(k());
      }

      int var2 = var0.donut.index();
      if (var2 > 0) {
         var1.append(Text.literal(var0.m$1s().level(var2)).withColor(41727));
         var1.append(k());
      }

      if (var0.staff.on()) {
         var1.append(Text.literal("★").withColor(5635925));
         var1.append(k());
      }

      String var3 = var0.prefix.get().strip();
      if (!RolesHelper.m$3(var3).isBlank()) {
         var1.append(RolesHelper.m$2(var3, Style.EMPTY));
         var1.append(k());
      }

      return var1;
   }

   private static Text k() {
      return Text.literal(" ").withColor(11184810);
   }

   public static boolean any() {
      return !m$1().getSiblings().isEmpty();
   }

   public static Text m$3(Text var0, String var1) {
      Text var2 = m$1();
      if (var2.getSiblings().isEmpty()) {
         return var0;
      } else {
         RolesHelper2.NameData var3 = new RolesHelper2.NameData(var0, var1);
         Object var4 = k.get(var3);
         if (var4 == null) {
            if (k.size() >= 512) {
               k.clear();
            }

            MutableText var5 = RolesHelper.m$1(var0, var1);
            var4 = Text.empty().append(var2).append((Text)(var5 != null ? var5 : var0));
            k.put(var3, (Text)var4);
         }

         return (Text)var4;
      }
   }

   public static Text name(Entity var0, Text var1) {
      if (var0 instanceof AbstractClientPlayerEntity var2 && RolesModule.m$25().isEnabled()) {
         GameProfile var3 = var2.getGameProfile();
         return k(var3, var2 == MinecraftClient.getInstance().player) ? m$3(var1, var3.name()) : var1;
      } else {
         return var1;
      }
   }

   public static Text tab(PlayerListEntry var0, Text var1) {
      RolesModule var2 = RolesModule.m$25();
      if (var2.isEnabled() && var2.tabList.on()) {
         GameProfile var3 = var0.getProfile();
         return k(var3, k(var3.id())) ? m$3(var1, var3.name()) : var1;
      } else {
         return var1;
      }
   }

   public static boolean m$2(Entity var0) {
      RolesModule var1 = RolesModule.m$25();
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var1.isEnabled()
            && var1.ownTag.on()
            && var2.player != null
            && var0 == var2.player
            && var0 == var2.getCameraEntity()
            && !var2.options.getPerspective().isFirstPerson()
         ? MinecraftClient.isHudEnabled() && !var0.isInvisibleTo(var2.player) && !var0.hasPassengers()
         : false;
   }

   private static boolean k(GameProfile var0, boolean var1) {
      RolesModule var2 = RolesModule.m$25();
      RolesContract var3 = var2.m$1s();
      return var3 != null && var3.wears(var1, var2.everyone(), var1 || var2.everyone() && m$0(var0));
   }

   static boolean m$0(@Nullable GameProfile var0) {
      return var0 != null
         && var0.id() != null
         && var0.id().version() != 2
         && var0.name() != null
         && h.matcher(var0.name()).matches();
   }

   private static boolean k(@Nullable UUID var0) {
      if (var0 == null) {
         return false;
      } else {
         MinecraftClient var1 = MinecraftClient.getInstance();
         ClientPlayNetworkHandler var2 = var1.getNetworkHandler();
         return var1.player != null && var0.equals(var1.player.getUuid())
            || var0.equals(var1.getSession().getUuidOrNull())
            || var2 != null && Objects.equals(var0, var2.getProfile().id());
      }
   }

   static {
      h = Pattern.compile("[.*!~+\\-]?[A-Za-z0-9_]{2,16}|[.*!~+\\-][A-Za-z0-9_][A-Za-z0-9_ ]{0,14}[A-Za-z0-9_]");
      a = Text.empty();
      k = new HashMap<>();
   }

   private record NameData(Text name, String player) {
   }
}
