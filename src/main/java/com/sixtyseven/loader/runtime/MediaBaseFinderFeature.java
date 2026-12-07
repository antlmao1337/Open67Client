package com.sixtyseven.loader.runtime;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.MediaBaseFinderContract;
import com.sixtyseven.region.RegionHelper2;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Action;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public final class MediaBaseFinderFeature extends Background {
   private static MediaBaseFinderFeature s;
   private final Set<UUID> E = new HashSet<>();
   private RegionHelper2.RegionData u;
   private ClientPlayerEntity m;
   private String t;
   private List<String> o = List.of();
   private ClientWorld I;
   private int A;

   MediaBaseFinderFeature() {
      super("Media Base Finder", 57444, "Show media on the current goliath.", false, 0, 0, 16.0F, 250.0F);
      s = this;
      ShaderHelper2.m$0(this::k);
   }

   private void k() {
      this.o = List.of();
      this.I = null;
      this.u = null;
      this.t = null;
      this.m = null;
      this.E.clear();
      this.A = 0;
   }

   private void k(MinecraftClient var1) {
      RegionHelper2.RegionData var2 = var1.player != null
            && var1.world != null
            && var1.world.getRegistryKey() == World.OVERWORLD
         ? RegionHelper2.at(var1.player.getX(), var1.player.getZ())
         : null;
      String var3 = var1.getNetworkHandler() == null ? null : var1.getNetworkHandler().getBrand();
      if (this.I != var1.world
         || this.m != var1.player
         || !Objects.equals(this.u, var2)
         || !Objects.equals(this.t, var3)) {
         this.k();
         this.I = var1.world;
         this.m = var1.player;
         this.u = var2;
         this.t = var3;
         this.A = 60;
      }
   }

   public static void m$5l(ClientPlayNetworkHandler var0, PlayerListS2CPacket var1) {
      MediaBaseFinderFeature var3 = s;
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var3 != null && var3.isEnabled() && var4.getNetworkHandler() == var0 && var4.player != null) {
         var3.k(var4);
         EnumSet var5 = var1.getActions();
         if (var5.contains(Action.UPDATE_GAME_MODE) || var5.contains(Action.ADD_PLAYER)) {
            if (SixtySevenClientMod.effect(ModuleKey.MEDIA_BASE_FINDER) instanceof MediaBaseFinderContract var6) {
               boolean var11 = k(var4, var3.t);

               for (Entry var9 : var1.getEntries()) {
                  if (var5.contains(Action.ADD_PLAYER)) {
                     var3.E.remove(var9.profileId());
                  } else {
                     PlayerListEntry var10 = var0.getPlayerListEntry(var9.profileId());
                     if (var10 != null && k(var10.getScoreboardTeam(), var6, var11)) {
                        var3.E.add(var9.profileId());
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean k(Team var0, MediaBaseFinderContract var1, boolean var2) {
      return var0 != null && (var1.matches(var0.getPrefix().getString()) || var2 && var0.getName().startsWith("09-"));
   }

   private static boolean k(MinecraftClient var0, String var1) {
      if (var1 != null && var1.contains("DonutFolia")) {
         return true;
      } else {
         ServerInfo var2 = var0.getCurrentServerEntry();
         if (var2 == null) {
            return false;
         } else {
            String var3 = ServerAddress.parse(var2.address).getAddress().toLowerCase(Locale.ROOT);
            return var3.equals("donutsmp.net") || var3.endsWith(".donutsmp.net");
         }
      }
   }

   @Override
   protected void m$41() {
      this.k();
   }

   @Override
   public void m$6f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      this.k(var2);
      if (this.I != null && var2.player != null && var2.getNetworkHandler() != null && this.A-- <= 0) {
         if (SixtySevenClientMod.effect(ModuleKey.MEDIA_BASE_FINDER) instanceof MediaBaseFinderContract var3) {
            this.A = 9;
            TreeSet var12 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            ClientPlayNetworkHandler var5 = var2.getNetworkHandler();
            boolean var6 = k(var2, this.t);

            for (Team var8 : this.I.getScoreboard().getTeams()) {
               if (k(var8, var3, var6)) {
                  for (String var10 : var8.getPlayerList()) {
                     PlayerListEntry var11 = var5.getPlayerListEntry(var10);
                     if (var11 == null
                        || this.E.contains(var11.getProfile().id())
                        || this.I.getPlayerByUuid(var11.getProfile().id()) != null) {
                        var12.add(var10);
                     }
                  }
               }
            }

            for (PlayerListEntry var14 : var5.getListedPlayerListEntries()) {
               Text var15 = var14.getDisplayName();
               if (var15 != null
                  && var3.matches(var15.getString())
                  && (
                     this.E.contains(var14.getProfile().id())
                        || this.I.getPlayerByUuid(var14.getProfile().id()) != null
                  )) {
                  var12.add(var14.getProfile().name());
               }
            }

            var12.remove(var2.player.getGameProfile().name());
            this.o = List.copyOf(var12);
         }
      }
   }

   @Override
   public String m$31() {
      return this.o.size() + " listed";
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      int var4 = Math.min(this.o.size(), 6);
      this.width = 126.0F;
      this.height = 41 + Math.max(1, var4) * 15 + (this.o.size() > var4 ? 15 : 0);
      HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
      var1.icon(57444, 13.0F, 12.0F, 12.0F, HudHelper3.m$4());
      var1.m$15(InterRegular.SEMIBOLD, "Media Base Finder", 25.0F, 12.0F, 12.0F, -790792);
      var1.m$15(InterRegular.MEDIUM, this.u == null ? "Current world" : this.u.label(), 8.0F, 27.0F, 11.0F, -6515539);
      if (this.o.isEmpty()) {
         var1.m$15(InterRegular.MEDIUM, this.A > 9 ? "Checking…" : "None here", 8.0F, 44.0F, 11.0F, -6515539);
      }

      int var5 = 0;

      while (var5 < var4) {
         String var6 = var1.m$7(InterRegular.MEDIUM, this.o.get(var5), 11.0F, this.width - 16.0F);
         var1.m$15(InterRegular.MEDIUM, var6, 8.0F, 44 + var5 * 15, 11.0F, -790792);
         var5++;
         if (false) {
            break;
         }
      }

      if (this.o.size() > var4) {
         var1.m$15(InterRegular.MEDIUM, "+" + (this.o.size() - var4) + " more", 8.0F, 44 + var4 * 15, 11.0F, -6515539);
      }
   }
}
