package com.sixtyseven.module.impl;

import com.sixtyseven.live.UserAgent;
import com.sixtyseven.loader.contracts.StaffLiveContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.util.ClickToCopy;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;

public abstract class StaffLiveModule extends Keybind {
   private static StaffLiveModule h;
   private final SettingHelper5 E;
   private final SettingHelper4 K;
   private final SettingHelper7 n;
   private final SettingHelper7 x;
   private final SettingHelper7 F;
   private final UserAgent u;
   private List<UserAgent.KeyData> m;
   private boolean D;

   protected abstract StaffLiveContract m$1s();

   protected StaffLiveModule() {
      super("Staff Live", ModuleCategory.UTILITY, "Tells you when DonutSMP staff go live on YouTube or TikTok.");
      h = this;
      this.E = this.add(
            new SettingHelper5(
               "Channels",
               "yt:wizoxlol, yt:pastagamer08, tt:pastagamer08, tt:theauzzi, tt:u_vv7_, yt:DrDonutt",
               "yt:handle, tt:handle",
               600
            )
         )
         .m$5("YouTube (yt:) and TikTok (tt:) handles, separated by commas.");
      this.K = this.number("Check every", 60.0, 15.0, 600.0, 5.0, "s");
      this.n = this.m$o("Chat message", true);
      this.x = this.m$o("Notification", true);
      this.F = this.m$o("Chime", true);
      this.u = new UserAgent(this.E::get, this.K::m$d, this::k);
   }

   public static StaffLiveModule m$25() {
      return h;
   }

   public List<UserAgent.KeyData> live() {
      if (this.m != null) {
         return this.m;
      } else {
         return this.u.m$2() ? this.u.live() : List.of();
      }
   }

   public void m$3a(boolean var1) {
      this.D = var1;
      if (this.isEnabled() || var1) {
         this.u.start();
      } else if (this.u.m$2()) {
         this.u.m$3();
      }
   }

   public void m$4m(List<UserAgent.KeyData> var1) {
      this.m = var1;
   }

   public void announce(UserAgent.KeyData var1) {
      this.k(var1);
   }

   @Override
   public String m$31() {
      int var1 = this.live().size();
      return var1 == 0 ? null : var1 + " live";
   }

   @Override
   protected void m$42() {
      this.u.start();
   }

   @Override
   protected void m$41() {
      if (!this.D) {
         this.u.m$3();
      }
   }

   private void k(UserAgent.KeyData var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      var2.execute(
         () -> {
            if (this.isEnabled() && var2.player != null) {
               if (this.n.on()) {
                  ClickToCopy var3 = ClickToCopy.m$6(this.name)
                     .name(var1.who())
                     .text(" is ")
                     .m$2("LIVE")
                     .text(" on " + var1.platform());
                  if (var1.title() != null && !var1.title().isBlank()) {
                     var3.text(": ").m$8(var1.title());
                  }

                  var3.text("  ").link("[watch]", var1.url()).send();
               }

               if (this.x.on()) {
                  StaffLiveContract var5 = this.m$1s();
                  if (var5 == null) {
                     return;
                  }

                  String var4 = var5.subtitle(var1.platform(), var1.title());
                  ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57666, var1.who() + " is live", var4);
               }

               if (this.F.on()) {
                  var2.getSoundManager()
                     .play(PositionedSoundInstance.ui(SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(), 1.25F));
               }
            }
         }
      );
   }
}
