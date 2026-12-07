package com.sixtyseven.chat;

import com.sixtyseven.config.Config;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.config.Pink;
import com.sixtyseven.profile.Aurora;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper8;
import java.util.Base64;
import java.util.Locale;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.world.ClientWorld;
import org.jspecify.annotations.Nullable;

public final class Custom {
   private static Supplier<ChatInterface2.@Nullable NameData> b = () -> null;
   private static BiFunction<ChatInterface2.NameData, String, String> X = (var0, var1) -> null;
   public static Supplier<ChatInterface2.@Nullable TitleData> music = () -> null;
   private static Runnable k = () -> {};

   public static void m$1(
      Supplier<ChatInterface2.@Nullable NameData> var0,
      BiFunction<ChatInterface2.NameData, String, String> var1,
      Supplier<ChatInterface2.@Nullable TitleData> var2,
      Runnable var3
   ) {
      b = var0;
      X = var1;
      music = var2;
      k = var3;
   }

   private Custom() {
   }

   public static ChatInterface2.@Nullable NameData config() {
      return b.get();
   }

   public static @Nullable String m$7(ChatInterface2.NameData var0, String var1) {
      return X.apply(var0, var1);
   }

   public static void m$3() {
      k.run();
   }

   public static ChatInterface2.@Nullable NameData2 server() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ServerInfo var2 = var1.getCurrentServerEntry();
      if (var1.world != null && !var1.isInSingleplayer() && var2 != null && !var2.isLocal() && !var2.isRealm()) {
         String var3 = var2.address.trim();
         byte[] var4 = var2.getFavicon();
         String var5 = var4 == null ? null : Base64.getEncoder().encodeToString(var4);
         if (var5 != null && var5.length() > 16384) {
            var5 = null;
         }

         int var6;
         int var7;
         label45: {
            var6 = -1;
            var7 = -1;
            if (var2.players != null) {
               var6 = var2.players.online();
               var7 = var2.players.max();
               if (true) {
                  break label45;
               }
            }

            if (var1.getNetworkHandler() != null) {
               var6 = var1.getNetworkHandler().getPlayerList().size();
            }
         }

         String var8 = var2.name != null && !var2.name.isBlank() ? var2.name.trim() : var3;
         return new ChatInterface2.NameData2(
            ComponentsHelper8.m$1(var8, 40), ComponentsHelper8.m$1(var3, 64), var6, var7, var5
         );
      } else {
         return null;
      }
   }

   public static boolean m$5(ChatInterface2.NameData2 var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ServerInfo var2 = var1.getCurrentServerEntry();
      return var1.world != null
         && var2 != null
         && !var1.isInSingleplayer()
         && var2.address.trim().equalsIgnoreCase(var0.address());
   }

   public static void m$2(ChatInterface2.NameData2 var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (ServerAddress.isValid(var0.address())) {
         if (var1.world != null) {
            var1.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT);
         }

         ServerInfo var2 = new ServerInfo(var0.name(), var0.address(), ServerType.OTHER);
         ConnectScreen.connect(
            new MultiplayerScreen(new TitleScreen()), var1, ServerAddress.parse(var0.address()), var2, false, null
         );
      }
   }

   public static ChatInterface2.AccentData look() {
      Pink var0 = Pink.m$0();
      String var1 = var0.customAccent ? "#" + RenderHelper.m$c(var0.customAccentColor, false) : var0.accent;
      return new ChatInterface2.AccentData(var1, ConfigHelper.m$8().banner);
   }

   public static boolean m$6(ChatInterface2.AccentData var0, ChatInterface2.AccentData var1) {
      return var0.accent().equalsIgnoreCase(var1.accent()) && var0.banner().equals(var1.banner());
   }

   public static void m$8(ChatInterface2.AccentData var0) {
      Pink var2 = Pink.m$0();
      if (var0.accent().startsWith("#")) {
         Integer var3 = RenderHelper.m$8(var0.accent());
         if (var3 != null) {
            var2.customAccent = true;
            var2.customAccentColor = var3 | 0xFF000000;
            UiHelper2.m$9(var2.customAccentColor);
         }
      } else {
         UiHelper2.EnumLA var4 = k(var0.accent());
         if (var4 != null) {
            var2.customAccent = false;
            var2.accent = var4.name();
            UiHelper2.m$8(var4);
         }
      }

      if (Aurora.m$1(var0.banner()).id().equals(var0.banner())) {
         ConfigHelper.m$8().banner = var0.banner();
      }

      Pink.m$4();
      Config.m$n();
   }

   public static int m$0(ChatInterface2.AccentData var0) {
      if (var0.accent().startsWith("#")) {
         Integer var2 = RenderHelper.m$8(var0.accent());
         return var2 == null ? UiHelper2.EnumLA.PINK.base : var2;
      } else {
         UiHelper2.EnumLA var1 = k(var0.accent());
         return var1 == null ? UiHelper2.EnumLA.PINK.base : var1.base;
      }
   }

   public static String m$4(ChatInterface2.AccentData var0) {
      UiHelper2.EnumLA var1 = var0.accent().startsWith("#") ? null : k(var0.accent());
      return (var1 == null ? "Custom" : var1.label) + " · " + Aurora.m$1(var0.banner()).name();
   }

   private static UiHelper2.@Nullable EnumLA k(String var0) {
      try {
         return UiHelper2.EnumLA.valueOf(var0.toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }
}
