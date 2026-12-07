package com.sixtyseven.module.impl;

import com.sixtyseven.discord.DiscordConnectionEnded;
import com.sixtyseven.discord.DiscordDetailsRecord;
import com.sixtyseven.loader.contracts.DiscordPresenceContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.ui.components.ComponentsHelper5;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;

public abstract class DiscordPresenceModule extends Keybind {
   private static final String[] c = new String[]{
      "Discord Presence",
      "Shows on Discord that you are playing 67 Client.",
      "1568382988625117255",
      "sixtyseven.discord.firstPipe",
      "Show activity",
      "Menus, singleplayer or multiplayer",
      "Show server",
      "The server's name, visible to everyone who sees your status. Never a raw IP.",
      "Show play time",
      "How long the game has been open",
      "Show config code",
      "The code of the community config you have on",
      "1568382988625117255",
      "Discord Presence",
      "No application ID set in this build",
      "Your status now shows 67 Client",
      "Discord doesn't know this application ID",
      "Discord isn't open",
      "Your status updates as soon as it is",
      "67client-logo-1024",
      "67 Client 1.0.0",
      "Minecraft ",
      "No ID",
      "No Discord",
      "Bad ID",
      "67client-logo-1024"
   };
   private static final String F = DiscordPresenceModule.c[12];
   private static final String x;
   private static final int K = 20;
   private static final int h = 60;
   public final SettingHelper7 showActivity;
   public final SettingHelper7 showServer;
   public final SettingHelper7 showPlayTime;
   public final SettingHelper7 showConfigCode;
   private final DiscordConnectionEnded u = new DiscordConnectionEnded(
      "1568382988625117255", Integer.getInteger("sixtyseven.discord.firstPipe", 0)
   );
   private final long D = System.currentTimeMillis();
   private int E;
   private int n;

   protected abstract DiscordPresenceContract m$1s();

   protected DiscordPresenceModule() {
      super("Discord Presence", ModuleCategory.UTILITY, "Shows on Discord that you are playing 67 Client.");
      this.showActivity = this.m$o("Show activity", true).m$5("Menus, singleplayer or multiplayer");
      this.showServer = this.m$o("Show server", false)
         .m$5("The server's name, visible to everyone who sees your status. Never a raw IP.");
      this.showServer.m$r(this.showActivity::on);
      this.showPlayTime = this.m$o("Show play time", true).m$5("How long the game has been open");
      this.showConfigCode = this.m$o("Show config code", true).m$5("The code of the community config you have on");
   }

   @Override
   protected void m$42() {
      this.E = 0;
      this.n = 60;
   }

   @Override
   protected void m$41() {
      this.u.m$1();
      this.n = 0;
   }

   @Override
   public void m$4f() {
      if ("1568382988625117255".isEmpty()) {
         if (this.n > 0) {
            this.n = 0;
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.BAD, 57567, "Discord Presence", "No application ID set in this build"
            );
         }
      } else {
         if (--this.E <= 0) {
            this.E = 20;
            this.u.m$0(this.activity());
         }

         this.k();
      }
   }

   private void k() {
      if (this.n > 0) {
         switch (this.u.status()) {
            case CONNECTED:
               this.n = 0;
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.GOOD, 57567, "Discord Presence", "Your status now shows 67 Client"
               );
               break;
            case REJECTED:
               this.n = 0;
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.BAD, 57567, "Discord Presence", "Discord doesn't know this application ID"
               );
               break;
            default:
               if (--this.n == 0) {
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.INFO, 57567, "Discord isn't open", "Your status updates as soon as it is"
                  );
               }
         }
      }
   }

   public DiscordDetailsRecord activity() {
      return new DiscordDetailsRecord(
         this.showActivity.on() ? this.k(MinecraftClient.getInstance()) : null,
         this.k_str(),
         this.showPlayTime.on() ? this.D : 0L,
         "67client-logo-1024",
         "67 Client 1.0.0"
      );
   }

   private String k_str() {
      String var1 = "Minecraft " + SharedConstants.getGameVersion().name();
      String var2 = this.showConfigCode.on() ? this.m$1c() : null;
      DiscordPresenceContract var3 = this.m$1s();
      return var3 == null ? var1 : var3.detail(var1, var2);
   }

   protected abstract String m$1c();

   private String k(MinecraftClient var1) {
      ServerInfo var2 = var1.getCurrentServerEntry();
      String var3 = var2 != null && this.showServer.on() && !var2.isLocal() && !var2.isRealm()
         ? DiscordDetailsRecord.shareableHost(var2.address)
         : null;
      DiscordPresenceContract var4 = this.m$1s();
      return var4 == null ? null : var4.location(var1.world != null, var1.isIntegratedServerRunning(), var3);
   }

   @Override
   public String m$31() {
      if ("1568382988625117255".isEmpty()) {
         return "No ID";
      } else {
         return switch (this.u.status()) {
            case REJECTED -> "Bad ID";
            case WAITING -> "No Discord";
            default -> null;
         };
      }
   }

   static {
      String[] var10000 = c;
      x = var10000[25];
   }
}
